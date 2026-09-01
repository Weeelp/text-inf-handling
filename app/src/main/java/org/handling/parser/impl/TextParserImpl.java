package org.handling.parser.impl;

import org.handling.composite.TextComponent;
import org.handling.composite.TextComponentType;
import org.handling.composite.impl.TextComposite;
import org.handling.parser.AbstractTextParser;

public class TextParserImpl extends AbstractTextParser {
  public static final String PARAGRAPH_SPLIT_REGEX = "\\n+";

  @Override
  public TextComponent parse(String text) {
    TextComponent textComponent = new TextComposite(TextComponentType.TEXT);
    String[] paragraphs = text.split(PARAGRAPH_SPLIT_REGEX);

    for(String p : paragraphs) {
        TextComponent paragraphComponent = nextParser.parse(p);
        textComponent.add(paragraphComponent);
    }

    return textComponent;
  }
  
}
