package org.handling.parser.impl;

import org.handling.composite.TextComponent;
import org.handling.composite.TextComponentType;
import org.handling.composite.impl.SymbolLeaf;
import org.handling.composite.impl.TextComposite;
import org.handling.parser.AbstractTextParser;

public class ParagraphParserImpl extends AbstractTextParser {
  public static final String   SENTENCE_SPLIT_REGEX = "(?<=[?.!])\\s+";

  @Override
  public TextComponent parse(String paragraph){
    TextComponent textComponent = new TextComposite(TextComponentType.PARAGRAPH);
    String[] sentences = paragraph.split( SENTENCE_SPLIT_REGEX);

    for(String s : sentences) {
        TextComponent sentenceComponent = nextParser.parse(s);
        textComponent.add(sentenceComponent);
        textComponent.add(new SymbolLeaf(TextComponentType.PUNCTUATION, ' '));
    }

    return textComponent;
  }
  
}
