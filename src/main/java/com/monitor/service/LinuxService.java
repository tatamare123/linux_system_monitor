package com.monitor.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class LinuxService {
	
	public String executeCommand(String command) {
		StringBuilder output = new StringBuilder();
        try {
            
            ProcessBuilder processBuilder = new ProcessBuilder();
            processBuilder.command("bash", "-c", command);
            
            Process process = processBuilder.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            int exitCode = process.waitFor();
            if (exitCode != 0) {
                return "Eroare la executarea comenzii.";
            }

        } catch (Exception e) {
            return "Eroare: " + e.getMessage();
        }
        return output.toString();
	}

public static void main(String[] args) {
    LinuxService service = new LinuxService();
    
    
    System.out.println("--- Status Memorie ---");
    System.out.println(service.executeCommand("free -m"));
    
    
    System.out.println("\n--- Uptime Sistem ---");
    System.out.println(service.executeCommand("uptime -p"));
}
}