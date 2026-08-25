package org.infHandling.composite;

import java.util.List;

import org.infHandling.exception.HandlingException;

public interface TextComponent {
  void add(TextComponent component) throws HandlingException;
  String restore();
  TextComponentType getType();
  List<TextComponent> getChildren();
}
