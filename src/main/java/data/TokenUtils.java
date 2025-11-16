package data;

import java.io.*;
import java.net.URL;
import java.util.Properties;

public class TokenUtils {
  public static String getBotToken() {
    Properties props = new Properties();
//    try (InputStream inputProps = TokenUtils.class.getResourceAsStream("/token.properties")) {
//      props.load(inputProps);
//    } catch (IOException e) {
//      throw new RuntimeException(e);
//    }
//    return props.getProperty("token");
//  }
//
//  public static URL getPic(String name) {
//    try (InputStream qr = TokenUtils.class.getResourceAsStream(name)) {
//      URL imagePath = TokenUtils.class.getResource(name);
//      return imagePath;
//    } catch (IOException e) {
//      throw new RuntimeException(e);
//    }
    return props.toString();
  }
}
