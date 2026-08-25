package org.infHandling;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.infHandling.composite.TextComponent;
import org.infHandling.exception.HandlingException;
import org.infHandling.reader.TextReader;
import org.infHandling.reader.impl.TextReaderImpl;
import org.infHandling.service.TextService;
import org.infHandling.service.impl.TextServiceImpl;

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
