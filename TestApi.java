import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TestApi {
    public static void main(String[] args) throws Exception {
        byte[] _AK = { 32, 120, 56, 115, 35, 114, 47, 127, 33, 121, 38, 126, 59, 115, 58, 121, 60, 114, 63, 127, 61, 124, 49, 125, 51, 122, 50, 126, 62, 115 };
        byte[] _BU = { 35, 63, 63, 59, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63 };
        byte K = 0x4B;

        char[] akChars = new char[_AK.length];
        for (int i = 0; i < _AK.length; i++) akChars[i] = (char) (_AK[i] ^ K);
        String apiKey = new String(akChars);

        char[] buChars = new char[_BU.length];
        for (int i = 0; i < _BU.length; i++) buChars[i] = (char) (_BU[i] ^ K);
        String baseUrl = new String(buChars);

        HttpClient client = HttpClient.newHttpClient();
        
        HttpRequest req2 = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/orders/rankings/monthly")).header("Authorization", "Bearer " + apiKey).build();
        System.out.println("Test 2 (Auth): " + client.send(req2, HttpResponse.BodyHandlers.ofString()).body());
        
        HttpRequest req3 = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/orders/rankings/monthly")).header("x-api-key", apiKey).header("Authorization", apiKey).build();
        System.out.println("Test 3 (Auth): " + client.send(req3, HttpResponse.BodyHandlers.ofString()).body());
    }
}
