import net.kyori.adventure.text.minimessage.MiniMessage;
public class Test {
    public static void main(String[] args) {
        try {
            MiniMessage.miniMessage().deserialize("<click:open_url:'https://bharatmc.net/vote'>link</click>");
            System.out.println("Valid");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
