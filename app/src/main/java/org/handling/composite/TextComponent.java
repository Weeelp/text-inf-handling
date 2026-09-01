package org.handling.composite;

import java.util.List;

public interface TextComponent {
  void add(TextComponent component);
  String restore();
  TextComponentType getType();
  List<TextComponent> getChildren();
}
