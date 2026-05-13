import java.io.*;
import java.net.*;

public class CalculatorClient {

    public static void main(String[] args) throws Exception {

        URL url = new URL(
                "http://localhost:8000/add?a=10&b=20");

        HttpURLConnection con =
                (HttpURLConnection) url.openConnection();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        System.out.println(br.readLine());

        br.close();
    }
}