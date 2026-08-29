
import org.h2.tools.Recover;
import java.sql.SQLException;

public class CustomRecover {
    public static void main(String[] args) throws Exception {
        System.out.println("Starting custom recover...");
        try {
            // We can't call private dumpMVStoreFile, but maybe we can just catch the exception inside a custom Recover subclass?
            // Actually, Recover.execute("dir", "db") will crash on MVStoreTool.dump.
            // Let's see if we can use Reflection to call dumpMVStoreFile directly!
            Recover recover = new Recover();
            java.lang.reflect.Method method = Recover.class.getDeclaredMethod("dumpMVStoreFile", java.io.PrintWriter.class, String.class);
            method.setAccessible(true);
            java.io.PrintWriter pw = new java.io.PrintWriter("recovered.sql");
            method.invoke(recover, pw, "Plugins/Bharat-core/remote server data/data.mv.db");
            pw.close();
            System.out.println("Successfully dumped to recovered.sql!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

