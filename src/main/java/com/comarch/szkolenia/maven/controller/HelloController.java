package com.comarch.szkolenia.maven.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Kontroler obsługujący żądania powitalne.
 */
@Controller
public class HelloController {

    /**
     * Metoda obsługująca żądania GET na ścieżce "/hello".
     * Wyświetla spersonalizowaną wiadomość powitalną.
     * @param name Imię użytkownika, przekazywane jako parametr żądania. Domyślnie "World".
     * @param model Model, do którego dodawane są atrybuty do wykorzystania w widoku.
     * @return Nazwa widoku Thymeleaf do wyrenderowania.
     */
    @GetMapping("/hello")
    public String hello(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        return "hello";
    }
    //cos
    //jakies nowe linie z feature

}