package org.handling;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.handling.composite.TextComponent;
import org.handling.exception.HandlingException;
import org.handling.reader.TextReader;
import org.handling.reader.impl.TextReaderImpl;
import org.handling.service.TextService;
import org.handling.service.impl.TextServiceImpl;

public class Application {
  private static final Logger Log = LogManager.getLogger();
  private final TextReader reader;
  private final TextService textService;

  public Application(TextReader reader, TextService textService) {
    this.reader = reader;
    this.textService = textService;
  }

  public void run() {
    try {
    String text = reader.read();
    TextComponent parsedText = textService.parseText(text);
    int swapArr = textService.findMaxSentencesWithSameWords(parsedText);
    Log.info(parsedText.restore());
    Log.info(swapArr);

    } catch (HandlingException e) {
        Log.error("Failed to read data", e );
    }
  }
  public static void main(String[] args) {
    TextReader reader = new TextReaderImpl("text.txt");
    TextService textService = new TextServiceImpl();
    Application app = new Application(reader, textService);
    app.run();
  }
}
