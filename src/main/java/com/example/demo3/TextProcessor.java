package ru.university.textbot.processor;

public class TextProcessor {

    public String sdelat_abbrev(String txt) {
        if (txt == null || txt.trim().isEmpty()) {
            return "Ошибка: пустой текст";
        }

        String[] slova = txt.trim().split("\\s+");
        String rez = "";

        for (int i = 0; i < slova.length; i++) {
            if (slova[i].length() > 0) {
                rez = rez + slova[i].charAt(0);
            }
        }

        return rez.toUpperCase();
    }
}