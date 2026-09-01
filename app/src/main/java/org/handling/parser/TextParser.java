package org.handling.parser;

import org.handling.composite.TextComponent;

public interface TextParser {
  TextComponent parse(String text);

  void setNextParser(TextParser nextParser);
}
