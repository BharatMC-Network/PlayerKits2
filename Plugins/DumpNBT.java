import net.kyori.adventure.nbt.*;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
public class DumpNBT {
    public static void main(String[] args) throws Exception {
        try (InputStream stream = Files.newInputStream(Paths.get("damage_type.nbt"))) {
            CompoundBinaryTag tag = BinaryTagIO.unlimitedReader().read(stream, BinaryTagIO.Compression.NONE);
            System.out.println(tag);
        }
    }
}
