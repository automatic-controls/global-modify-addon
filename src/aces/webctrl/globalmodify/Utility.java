/*
  BSD 3-Clause License
  Copyright (c) 2022, Automatic Controls Equipment Systems, LLC.
  Contributors: Cameron Vogt (@cvogt729)
*/
package aces.webctrl.globalmodify;
import java.util.regex.*;
import java.io.*;
public class Utility {
  private final static Pattern lineEnding = Pattern.compile("\\r?+\\n");
  /**
   * This method is provided for compatibility with older JRE versions.
   * Newer JREs already have a built-in equivalent of this method: {@code InputStream.readAllBytes()}.
   * @return a {@code byte[]} array containing all remaining bytes read from the {@code InputStream}, or {@code null} if the limit is exceeded.
   */
  public static byte[] readAllBytes(InputStream s, int limit) throws IOException {
    final byte[] buffer = new byte[limit > 0 ? Math.min(limit, 8192) : 8192];
    final ByteArrayOutputStream out = new ByteArrayOutputStream(buffer.length);
    int total = 0;
    int read;
    while ((read = s.read(buffer, 0, buffer.length)) != -1){
      total += read;
      if (limit > 0 && total > limit){
        return null;
      }
      out.write(buffer, 0, read);
    }
    return out.toByteArray();
  }
  /**
   * Loads all bytes from the given resource and convert to a {@code UTF-8} string.
   * @return the {@code UTF-8} string representing the given resource.
   */
  public static String loadResourceAsString(String name) throws Throwable {
    byte[] arr;
    try(
      InputStream s = Utility.class.getClassLoader().getResourceAsStream(name);
    ){
      arr = readAllBytes(s, -1);
    }
    return lineEnding.matcher(new String(arr, java.nio.charset.StandardCharsets.UTF_8)).replaceAll(System.lineSeparator());
  }
  /**
   * Loads all bytes from the given resource and convert to a {@code UTF-8} string.
   * @return the {@code UTF-8} string representing the given resource.
   */
  public static String loadResourceAsString(ClassLoader cl, String name) throws Throwable {
    byte[] arr;
    try(
      InputStream s = cl.getResourceAsStream(name);
    ){
      arr = readAllBytes(s, -1);
    }
    return lineEnding.matcher(new String(arr, java.nio.charset.StandardCharsets.UTF_8)).replaceAll(System.lineSeparator());
  }
}