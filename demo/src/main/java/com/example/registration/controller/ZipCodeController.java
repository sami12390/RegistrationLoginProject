package com.example.registration.controller;

import com.example.registration.model.Location;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/zipcode")
public class ZipCodeController {

    private static final Map<String, Location> locationMap = Map.ofEntries(
            Map.entry("110001", new Location("India", "Delhi", "Connaught Place")),
            Map.entry("110002", new Location("India", "Delhi", "Daryaganj")),
            Map.entry("110003", new Location("India", "Delhi", "Sansad Marg")),
            Map.entry("110004", new Location("India", "Delhi", "Ashok Nagar")),
            Map.entry("110005", new Location("India", "Delhi", "Karol Bagh")),
            Map.entry("110006", new Location("India", "Delhi", "Mandir Marg")),
            Map.entry("110007", new Location("India", "Delhi", "Daryaganj West")),
            Map.entry("110008", new Location("India", "Delhi", "Rohini")),
            Map.entry("110009", new Location("India", "Delhi", "Lajpat Nagar")),
            Map.entry("110010", new Location("India", "Delhi", "Connaught Place South")),
            Map.entry("110020", new Location("India", "Delhi", "Chattarpur")),
            Map.entry("110021", new Location("India", "Delhi", "Mehrauli")),
            Map.entry("110022", new Location("India", "Delhi", "Saket")),
            Map.entry("110023", new Location("India", "Delhi", "Hauz Khas")),
            Map.entry("110024", new Location("India", "Delhi", "Vasant Kunj")),
            Map.entry("110025", new Location("India", "Delhi", "Okhla")),
            Map.entry("560001", new Location("India", "Karnataka", "Bangalore")),
            Map.entry("560002", new Location("India", "Karnataka", "Bangalore Central")),
            Map.entry("560003", new Location("India", "Karnataka", "Bangalore West")),
            Map.entry("400001", new Location("India", "Maharashtra", "Mumbai Fort")),
            Map.entry("400002", new Location("India", "Maharashtra", "Mumbai CST")),
            Map.entry("500001", new Location("India", "Telangana", "Hyderabad")));

    @GetMapping("/{pin}")
    public Location getLocation(@PathVariable String pin) {
        return locationMap.getOrDefault(pin, null);
    }
}
