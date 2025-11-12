package controller;


import model.CuacaData;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;


public class CekCuacaHelper {
     private static final String API_KEY = "9e54268f7cdcd79f072f849401feb6e8"; // OpenWeatherMap API key

    public static CuacaData getDataCuaca(String kota) {
    try {
        // trim & ganti spasi dengan %20 agar URL valid
        String kotaUrl = kota.trim().replace(" ", "%20");

        // URL API global, lang=id untuk bahasa Indonesia tetap bisa
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                            + kotaUrl + "&units=metric&appid=" + API_KEY + "&lang=en";

        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        JSONObject json = new JSONObject(response.toString());

        double suhu = json.getJSONObject("main").getDouble("temp");
        int kelembaban = json.getJSONObject("main").getInt("humidity");
        double tekanan = json.getJSONObject("main").getDouble("pressure");
        double kecepatanAngin = json.getJSONObject("wind").getDouble("speed");
        double jarakPandang = json.has("visibility") ? json.getDouble("visibility") / 1000.0 : 0;
        String deskripsi = json.getJSONArray("weather").getJSONObject(0).getString("description");
        String waktu = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());

        return new CuacaData(kota, suhu, deskripsi, kelembaban, tekanan, kecepatanAngin, jarakPandang, waktu);

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
    }
    
 
}
