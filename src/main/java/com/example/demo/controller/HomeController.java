package com.example.demo.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.Character;
import com.example.demo.entity.Formation;
import com.example.demo.entity.user;
import com.example.demo.service.FormationService;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private FormationService formationService;

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }

        // ユーザー情報
        user u = userService.findByUsername(username);
        model.addAttribute("username", u.getUsername());
        model.addAttribute("havefood", u.getHavefood());
        model.addAttribute("havefund", u.getHavefund());
        model.addAttribute("havematerial", u.getHavematerial());

        // 編成1番目のキャラ
        Formation f = formationService.getFormationByUsername(username);
        if (f != null && f.getCharacterid1() != null) {
            Character c = formationService.getCharacterById(f.getCharacterid1());
            if (c != null) {
                // 画像パス
                model.addAttribute("characterPicture1", "/img/" + c.getCharacterpicture());

                // ランダムセリフ
                List<String> lines = Arrays.asList(
                        c.getLine1(), c.getLine2(), c.getLine3(), c.getLine4(), c.getLine5()
                );
                lines = lines.stream().filter(s -> s != null && !s.isEmpty()).toList();
                if (!lines.isEmpty()) {
                    String randomLine = lines.get(new Random().nextInt(lines.size()));
                    model.addAttribute("characterLine", randomLine);
                } else {
                    model.addAttribute("characterLine", "……");
                }
            } else {
                model.addAttribute("characterPicture1", "/img/placeholder.png");
                model.addAttribute("characterLine", "……");
            }
        } else {
            model.addAttribute("characterPicture1", "/img/placeholder.png");
            model.addAttribute("characterLine", "……");
        }

        return "home";
    }
}
