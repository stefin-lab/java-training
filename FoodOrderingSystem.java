
abstract class User {

    private int userId;
    private String name;
    private String email;
    private String password;
    private String phone;

    public User(int userId, String name, String email,
                String password, String phone) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public boolean login(String email, String password) {
        return this.email.equals(email)
                && this.password.equals(password);
    }

    public void updatePhone(String phone) {
        if (phone != null && phone.matches("\\d{10}")) {
            this.phone = phone;
        } else {
            System.out.println("Invalid phone number!");
        }
    }

    public void displayDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    abstract void displayRole();
}

// CUSTOMER CLASS
class Customer extends User {

    private String address;
    private int loyaltyPoints;

    public Customer(int id, String name, String email,
                    String password, String phone,
                    String address) {

        super(id, name, email, password, phone);

        this.address = address;
        this.loyaltyPoints = 0;
    }

    public String getAddress() {
        return address;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void addPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
        }
    }

    // METHOD OVERLOADING
    public void placeOrder() {
        System.out.println("Order request received.");
    }

    public void placeOrder(String foodName) {
        System.out.println("Ordering: " + foodName);
    }

    public void placeOrder(String foodName, int quantity) {
        System.out.println(
            "Ordering " + quantity + " " + foodName
        );
    }

    // METHOD OVERRIDING
    @Override
    void displayRole() {
        System.out.println("Role: Customer");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Address: " + address);
        System.out.println("Loyalty Points: " + loyaltyPoints);
    }
}

// ADMIN CLASS
class Admin extends User {

    private String department;
    private int experience;

    public Admin(int id, String name, String email,
                 String password, String phone,
                 String department, int experience) {

        super(id, name, email, password, phone);

        this.department = department;
        this.experience = experience;
    }

    public void addRestaurant(String restaurantName) {
        System.out.println("Restaurant added: " + restaurantName);
    }

    public void removeRestaurant(String restaurantName) {
        System.out.println("Restaurant removed: " + restaurantName);
    }

    public void manageUsers() {
        System.out.println("Managing customer accounts.");
    }

    @Override
    void displayRole() {
        System.out.println("Role: Administrator");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
        System.out.println("Experience: " + experience);
    }
}

// RESTAURANT CLASS
class Restaurant {

    private int restaurantId;
    private String restaurantName;
    private String location;
    private String phone;
    private boolean available;

    private static int totalRestaurants = 0;

    public Restaurant(int id, String name,
                      String location, String phone) {

        this.restaurantId = id;
        this.restaurantName = name;
        this.location = location;
        this.phone = phone;
        this.available = true;

        totalRestaurants++;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayRestaurant() {
        System.out.println("Restaurant ID: " + restaurantId);
        System.out.println("Name: " + restaurantName);
        System.out.println("Location: " + location);
        System.out.println("Phone: " + phone);
        System.out.println("Available: " + available);
    }

    public static int getTotalRestaurants() {
        return totalRestaurants;
    }
}

// FOOD ITEM ABSTRACT CLASS
abstract class FoodItem {

    private int foodId;
    private String foodName;
    private double price;
    private boolean available;

    public FoodItem(int id, String name, double price) {

        if (price <= 0) {
            throw new IllegalArgumentException(
                "Price must be positive."
            );
        }

        this.foodId = id;
        this.foodName = name;
        this.price = price;
        this.available = true;
    }

    public int getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    abstract String getCategory();

    public void displayFood() {
        System.out.println("Food ID: " + foodId);
        System.out.println("Food Name: " + foodName);
        System.out.println("Price: Rs. " + price);
        System.out.println("Category: " + getCategory());
        System.out.println("Available: " + available);
    }
}

// VEG FOOD
class VegFood extends FoodItem {

    public VegFood(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    String getCategory() {
        return "Vegetarian";
    }
}

// NON VEG FOOD
class NonVegFood extends FoodItem {

    public NonVegFood(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    String getCategory() {
        return "Non-Vegetarian";
    }
}

// MAIN CLASS
class Main {

    public static void main(String[] args) {

        Customer customer = new Customer(
            101,
            "Shahin",
            "shahin@gmail.com",
            "12345",
            "9876543210",
            "Coimbatore"
        );

        Admin admin = new Admin(
            1,
            "Admin",
            "admin@gmail.com",
            "admin123",
            "9999999999",
            "Management",
            5
        );

        Restaurant restaurant = new Restaurant(
            1,
            "FoodHub",
            "Coimbatore",
            "9876543210"
        );

        FoodItem food1 = new VegFood(
            101, "Veg Burger", 100
        );

        FoodItem food2 = new NonVegFood(
            102, "Chicken Biriyani", 180
        );

        System.out.println("===== CUSTOMER =====");

        customer.displayRole();
        customer.displayDetails();

        System.out.println("\n===== METHOD OVERLOADING =====");

        customer.placeOrder();
        customer.placeOrder("Pizza");
        customer.placeOrder("Biriyani", 2);

        System.out.println("\n===== ADMIN =====");

        admin.displayRole();
        admin.displayDetails();

        System.out.println("\n===== RESTAURANT =====");

        restaurant.displayRestaurant();

        System.out.println("\n===== FOOD MENU =====");

        food1.displayFood();

        System.out.println();

        food2.displayFood();

        System.out.println("\nTotal Restaurants: "
                + Restaurant.getTotalRestaurants());

        System.out.println("\n===== LOGIN TEST =====");

        System.out.println(
            customer.login("shahin@gmail.com", "12345")
            ? "Login Successful"
            : "Login Failed"
        );
    }
}
