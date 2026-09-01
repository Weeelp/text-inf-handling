package org.handling.composite.impl;

import java.util.List;

import org.handling.composite.TextComponent;
import org.handling.composite.TextComponentType;

public class SymbolLeaf implements TextComponent {
  public final char value;
  public final TextComponentType type;

  public SymbolLeaf(TextComponentType type, char value) {
    this.type = type;
    this.value = value;
  }

  public char getValue(){ return value; }

  @Override
  public void add(TextComponent component) {
    throw new UnsupportedOperationException();
  }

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
    throw new UnsupportedOperationException();
  }
  
}
