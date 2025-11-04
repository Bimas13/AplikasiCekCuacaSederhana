/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Cuaca;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CuacaController {
    // API Key sudah valid
    private final String API_KEY = "4cf3fc9e99f5b7c33fe633b369ea81ac";

    public Cuaca getCuaca(String kota) {
        System.out.println("=== Mulai mengambil data cuaca ===");
        System.out.println("Kota: " + kota);
        System.out.println("API Key: " + API_KEY.substring(0, 8) + "...");
        
        try {
            // Encode nama kota untuk URL
            String kotaEncoded = java.net.URLEncoder.encode(kota, "UTF-8");
            String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                    + kotaEncoded + "&appid=" + API_KEY + "&units=metric";

            System.out.println("URL API: " + urlString);
            
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(10000); // 10 detik timeout
            conn.setReadTimeout(10000);
            conn.connect();

            int responseCode = conn.getResponseCode();
            System.out.println("Response Code: " + responseCode);
            
            // Jika status code bukan 200 = gagal
            if (responseCode != 200) {
                System.err.println("❌ GAGAL! Response code: " + responseCode);
                
                if (responseCode == 401) {
                    System.err.println("Error: API Key tidak valid!");
                } else if (responseCode == 404) {
                    System.err.println("Error: Kota '" + kota + "' tidak ditemukan!");
                } else if (responseCode == 429) {
                    System.err.println("Error: Terlalu banyak request!");
                }
                
                // Baca error response
                try {
                    BufferedReader errorReader = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream())
                    );
                    StringBuilder errorResponse = new StringBuilder();
                    String errorLine;
                    while ((errorLine = errorReader.readLine()) != null) {
                        errorResponse.append(errorLine);
                    }
                    errorReader.close();
                    System.err.println("Error Response: " + errorResponse.toString());
                } catch (Exception e) {
                    System.err.println("Tidak bisa membaca error response");
                }
                
                return null;
            }

            // Baca response
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            String jsonResponse = response.toString();
            System.out.println("Response JSON: " + jsonResponse);

            // Parse JSON
            JSONObject data = new JSONObject(jsonResponse);
            double suhu = data.getJSONObject("main").getDouble("temp");
            String kondisi = data.getJSONArray("weather").getJSONObject(0).getString("main");
            String namaKota = data.getString("name");

            System.out.println("✅ BERHASIL!");
            System.out.println("Kota: " + namaKota);
            System.out.println("Suhu: " + suhu + "°C");
            System.out.println("Kondisi: " + kondisi);
            System.out.println("=== Selesai ===\n");

            return new Cuaca(namaKota, suhu, kondisi);
            
        } catch (java.net.UnknownHostException e) {
            System.err.println("❌ ERROR: Tidak ada koneksi internet!");
            System.err.println("Pastikan komputer terhubung ke internet");
            e.printStackTrace();
            return null;
        } catch (java.net.SocketTimeoutException e) {
            System.err.println("❌ ERROR: Koneksi timeout!");
            System.err.println("Coba lagi dalam beberapa saat");
            e.printStackTrace();
            return null;
        } catch (org.json.JSONException e) {
            System.err.println("❌ ERROR: Gagal parsing JSON!");
            System.err.println("Mungkin format response API berubah");
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("❌ ERROR: " + e.getClass().getName());
            System.err.println("Pesan: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}