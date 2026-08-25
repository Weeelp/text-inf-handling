package org.infHandling.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;
import org.infHandling.composite.impl.SymbolLeaf;
import org.infHandling.composite.impl.TextComposite;
import org.infHandling.exception.HandlingException;
import org.infHandling.parser.AbstractTextParser;

public class ParagraphParserImpl extends AbstractTextParser {
  private static final Logger Log = LogManager.getLogger();
  public static final String   SENTENCE_SPLIT_REGEX = "(?<=[?.!])\\s+";

  @Override
  public TextComponent parse(String paragraph) throws HandlingException {
    if(paragraph == null) {
      throw new HandlingException("Paragraph for parsing cannot be null");
    }
    TextComponent textComponent = new TextComposite(TextComponentType.PARAGRAPH);
    String[] sentences = paragraph.split( SENTENCE_SPLIT_REGEX);

    for(String s : sentences) {
      if(nextParser != null) {
        TextComponent sentenceComponent = nextParser.parse(s);
        textComponent.add(sentenceComponent);
        textComponent.add(new SymbolLeaf(TextComponentType.PUNCTUATION, ' '));
      } else {
        Log.warn("Next parser in chain is missing. Sentence skipped.");
      }
    }

    return textComponent;
  }
  
}
