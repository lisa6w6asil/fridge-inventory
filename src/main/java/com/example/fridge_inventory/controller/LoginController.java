package com.example.fridge_inventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * ログイン画面の窓口。
 * 画面を見せるだけ。パスワードの確認は警備員（Spring Security）がやる。
 */
@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
