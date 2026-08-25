package org.infHandling.parser;

import org.infHandling.composite.TextComponent;
import org.infHandling.exception.HandlingException;

public abstract class AbstractTextParser implements TextParser {
  protected TextParser nextParser;

  @Override
  public void setNextParser(TextParser nextParser) {
    this.nextParser = nextParser;
  }

  @Override
    public abstract TextComponent parse(String text) throws HandlingException;
}
