package org.infHandling.parser.impl;

import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;
import org.infHandling.composite.impl.SymbolLeaf;
import org.infHandling.composite.impl.TextComposite;
import org.infHandling.exception.HandlingException;
import org.infHandling.parser.AbstractTextParser;

public class LexemeParserImpl extends AbstractTextParser {

  @Override
  public TextComponent parse(String lexeme) throws HandlingException {
    if(lexeme == null) {
      throw new HandlingException("Lexeme for parsing cannot be null");
    }
    TextComponent textComponent = new TextComposite(TextComponentType.LEXEME);
     
    for (int i = 0; i < lexeme.length(); i++) {
      char c = lexeme.charAt(i);
      
      if (Character.isLetter(c)) {
        textComponent.add(new SymbolLeaf(TextComponentType.LETTER, c));
      } else if (Character.isDigit(c)) {
        textComponent.add(new SymbolLeaf(TextComponentType.DIGIT, c)); 
      } else {
        textComponent.add(new SymbolLeaf(TextComponentType.PUNCTUATION, c));
      }
    }

    return textComponent;
  }
  
}
