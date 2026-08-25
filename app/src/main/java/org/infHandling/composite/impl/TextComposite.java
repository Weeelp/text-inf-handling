package org.infHandling.composite.impl;

import java.util.ArrayList;
import java.util.List;

import org.infHandling.composite.TextComponent;
import org.infHandling.composite.TextComponentType;
import org.infHandling.exception.HandlingException;

public class TextComposite implements TextComponent {
  public List<TextComponent> components = new ArrayList<>();
  public final TextComponentType type;

  public TextComposite(TextComponentType type) {
    this.type = type;
  }

  @Override
  public void add(TextComponent component) throws HandlingException {
    if (component == null) {
      throw new HandlingException("Incorrect value: null");
    }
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
