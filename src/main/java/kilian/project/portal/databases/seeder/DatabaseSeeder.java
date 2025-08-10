package kilian.project.portal.databases.seeder;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import kilian.project.portal.modules.users.entities.User;
import kilian.project.portal.modules.users.entities.UserCatalogue;
import kilian.project.portal.modules.users.repositories.UserRepository;
import kilian.project.portal.modules.users.repositories.UserCatalogueRepository;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final UserCatalogueRepository userCatalogueRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("Seeder seeding ...");
        if(this.isTableEmpty()){
            System.out.println("Creating dummy user catalogues...");
            createDummyUserCatalogues();
            System.out.println("Creating 9 dummy users with specific passwords...");
            createDummyUsers();
            System.out.println("Dummy data created successfully!");
        }
    }

    @Transactional(readOnly = true)
    protected boolean isTableEmpty(){
        return userRepository.count() == 0 && userCatalogueRepository.count() == 0;
    }

    @Transactional
    protected void createDummyUserCatalogues() {
        UserCatalogue[] catalogues = {
            new UserCatalogue("Administrators"),
            new UserCatalogue("Managers"),
            new UserCatalogue("Employees"),
            new UserCatalogue("Guests")
        };

        userCatalogueRepository.saveAll(Arrays.asList(catalogues));
    }

    @Transactional
    protected void createDummyUsers() {
        // Get catalogue entities - use findFirstByName to avoid duplicate issues
        UserCatalogue adminCatalogue = userCatalogueRepository.findFirstByName("Administrators");
        UserCatalogue managerCatalogue = userCatalogueRepository.findFirstByName("Managers");
        UserCatalogue employeeCatalogue = userCatalogueRepository.findFirstByName("Employees");
        UserCatalogue guestCatalogue = userCatalogueRepository.findFirstByName("Guests");

        User[] dummyUsers = {
            // Administrators
            new User(adminCatalogue.getId(), "John Doe", "john.doe@example.com", passwordEncoder.encode("admin123"), "+1234567890", "123 Main St, New York, NY", "https://via.placeholder.com/150", 28),
            new User(adminCatalogue.getId(), "Jane Smith", "jane.smith@example.com", passwordEncoder.encode("admin456"), "+1234567891", "456 Oak Ave, Los Angeles, CA", "https://via.placeholder.com/150", 32),
            
            // Managers
            new User(managerCatalogue.getId(), "Mike Johnson", "mike.johnson@example.com", passwordEncoder.encode("manager123"), "+1234567892", "789 Pine Rd, Chicago, IL", "https://via.placeholder.com/150", 25),
            new User(managerCatalogue.getId(), "Sarah Wilson", "sarah.wilson@example.com", passwordEncoder.encode("manager456"), "+1234567893", "321 Elm St, Houston, TX", "https://via.placeholder.com/150", 29),
            new User(managerCatalogue.getId(), "David Brown", "david.brown@example.com", passwordEncoder.encode("manager789"), "+1234567894", "654 Maple Dr, Phoenix, AZ", "https://via.placeholder.com/150", 35),
            
            // Employees
            new User(employeeCatalogue.getId(), "Emily Davis", "emily.davis@example.com", passwordEncoder.encode("employee123"), "+1234567895", "987 Cedar Ln, Philadelphia, PA", "https://via.placeholder.com/150", 27),
            new User(employeeCatalogue.getId(), "Robert Miller", "robert.miller@example.com", passwordEncoder.encode("employee456"), "+1234567896", "147 Birch Way, San Antonio, TX", "https://via.placeholder.com/150", 31),
            new User(employeeCatalogue.getId(), "Lisa Garcia", "lisa.garcia@example.com", passwordEncoder.encode("employee789"), "+1234567897", "258 Spruce Ct, San Diego, CA", "https://via.placeholder.com/150", 26),
            
            // Guests
            new User(guestCatalogue.getId(), "James Taylor", "james.taylor@example.com", passwordEncoder.encode("guest123"), "+1234567898", "369 Willow Pl, Dallas, TX", "https://via.placeholder.com/150", 33)
        };

        userRepository.saveAll(Arrays.asList(dummyUsers));
    }
}