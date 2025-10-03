package com.example.demo.service;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Character;
import com.example.demo.entity.Formation;
import com.example.demo.repository.CharacterRepository;
import com.example.demo.repository.FormationRepository;

@Service
public class FormationService {

    @Autowired
    private FormationRepository formationRepository;

    @Autowired
    private CharacterRepository characterRepository;

    // ログインユーザーの編成取得
    public Formation getFormationByUsername(String username) {
        return formationRepository.findByPlayerid(username);
    }

    // 編成のcharacterid1からキャラ画像取得
    public String getCharacter1Picture(String username) {
        Formation f = getFormationByUsername(username);
        if (f != null && f.getCharacterid1() != null) {
            Character c = characterRepository.findById(f.getCharacterid1()).orElse(null);
            if (c != null) return c.getCharacterpicture();
        }
        return null; // 代替が不要なら null を返す（Controller側で扱う）
    }

    // ランダムセリフ取得（Java 8 互換）
    public String getRandomDialogue(String username) {
        Formation f = getFormationByUsername(username);
        if (f == null || f.getCharacterid1() == null) {
            return null;
        }

        Character c = characterRepository.findById(f.getCharacterid1()).orElse(null);
        if (c == null) {
            return null;
        }

        // Java8 互換：Arrays.asList + stream + Collectors.toList()
        List<String> lines = Arrays.asList(
                c.getLine1(),
                c.getLine2(),
                c.getLine3(),
                c.getLine4(),
                c.getLine5()
        );

        List<String> validLines = lines.stream()
                .filter(l -> l != null && !l.trim().isEmpty())
                .collect(Collectors.toList());

        if (validLines.isEmpty()) {
            return null;
        }

        int idx = ThreadLocalRandom.current().nextInt(validLines.size());
        return validLines.get(idx);
    }
   
    
    // 編成名更新
    public void updateFormationName(String username, String formationName) {
        Formation f = getFormationByUsername(username);
        if (f != null) {
            f.setFormationname(formationName);
            formationRepository.save(f);
        }
    }

    // スロットにキャラをセット
    public void setCharacterInSlot(String username, int slot, int characterId) {
        Formation f = getFormationByUsername(username);
        if (f == null) return;

        switch (slot) {
            case 1: f.setCharacterid1(characterId); break;
            case 2: f.setCharacterid2(characterId); break;
            case 3: f.setCharacterid3(characterId); break;
            case 4: f.setCharacterid4(characterId); break;
            case 5: f.setCharacterid5(characterId); break;
            case 6: f.setCharacterid6(characterId); break;
        }
        formationRepository.save(f);
    }

    // キャラ情報取得
    public Character getCharacterById(int id) {
        return characterRepository.findById(id).orElse(null);
    }

}
