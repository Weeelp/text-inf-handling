package org.infHandling.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;
import org.infHandling.composite.impl.TextComposite;
import org.infHandling.exception.HandlingException;
import org.infHandling.parser.AbstractTextParser;

public class SentenceParserImpl extends AbstractTextParser {
  private static final Logger Log = LogManager.getLogger();
  public static final String LEXEME_SPLIT_REGEX = "(?=\\s+)";

  @Override
  public TextComponent parse(String sentence) throws HandlingException {
    if(sentence == null) {
      throw new HandlingException("Lexeme for parsing cannot be null");
    }
    TextComponent textComponent = new TextComposite(TextComponentType.SENTENCE);
    String[] lexemes = sentence.split(LEXEME_SPLIT_REGEX);

    for(String l : lexemes) {
      if(nextParser != null) {
        TextComponent lexemeComponent = nextParser.parse(l);
        textComponent.add(lexemeComponent);
      } else {
        Log.warn("Next parser in chain is missing. Sentence skipped.");
      }
    }

    return textComponent;
  }
  
}
