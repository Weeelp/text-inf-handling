package org.infHandling.service;

import java.util.List;

import org.infHandling.composite.TextComponent;
import org.infHandling.exception.HandlingException;

public interface TextService {
  TextComponent parseText(String text) throws HandlingException;

  int countLetters(TextComponent text) throws HandlingException;

  int countChars(TextComponent text) throws HandlingException;

  int findMaxSentencesWithSameWords(TextComponent text) throws HandlingException;

  List<TextComponent> sortSentencesByCharCount(TextComponent text, char targetChar) throws HandlingException;

  TextComponent swapFirstAndLastLexemes(TextComponent component) throws HandlingException;

}
