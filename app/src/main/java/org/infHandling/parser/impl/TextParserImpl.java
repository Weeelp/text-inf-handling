package org.infHandling.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;
import org.infHandling.composite.impl.TextComposite;
import org.infHandling.exception.HandlingException;
import org.infHandling.parser.AbstractTextParser;

public class TextParserImpl extends AbstractTextParser {
  private static final Logger Log = LogManager.getLogger();
  public static final String PARAGRAPH_SPLIT_REGEX = "\\n+";

  @Override
  public TextComponent parse(String text) throws HandlingException {
    if(text == null) {
      throw new HandlingException("Text for parsing cannot be null");
    }
    TextComponent textComponent = new TextComposite(TextComponentType.TEXT);
    String[] paragraphs = text.split(PARAGRAPH_SPLIT_REGEX);

    for(String p : paragraphs) {
      if(nextParser != null) {
        TextComponent paragraphComponent = nextParser.parse(p);
        textComponent.add(paragraphComponent);
      } else {
        Log.warn("Next parser in chain is missing/ Paragraph skipped.");
      }
    }

    return textComponent;
  }
  
}
