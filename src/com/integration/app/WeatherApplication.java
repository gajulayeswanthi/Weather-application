package com.integration.app;
    import java.io.BufferedReader;  
	import java.io.InputStreamReader; 
	import java.net.HttpURLConnection; 
	import java.net.URL; 
	import java.util.Scanner;
	import org.json.JSONObject;  

	
	public class WeatherApplication {
	    public static void main(String[] args) {
	    	// new change added at top
	        try {
	          
	            Scanner scanner = new Scanner(System.in);  
	            System.out.print("Enter city name: ");               
	            String city = scanner.nextLine();        

	            
	            String apiKey = "3570a1e7f5bb16357f5e345180098b3d"; 

	       
	            String urlString = "http://api.openweathermap.org/data/2.5/weather?q=" 
	                               + city + "&units=metric&appid=" + apiKey;


	            URL url = new URL(urlString);

	            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	            conn.setRequestMethod("GET"); 
	            conn.connect(); 

	            int responseCode = conn.getResponseCode();     
	            if (responseCode != 200) {
	                System.out.println("Error: City not found or problem in API");
	            } else {
	                BufferedReader reader = new BufferedReader(
	                        new InputStreamReader(conn.getInputStream()));
	                StringBuilder sb = new StringBuilder();
	                String line;
	                while ((line = reader.readLine()) != null) {
	                    sb.append(line);
	                }
	                reader.close();

	                JSONObject obj = new JSONObject(sb.toString());

	                double temp = obj.getJSONObject("main").getDouble("temp");
	                int humidity = obj.getJSONObject("main").getInt("humidity");
	                String weather = obj.getJSONArray("weather")
	                                   .getJSONObject(0)
	                                   .getString("description");
	                System.out.println("\nCity: " + city);
	                System.out.println("Temperature: " + temp + "°C");
	                System.out.println("Humidity: " + humidity + "%");
	                System.out.println("Weather: " + weather);
	            }

	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	     // new feature added
	    }
	  
}
