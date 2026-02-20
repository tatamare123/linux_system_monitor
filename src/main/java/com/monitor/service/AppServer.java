package com.monitor.service;

import com.monitor.service.LinuxService;
import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class AppServer {
	public static void main(String[] args) throws Exception{
		HttpServer server = HttpServer.create(new InetSocketAddress(8081),0);
		LinuxService linuxService = new LinuxService();
		
		server.createContext("/api/status", exchange ->{
			exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            
            String ramInfo = linuxService.executeCommand("free -m | grep Mem | awk '{print $3}'").trim();
            String response = "{\"usedRamMB\": \"" + ramInfo + "\", \"status\": \"online\"}";

            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        System.out.println("Serverul a pornit pe http://localhost:8081/api/status");
        server.start();
		
	}
}
