package org.handling.service;

import java.util.List;

import org.handling.composite.TextComponent;
import org.handling.exception.HandlingException;

public interface TextService {
  TextComponent parseText(String text);

  int countLetters(TextComponent text) throws HandlingException;

  int countChars(TextComponent text) throws HandlingException;

  int findMaxSentencesWithSameWords(TextComponent text) throws HandlingException;

  List<TextComponent> sortSentencesByCharCount(TextComponent text, char targetChar) throws HandlingException;

  TextComponent swapFirstAndLastLexemes(TextComponent component) throws HandlingException;

}
