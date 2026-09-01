package org.handling.parser.impl;

import org.handling.composite.TextComponent;
import org.handling.composite.TextComponentType;
import org.handling.composite.impl.SymbolLeaf;
import org.handling.composite.impl.TextComposite;
import org.handling.parser.AbstractTextParser;

public class LexemeParserImpl extends AbstractTextParser {

  @Override
  public TextComponent parse(String lexeme) {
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
