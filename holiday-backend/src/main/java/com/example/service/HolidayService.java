/*package com.example.service;

import com.example.entity.HolidayPackage;
import com.example.repository.HolidayPackageRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HolidayService {

    private static final Logger logger = LogManager.getLogger(HolidayService.class);

    @Autowired
    private HolidayPackageRepository repo;

    // Updated search with keyword filtering
    public List<HolidayPackage> searchPackages(String query) {
        logger.debug("Searching packages with query: {}", query);

        List<HolidayPackage> allPackages = repo.findAll();

        if (query == null || query.trim().isEmpty()) {
            return allPackages;
        }

        String lowerQuery = query.toLowerCase().trim();

        return allPackages.stream()
                .filter(pkg ->
                        pkg.getName().toLowerCase().contains(lowerQuery) ||
                        (pkg.getDescription() != null && pkg.getDescription().toLowerCase().contains(lowerQuery))
                )
                .collect(Collectors.toList());
    }

    // View inclusions
    public String viewInclusions(Long packageId) {
        Optional<HolidayPackage> pkg = repo.findById(packageId);
        if (pkg.isPresent()) {
            return pkg.get().getInclusions();
        }
        throw new RuntimeException("Package not found");
    }

    // Remove activity (comma-separated string)
    public HolidayPackage removeActivity(Long packageId, String activity) {
        Optional<HolidayPackage> pkgOpt = repo.findById(packageId);
        if (pkgOpt.isPresent()) {
            HolidayPackage pkg = pkgOpt.get();
            String activities = pkg.getActivities();
            if (activities != null && !activities.isEmpty()) {
                // Remove the activity (case-insensitive for better UX)
                activities = activities.replaceAll("(?i)" + activity.trim(), "");
                // Clean up commas
                activities = activities.replaceAll(",\\s*,", ",");
                activities = activities.replaceAll("^,\\s*|\\s*,$", "").trim();
                pkg.setActivities(activities);
            }
            return repo.save(pkg);
        }
        throw new RuntimeException("Package not found");
    }

    // Download brochure as PDF
    public ByteArrayInputStream downloadBrochure(Long packageId) {
        Optional<HolidayPackage> pkgOpt = repo.findById(packageId);
        if (pkgOpt.isPresent()) {
            HolidayPackage pkg = pkgOpt.get();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                Document document = new Document();
                PdfWriter.getInstance(document, out);
                document.open();

                document.add(new Paragraph("Holiday Package: " + pkg.getName()));
                document.add(new Paragraph(""));
                document.add(new Paragraph("Description: " + pkg.getDescription()));
                document.add(new Paragraph(""));
                document.add(new Paragraph("Inclusions: " + pkg.getInclusions()));
                document.add(new Paragraph(""));
                document.add(new Paragraph("Activities: " + pkg.getActivities()));

                document.close();
            } catch (Exception e) {
                logger.error("Error generating PDF", e);
                throw new RuntimeException("PDF generation failed");
            }
            return new ByteArrayInputStream(out.toByteArray());
        }
        throw new RuntimeException("Package not found");
    }
}*/
package com.example.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.HolidayPackage;
import com.example.repository.HolidayPackageRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class HolidayService {
    private static final Logger logger = LogManager.getLogger(HolidayService.class);

    @Autowired
    private HolidayPackageRepository repo;

    // Search packages by name, description, or activities
    public List<HolidayPackage> searchPackages(String query) {
        logger.debug("Searching packages with query: {}", query);
        
        // If no query provided, return all packages
        if (query == null || query.trim().isEmpty()) {
            return repo.findAll();
        }
        
        // Filter packages by query (case-insensitive search)
        String lowerQuery = query.toLowerCase().trim();
        
        return repo.findAll().stream()
            .filter(pkg -> 
                (pkg.getName() != null && pkg.getName().toLowerCase().contains(lowerQuery)) ||
                (pkg.getDescription() != null && pkg.getDescription().toLowerCase().contains(lowerQuery)) ||
                (pkg.getActivities() != null && pkg.getActivities().toLowerCase().contains(lowerQuery)) ||
                (pkg.getInclusions() != null && pkg.getInclusions().toLowerCase().contains(lowerQuery))
            )
            .collect(Collectors.toList());
    }

    // View inclusions
    public String viewInclusions(Long packageId) {
        Optional<HolidayPackage> pkg = repo.findById(packageId);
        if (pkg.isPresent()) {
            return pkg.get().getInclusions();
        }
        throw new RuntimeException("Package not found");
    }

    // Remove activity (assume activities are comma-separated string)
    public HolidayPackage removeActivity(Long packageId, String activity) {
        Optional<HolidayPackage> pkgOpt = repo.findById(packageId);
        if (pkgOpt.isPresent()) {
            HolidayPackage pkg = pkgOpt.get();
            String activities = pkg.getActivities();
            if (activities != null) {
                activities = activities.replace(activity + ",", "").replace("," + activity, "").replace(activity, "");
                pkg.setActivities(activities.trim());
                return repo.save(pkg);
            }
            throw new RuntimeException("No activities to remove");
        }
        throw new RuntimeException("Package not found");
    }

    // Download brochure as PDF bytes
    public ByteArrayInputStream downloadBrochure(Long packageId) {
        Optional<HolidayPackage> pkg = repo.findById(packageId);
        if (pkg.isPresent()) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                Document document = new Document();
                PdfWriter.getInstance(document, out);
                document.open();
                document.add(new Paragraph("Holiday Package: " + pkg.get().getName()));
                document.add(new Paragraph("Description: " + pkg.get().getDescription()));
                document.add(new Paragraph("Inclusions: " + pkg.get().getInclusions()));
                document.add(new Paragraph("Activities: " + pkg.get().getActivities()));
                document.close();
            } catch (Exception e) {
                logger.error("Error generating PDF", e);
                throw new RuntimeException("PDF generation failed");
            }
            return new ByteArrayInputStream(out.toByteArray());
        }
        throw new RuntimeException("Package not found");
    }
}