package org.infHandling.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;
import org.infHandling.composite.impl.TextComposite;
import org.infHandling.exception.HandlingException;
import org.infHandling.parser.TextParser;
import org.infHandling.parser.impl.LexemeParserImpl;
import org.infHandling.parser.impl.ParagraphParserImpl;
import org.infHandling.parser.impl.SentenceParserImpl;
import org.infHandling.parser.impl.TextParserImpl;
import org.infHandling.service.TextService;

public class TextServiceImpl implements TextService {

  private final TextParser parser;

  public TextServiceImpl() {
    TextParser textParser = new TextParserImpl();
        TextParser paragraphParser = new ParagraphParserImpl();
        TextParser sentenceParser = new SentenceParserImpl();
        TextParser lexemeParser = new LexemeParserImpl();

        textParser.setNextParser(paragraphParser);
        paragraphParser.setNextParser(sentenceParser);
        sentenceParser.setNextParser(lexemeParser);

        this.parser = textParser;
  }

  @Override
  public TextComponent parseText(String text) throws HandlingException {
    return parser.parse(text);
  }

  @Override
  public int countLetters(TextComponent text) throws HandlingException {
    if (text == null) {
      throw new HandlingException("Null component");
    }
    
    int result = 0;

    if(text.getType() == TextComponentType.LETTER) { return 1; }

    List<TextComponent> children = text.getChildren();
    if (children != null) {
      for(TextComponent c: children) {
        result+=countLetters(c);
      }
    }
    return result;
  }

  @Override
  public int countChars(TextComponent text) throws HandlingException {
    if (text == null) {
      throw new HandlingException("Null component");
    }
    
    int result = 0;
    TextComponentType validType = text.getType();

    if(validType == TextComponentType.LETTER | 
      validType == TextComponentType.DIGIT | 
      validType == TextComponentType.PUNCTUATION) {
         return 1; 
    }

    List<TextComponent> children = text.getChildren();
    if (children != null) {
      for(TextComponent c: children) {
        result+=countChars(c);
      }
    }
    return result;
  }

  @Override
  public int findMaxSentencesWithSameWords(TextComponent text) throws HandlingException {
    if (text == null) {
      throw new HandlingException("Text component cannot be null");
    }

    List<TextComponent> sentences = new ArrayList<>();
    findSentences(text, sentences);

    Map<String, Set<Integer>> wordMap = new HashMap<>();

    for (int i = 0; i < sentences.size(); i++) {
      TextComponent sentence = sentences.get(i);

      for (TextComponent child : sentence.getChildren()) {
        if (child.getType() == TextComponentType.LEXEME) {
          
          String cleanWord = child.restore().replaceAll("[^a-zA-Zа-яА-Я0-9]", "").toLowerCase();

          if (!cleanWord.isEmpty()) {
            wordMap.putIfAbsent(cleanWord, new HashSet<>());
            wordMap.get(cleanWord).add(i);
          }
        }
      }
    }

    int maxSentences = 0;
    for (Set<Integer> i : wordMap.values()) {
      if (i.size() > maxSentences) {
        maxSentences = i.size();
      }
    }

    return maxSentences;
  }


  @Override
  public TextComponent swapFirstAndLastLexemes(TextComponent component) throws HandlingException {
    if (component == null) {
      throw new HandlingException("Component cannot be null");
    }

    TextComponent result = new TextComposite(component.getType());

    if (component.getType() == TextComponentType.SENTENCE) {
      List<TextComponent> words = component.getChildren();
      int firstLexemeIdx = 0;
      int lastLexemeIdx = words.size()-1;

      for (int i = 0; i < lastLexemeIdx+1; i++) {
        if(i == firstLexemeIdx) {
          result.add(words.get(lastLexemeIdx));
        } else if(i == lastLexemeIdx) {
          result.add(words.get(firstLexemeIdx));
        } else {
          result.add(words.get(i));
        }
      }
      return result;
    }

    List<TextComponent> children = component.getChildren();
    if (children != null) {
      for (TextComponent child : children) {
        result.add(swapFirstAndLastLexemes(child));
      }
    }
    return result;

  }

  @Override
  public List<TextComponent> sortSentencesByCharCount(TextComponent text, char targetChar) throws HandlingException {
    if (text == null) {
      throw new HandlingException("Text component cannot be null");
    }

    List<TextComponent> sentences = new ArrayList<>();
    findSentences(text, sentences);

    sentences.sort((s1, s2) -> {
      try {
        int count1 = countSpecificChar(s1, targetChar);
        int count2 = countSpecificChar(s2, targetChar);
        
        return Integer.compare(count1, count2);
      } catch (HandlingException e) {
        return 0;
      }
    });

    return sentences;
  }

  private void findSentences(TextComponent component, List<TextComponent> resultList) {
    if (component.getType() == TextComponentType.SENTENCE) {
      resultList.add(component);
      return;
    }

    List<TextComponent> children = component.getChildren();
    if (children != null) {
      for (TextComponent child : children) {
        findSentences(child, resultList);
      }
    }
  }

  private int countSpecificChar(TextComponent component, char targetChar) throws HandlingException {
    int count = 0;

    if (component.getType() == TextComponentType.LETTER) {
      if (component.restore().charAt(0) == targetChar) {
        return 1;
      }
    }

    List<TextComponent> children = component.getChildren();
    if (children != null) {
      for (TextComponent child : children) {
        count += countSpecificChar(child, targetChar);
      }
    }
    return count;
  }

}