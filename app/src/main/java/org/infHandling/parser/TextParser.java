package org.infHandling.parser;

import org.infHandling.composite.TextComponent;
import org.infHandling.exception.HandlingException;

public interface TextParser {
  TextComponent parse(String text) throws HandlingException;

  void setNextParser(TextParser nextParser);
}
