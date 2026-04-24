package com.example.HungryHubServer.config;

import com.example.HungryHubServer.model.MenuItem;
import com.example.HungryHubServer.model.Restaurant;
import com.example.HungryHubServer.model.User;
import com.example.HungryHubServer.repository.MenuItemRepository;
import com.example.HungryHubServer.repository.RestaurantRepository;
import com.example.HungryHubServer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Autowired
    private MenuItemRepository menuItemRepo;

    @Autowired
    private UserRepository userRepo;

    @Override
    public void run(String... args) {
        System.out.println("🚀 Starting data seeding process...");
        seedRestaurants();
        seedUsers();
        
        System.out.println("✅ Seeding complete!");
        System.out.println("   → Restaurants in DB: " + restaurantRepo.count());
        System.out.println("   → Menu Items in DB: " + menuItemRepo.count());
    }

    private void seedRestaurants() {
        // Pizza Palace
        if (!restaurantRepo.existsByName("Pizza Palace")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Pizza Palace", "Authentic Italian wood-fired pizza", "Italian",
                "123 Main St, Colombo 03", "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=400",
                4.5, true, 2.99, 25
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Margherita Pizza", "Fresh tomato, mozzarella, basil", "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=300", "Main", 12.99, r.getId()),
                new MenuItem("Pepperoni Pizza", "Classic pepperoni with extra cheese", "https://images.unsplash.com/photo-1628840042765-356cda07504e?w=300", "Main", 14.99, r.getId()),
                new MenuItem("Garlic Bread", "Crispy garlic butter bread", "https://images.unsplash.com/photo-1619535860434-ba1d8fa12536?w=300", "Appetizer", 5.99, r.getId())
            ));
        }

        // Dragon Wok
        if (!restaurantRepo.existsByName("Dragon Wok")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Dragon Wok", "Traditional Chinese cuisine", "Chinese",
                "456 Oak Ave, Colombo 05", "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=400",
                4.2, true, 3.49, 35
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Kung Pao Chicken", "Spicy stir-fried chicken", "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=300", "Main", 13.99, r.getId()),
                new MenuItem("Fried Rice", "Egg fried rice", "https://images.unsplash.com/photo-1603133872878-684f208fb84b?w=300", "Main", 9.99, r.getId())
            ));
        }
        // Spice Garden
        if (!restaurantRepo.existsByName("Spice Garden")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Spice Garden", "Rich and flavorful Indian dishes", "Indian",
                "789 Elm Blvd, Colombo 07", "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400",
                4.7, true, 1.99, 30
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Butter Chicken", "Creamy tomato curry", "https://images.unsplash.com/photo-1603894584373-5ac82b2ae398?w=300", "Main", 15.99, r.getId()),
                new MenuItem("Chicken Biryani", "Aromatic rice with chicken", "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=300", "Main", 13.99, r.getId())
            ));
        }
        // Burger Barn
        if (!restaurantRepo.existsByName("Burger Barn")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Burger Barn", "Juicy handcrafted burgers", "American",
                "321 Galle Rd, Colombo 04", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400",
                4.3, true, 2.49, 20
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Classic Cheeseburger", "Beef patty, cheddar", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=300", "Main", 10.99, r.getId()),
                new MenuItem("Crispy Fries", "Golden french fries", "https://images.unsplash.com/photo-1573080496219-bb080dd4f877?w=300", "Appetizer", 4.99, r.getId())
            ));
        }
        // Sushi Zen
        if (!restaurantRepo.existsByName("Sushi Zen")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Sushi Zen", "Japanese sushi and sashimi", "Japanese",
                "55 Ocean Drive, Colombo 03", "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400",
                4.8, true, 4.99, 45
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Salmon Nigiri", "Fresh salmon over rice", "https://images.unsplash.com/photo-1584270354949-c26b0d5b4a0c?w=300", "Main", 15.99, r.getId()),
                new MenuItem("Dragon Roll", "Tempura shrimp, avocado", "https://images.unsplash.com/photo-1617196034183-421b4917c92d?w=300", "Main", 18.99, r.getId())
            ));
        }

        // Taco Fiesta
        if (!restaurantRepo.existsByName("Taco Fiesta")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Taco Fiesta", "Mexican tacos and burritos", "Mexican",
                "88 Spice Ave, Colombo 02", "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400",
                4.4, true, 2.99, 30
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Beef Tacos", "Soft corn tortillas with beef", "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=300", "Main", 12.99, r.getId()),
                new MenuItem("Nachos Supreme", "Chips with cheese and salsa", "https://images.unsplash.com/photo-1513456852971-30c0b8199d4d?w=300", "Appetizer", 9.99, r.getId())
            ));
        }

        // Steak House
        if (!restaurantRepo.existsByName("Steak House")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Steak House", "Premium cuts of meat", "American",
                "10 High Street, Colombo 07", "https://images.unsplash.com/photo-1546241072-48010ad2862c?w=400",
                4.6, true, 5.99, 40
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Ribeye Steak", "12oz grilled ribeye", "https://images.unsplash.com/photo-1546241072-48010ad2862c?w=300", "Main", 28.99, r.getId()),
                new MenuItem("Mashed Potatoes", "Creamy garlic mash", "https://images.unsplash.com/photo-1534939561126-755ecf1588b0?w=300", "Appetizer", 6.99, r.getId())
            ));
        }

        // Waffle World
        if (!restaurantRepo.existsByName("Waffle World")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "Waffle World", "Sweet and savory waffles", "Dessert",
                "22 Sugar Lane, Colombo 05", "https://images.unsplash.com/photo-1562376552-0d160a2f238d?w=400",
                4.9, true, 1.49, 15
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Belgian Waffle", "Waffle with syrup", "https://images.unsplash.com/photo-1562376552-0d160a2f238d?w=300", "Main", 8.99, r.getId()),
                new MenuItem("Chocolate Waffle", "Nutella and strawberries", "https://images.unsplash.com/photo-1593134257782-e89567b7684d?w=300", "Main", 10.99, r.getId())
            ));
        }

        // The Green Bowl
        if (!restaurantRepo.existsByName("The Green Bowl")) {
            Restaurant r = restaurantRepo.save(new Restaurant(
                "The Green Bowl", "Nutritious salads and grain bowls", "Healthy",
                "15 Park Way, Colombo 07", "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400",
                4.7, true, 2.99, 20
            ));
            menuItemRepo.saveAll(Arrays.asList(
                new MenuItem("Quinoa Salad Bowl", "Quinoa, kale, avocado", "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=300", "Main", 14.99, r.getId()),
                new MenuItem("Green Detox Juice", "Spinach, cucumber, apple", "https://images.unsplash.com/photo-1622597467836-f38f56607f24?w=300", "Drink", 6.99, r.getId())
            ));
        }
    }

    private void seedUsers() {
        if (userRepo.count() == 0) {
            User demo = new User("demo", "demo123", "demo@hungryhub.com",
                                 "Demo User", "100 Test Street, Colombo", "0771234567");
            userRepo.save(demo);
            System.out.println("✅ Demo user seeded.");
        }
    }
}
