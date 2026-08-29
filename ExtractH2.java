import java.io.*;

public class ExtractH2 {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            return;
        }
        
        File file = new File(args[0]);
        
        try (InputStream is = new BufferedInputStream(new FileInputStream(file))) {
            StringBuilder currentString = new StringBuilder();
            int b;
            long offset = 0;
            
            while ((b = is.read()) != -1) {
                if (b >= 32 && b <= 126) {
                    currentString.append((char)b);
                } else {
                    if (currentString.length() >= 20) {
                        System.out.println(String.format("0x%08X: %s", offset - currentString.length(), currentString.toString()));
                    }
                    currentString.setLength(0);
                }
                offset++;
            }
        }
    }
}
