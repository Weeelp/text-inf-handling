package org.handling.parser.impl;

import org.handling.composite.TextComponent;
import org.handling.composite.TextComponentType;
import org.handling.composite.impl.TextComposite;
import org.handling.parser.AbstractTextParser;

public class SentenceParserImpl extends AbstractTextParser {
  public static final String LEXEME_SPLIT_REGEX = "(?=\\s+)";

  @Override
  public TextComponent parse(String sentence) {
    TextComponent textComponent = new TextComposite(TextComponentType.SENTENCE);
    String[] lexemes = sentence.split(LEXEME_SPLIT_REGEX);

    for(String l : lexemes) {
        TextComponent lexemeComponent = nextParser.parse(l);
        textComponent.add(lexemeComponent);
    }

    return textComponent;
  }
  
}
