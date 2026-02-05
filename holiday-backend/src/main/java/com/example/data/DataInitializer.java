/*package com.example.data;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.entity.HolidayPackage;
import com.example.repository.HolidayPackageRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private HolidayPackageRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Clear existing data (optional, for fresh start)
        // repository.deleteAll();

        if (repository.count() == 0) {
            HolidayPackage pkg1 = new HolidayPackage();
            pkg1.setName("Bali Beach Escape");
            pkg1.setDescription("7 days of sun, sand, and relaxation in Bali");
            pkg1.setInclusions("Hotel Stay, Breakfast, Airport Transfer, Visa Assistance");
            pkg1.setActivities("Beach Visit, Spa Session, Temple Tour, Water Sports");
            repository.save(pkg1);

            HolidayPackage pkg2 = new HolidayPackage();
            pkg2.setName("Dubai Luxury Tour");
            pkg2.setDescription("5-star experience in the city of gold");
            pkg2.setInclusions("5-Star Hotel, All Meals, Desert Safari, City Tour");
            pkg2.setActivities("Burj Khalifa Visit, Shopping, Yacht Cruise");
            repository.save(pkg2);

            System.out.println("=== SAMPLE PACKAGES ADDED SUCCESSFULLY! ===");
            System.out.println("Total packages: " + repository.count());
        } else {
            System.out.println("Packages already exist. Total: " + repository.count());
        }
    }
}*/
package com.example.data;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.entity.HolidayPackage;
import com.example.repository.HolidayPackageRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private HolidayPackageRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Clear existing data (optional)
        // repository.deleteAll();

        // Check if data already exists
        if (repository.count() == 0) {
            
            // Package 1
            HolidayPackage pkg1 = new HolidayPackage();
            pkg1.setName("Beach Paradise - Bali");
            pkg1.setDescription("Relax on pristine beaches with spa and water sports");
            pkg1.setInclusions("Hotel,Meals,Airport Transfer,Spa");
            pkg1.setActivities("Swimming,Surfing,Snorkeling,Beach Volleyball");
            repository.save(pkg1);

            // Package 2
            HolidayPackage pkg2 = new HolidayPackage();
            pkg2.setName("Mountain Adventure - Swiss Alps");
            pkg2.setDescription("Experience breathtaking mountain views and adventure sports");
            pkg2.setInclusions("Hotel,Breakfast,Ski Pass,Equipment Rental");
            pkg2.setActivities("Skiing,Hiking,Mountain Climbing,Cable Car Rides");
            repository.save(pkg2);

            // Package 3
            HolidayPackage pkg3 = new HolidayPackage();
            pkg3.setName("City Explorer - European Cities");
            pkg3.setDescription("Visit Paris, Rome, and Barcelona with guided tours");
            pkg3.setInclusions("Hotel,Breakfast,Train Tickets,City Tours");
            pkg3.setActivities("Sightseeing,Museum Visits,Shopping,Fine Dining");
            repository.save(pkg3);

            // ADD MORE PACKAGES HERE
            
            // Package 4 - Desert Safari
            HolidayPackage pkg4 = new HolidayPackage();
            pkg4.setName("Desert Safari Dubai");
            pkg4.setDescription("Experience thrilling dune bashing and Bedouin culture");
            pkg4.setInclusions("Desert Camp,BBQ Dinner,Camel Ride,Dance Show");
            pkg4.setActivities("Dune Bashing,Sandboarding,Henna Painting,Falcon Photography");
            repository.save(pkg4);

            // Package 5 - Thailand Islands
            HolidayPackage pkg5 = new HolidayPackage();
            pkg5.setName("Thailand Island Hopping");
            pkg5.setDescription("Explore beautiful islands of Phuket and Phi Phi");
            pkg5.setInclusions("Island Tours,Speedboat,Snorkeling Gear,Lunch");
            pkg5.setActivities("Snorkeling,Swimming,Beach Volleyball,Kayaking");
            repository.save(pkg5);

            // Package 6 - Paris
            HolidayPackage pkg6 = new HolidayPackage();
            pkg6.setName("Paris Romantic Getaway");
            pkg6.setDescription("Experience city of love with Eiffel Tower and Seine cruise");
            pkg6.setInclusions("Hotel,Breakfast,Eiffel Tickets,Seine Cruise,City Tour");
            pkg6.setActivities("Eiffel Tower,Seine Cruise,Louvre Museum,Shopping,Fine Dining");
            repository.save(pkg6);

            // Package 7 - Japan
            HolidayPackage pkg7 = new HolidayPackage();
            pkg7.setName("Japan Cherry Blossom Tour");
            pkg7.setDescription("Witness stunning cherry blossoms in Tokyo and Kyoto");
            pkg7.setInclusions("Accommodation,Breakfast,Train Pass,Temple Entry,Guide");
            pkg7.setActivities("Temple Visits,Garden Tours,Tea Ceremony,Traditional Dinner");
            repository.save(pkg7);

            // Package 8 - Kenya Safari
            HolidayPackage pkg8 = new HolidayPackage();
            pkg8.setName("African Safari Kenya");
            pkg8.setDescription("Wildlife adventure in Maasai Mara National Reserve");
            pkg8.setInclusions("Safari Vehicle,Accommodation,All Meals,Park Entry,Guide");
            pkg8.setActivities("Game Drives,Wildlife Photography,Maasai Village,Bush Dinner");
            repository.save(pkg8);

            // Package 9 - New Zealand
            HolidayPackage pkg9 = new HolidayPackage();
            pkg9.setName("New Zealand Adventure");
            pkg9.setDescription("Explore stunning landscapes and adventure sports");
            pkg9.setInclusions("Rental Car,Accommodation,Breakfast,Activity Passes");
            pkg9.setActivities("Bungee Jumping,Skydiving,Hiking,Jet Boating,Wine Tasting");
            repository.save(pkg9);

            // Package 10 - Maldives
            HolidayPackage pkg10 = new HolidayPackage();
            pkg10.setName("Maldives Luxury Resort");
            pkg10.setDescription("Ultimate relaxation in overwater bungalows");
            pkg10.setInclusions("Overwater Villa,All Meals,Spa Access,Water Sports");
            pkg10.setActivities("Snorkeling,Diving,Spa Treatments,Sunset Cruise,Private Beach");
            repository.save(pkg10);

            System.out.println("✅ Sample data initialized successfully!");
        }
    }
}
