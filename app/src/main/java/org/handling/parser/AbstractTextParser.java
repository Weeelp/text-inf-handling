package org.handling.parser;

import org.handling.composite.TextComponent;

public abstract class AbstractTextParser implements TextParser {
  protected TextParser nextParser;

  @Override
  public void setNextParser(TextParser nextParser) {
    this.nextParser = nextParser;
  }

  @Override
    public abstract TextComponent parse(String text);
}
