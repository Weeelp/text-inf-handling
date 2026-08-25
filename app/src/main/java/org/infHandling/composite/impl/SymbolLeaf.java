package org.infHandling.composite.impl;

import java.util.List;

import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;

public class SymbolLeaf implements TextComponent {
  public final char value;
  public final TextComponentType type;

  public SymbolLeaf(TextComponentType type, char value) {
    this.type = type;
    this.value = value;
  }

  public char getValue(){ return value; }

  @Override
  public void add(TextComponent component) {}

  @Override
  public String restore() {
    return String.valueOf(value);
  }

  @Override
  public TextComponentType getType() {
    return type;
  }

  @Override
  public List<TextComponent> getChildren() {
    return null;
  }
  
}
