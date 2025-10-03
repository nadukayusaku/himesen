package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.dto.CharacterDisplayDto;
import com.example.demo.entity.Character;
import com.example.demo.entity.Formation;
import com.example.demo.entity.OwnedCharacter;
import com.example.demo.repository.CharacterRepository;
import com.example.demo.service.FormationService;
import com.example.demo.service.OwnedCharacterService;

import jakarta.servlet.http.HttpSession;

@Controller
public class FormationController {

    @Autowired
    private FormationService formationService;

    @Autowired
    private OwnedCharacterService ownedCharacterService;

    @Autowired
    private CharacterRepository characterRepository;

    @GetMapping("/formation")
    public String formation(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }

        // 編成取得
        Formation formation = formationService.getFormationByUsername(username);
        model.addAttribute("formation", formation);

        // 各スロットのキャラ情報を DTO に
        List<CharacterDisplayDto> slots = new ArrayList<>();
        if (formation != null) {
            Integer[] ids = {
                formation.getCharacterid1(),
                formation.getCharacterid2(),
                formation.getCharacterid3(),
                formation.getCharacterid4(),
                formation.getCharacterid5(),
                formation.getCharacterid6()
            };
            for (Integer id : ids) {
                if (id != null && id != 0) {  // null チェック追加
                    Character c = formationService.getCharacterById(id);
                    slots.add(new CharacterDisplayDto(c)); // OwnedCharacter 不要なら null
                } else {
                    slots.add(null);
                }
            }
        }
        model.addAttribute("slots", slots);

     // 所持キャラ一覧（デバッグログ追加）
        List<OwnedCharacter> ownedCharacters = ownedCharacterService.getOwnedCharacters(username);
        System.out.println("SESSION username: " + username);
        System.out.println("ownedCharacters.size: " + ownedCharacters.size());

        for (OwnedCharacter oc : ownedCharacters) {
            System.out.println("OwnedCharacter: " + oc.getOwnedcharacter() + ", level: " + oc.getLevel());
        }

        List<CharacterDisplayDto> displayList = ownedCharacters.stream().map(oc -> {
            try {
                int charId = Integer.parseInt(oc.getOwnedcharacter());
                Character c = characterRepository.findById(charId).orElse(null);

                // ★ここに追加（キャラが取れているか確認）
                if (c != null) {
                    System.out.println(
                        "CharacterId=" + charId +
                       ", Name=" + c.getCharactername() +      // ← name フィールドがあるなら
                        ", CutinPicture=" + c.getCutinpicture() // ← フィールド名に合わせて！
                    );
                } else {
                    System.out.println("Character not found for id=" + charId);
                }

                return new CharacterDisplayDto(oc, c);
            } catch (NumberFormatException e) {
                System.out.println("Invalid ownedCharacter id: " + oc.getOwnedcharacter());
                return null;
            }
        }).filter(dto -> dto != null).collect(Collectors.toList());

        model.addAttribute("ownedCharacters", displayList);


        return "formation";
    }
}
