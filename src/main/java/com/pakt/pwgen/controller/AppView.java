package com.pakt.pwgen.controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppView {

    public CheckBox uppercaseCheckbox;
    public CheckBox lowercaseCheckbox;
    public CheckBox numeralsCheckbox;
    public CheckBox punctuationCheckbox;
    public CheckBox symbolsCheckbox;
    public ChoiceBox<Integer> characterWidthChooser;
    public TextField passwordField;
    public Button generatePasswordButton;

    private final char[] lowercase = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k',
            'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'}; //26
    private final char[] uppercase = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K',
            'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'}; //26
    private final char[] numerals = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'}; //10
    private final char[] punctuation = {'.', ',', ';', ':', '\'', '"', '?',
            '!', '/', '\\', '-', '_', '[', ']', '{', '}', '<', '>'}; //18
    private final char[] symbols = {'@', '#', '$', '%', '^', '&', '*', '+', '=', '`', '~', '|'}; //12

    private final ObservableList<Integer> characterWidthRange = FXCollections.observableArrayList(
            6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19,
            20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32);

    public void initialize() {
        Platform.runLater(() -> generatePasswordButton.requestFocus());

        uppercaseCheckbox.setSelected(true);
        lowercaseCheckbox.setSelected(true);
        numeralsCheckbox.setSelected(true);

        characterWidthChooser.getItems().addAll(characterWidthRange);
        characterWidthChooser.getSelectionModel().select(6);

        generatePasswordButton.setOnAction(_ -> passwordField.setText(shufflePassword(populatePasswordBuilder())));
    }

    private String shufflePassword(String password) {
        List<Character> characters = new ArrayList<>();
        for (char c : password.toCharArray()) {
            characters.add(c);
        }
        Collections.shuffle(characters);
        StringBuilder result = new StringBuilder(characters.size());
        for (char c : characters) {
            result.append(c);
        }
        return result.toString();
    }

    private char insertRandomLowercase() {
        return lowercase[(int)(Math.random() * lowercase.length)];
    }

    private char insertRandomUppercase() {
        return uppercase[(int)(Math.random() * uppercase.length)];
    }

    private char insertRandomNumeral() {
        return numerals[(int)(Math.random() * numerals.length)];
    }

    private char insertRandomPunctuation() {
        return punctuation[(int)(Math.random() * punctuation.length)];
    }

    private char insertRandomSymbol() {
        return symbols[(int)(Math.random() * symbols.length)];
    }

    private String populatePasswordBuilder() {
        var passwordLength = characterWidthChooser.getSelectionModel().getSelectedItem();
        var passwordBuilder = new StringBuilder(passwordLength);

        var insertCharacterCount = 0;
        if (lowercaseCheckbox.isSelected()) insertCharacterCount++;
        if (uppercaseCheckbox.isSelected()) insertCharacterCount++;
        if (numeralsCheckbox.isSelected()) insertCharacterCount++;
        if (punctuationCheckbox.isSelected()) insertCharacterCount++;
        if (symbolsCheckbox.isSelected()) insertCharacterCount++;

        int parts = passwordLength / insertCharacterCount;
        int remainder = passwordLength % insertCharacterCount;
        if (parts > 0) {
            if (lowercaseCheckbox.isSelected()) {
                for (int i = 0; i < parts; i++) {
                    passwordBuilder.append(insertRandomLowercase());
                }
            }
            if (uppercaseCheckbox.isSelected()) {
                for (int i = 0; i < parts; i++) {
                    passwordBuilder.append(insertRandomUppercase());
                }
            }
            if (numeralsCheckbox.isSelected()) {
                for (int i = 0; i < parts; i++) {
                    passwordBuilder.append(insertRandomNumeral());
                }
            }
            if (punctuationCheckbox.isSelected()) {
                for (int i = 0; i < parts; i++) {
                    passwordBuilder.append(insertRandomPunctuation());
                }
            }
            if (symbolsCheckbox.isSelected()) {
                for (int i = 0; i < parts; i++) {
                    passwordBuilder.append(insertRandomSymbol());
                }
            }
            if (remainder > 0) {
                if (lowercaseCheckbox.isSelected()) {
                    for (int i = 0; i < remainder; i++) {
                        passwordBuilder.append(insertRandomLowercase());
                    }
                } else if (uppercaseCheckbox.isSelected()) {
                    for (int i = 0; i < remainder; i++) {
                        passwordBuilder.append(insertRandomUppercase());
                    }
                } else if (numeralsCheckbox.isSelected()) {
                    for (int i = 0; i < remainder; i++) {
                        passwordBuilder.append(insertRandomNumeral());
                    }
                } else if (punctuationCheckbox.isSelected()) {
                    for (int i = 0; i < remainder; i++) {
                        passwordBuilder.append(insertRandomPunctuation());
                    }
                } else if (symbolsCheckbox.isSelected()) {
                    for (int i = 0; i < remainder; i++) {
                        passwordBuilder.append(insertRandomSymbol());
                    }
                }
            }
        }
        return passwordBuilder.toString();
    }
}
