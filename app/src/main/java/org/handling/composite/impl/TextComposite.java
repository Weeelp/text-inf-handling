package org.handling.composite.impl;

import java.util.ArrayList;
import java.util.List;

import org.handling.composite.TextComponent;
import org.handling.composite.TextComponentType;

public class TextComposite implements TextComponent {
  public List<TextComponent> components = new ArrayList<>();
  public final TextComponentType type;

  public TextComposite(TextComponentType type) {
    this.type = type;
  }

  @Override
  public void add(TextComponent component) {
    components.add(component);
  }

  @Override
  public String restore() {
    StringBuilder sb = new StringBuilder();
    for(TextComponent component : components) {
      sb.append(component.restore());
    }
    return sb.toString();
  }

  public void setChild(int index, TextComponent newComponent) {
    if (index >= 0 && index < components.size()) {
      components.set(index, newComponent);
    }
  }

  @Override
  public TextComponentType getType() { return type; }

  @Override
  public List<TextComponent> getChildren() {
    return new ArrayList<>(components);
  }
  
}
