package com.example.controller;

import com.example.entity.HolidayPackage;
import com.example.service.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/packages")
@CrossOrigin(origins = "http://localhost:4200")  // Optional extra CORS safety
public class HolidayController {

    @Autowired
    private HolidayService service;

    // Search packages - supports ?query=keyword (e.g., ?query=Bali)
    @GetMapping("/search")
    public List<HolidayPackage> search(@RequestParam(required = false) String query) {
        return service.searchPackages(query);
    }

    // View inclusions for a package
    @GetMapping("/{id}/inclusions")
    public String viewInclusions(@PathVariable Long id) {
        return service.viewInclusions(id);
    }

    // Remove an activity from a package
    @DeleteMapping("/{id}/activities")
    public HolidayPackage removeActivity(@PathVariable Long id, @RequestParam String activity) {
        return service.removeActivity(id, activity);
    }

    // Download brochure as PDF
    @GetMapping("/{id}/brochure")
    public ResponseEntity<InputStreamResource> downloadBrochure(@PathVariable Long id) {
        ByteArrayInputStream pdfStream = service.downloadBrochure(id);

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=holiday-package-" + id + "-brochure.pdf");
        headers.add(HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate");
        headers.add(HttpHeaders.PRAGMA, "no-cache");
        headers.add(HttpHeaders.EXPIRES, "0");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdfStream));
    }
}