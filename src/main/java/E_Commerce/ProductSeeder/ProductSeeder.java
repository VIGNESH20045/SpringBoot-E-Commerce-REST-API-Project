package E_Commerce.ProductSeeder;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import E_Commerce.Product;
import E_Commerce.Repository.ProductRepository;

@Component
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    private  ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
       if(productRepository.count() == 0){
        List<Product> demProducts = List.of(
        new Product(null, "Apple iPhone 16", 169000.0,
            "Advanced AI-driven features with premium design",
            "Electronics", 9.9, "Amazon", 10, List.of("/products/Apple_iPhone_16.webp")),

        new Product(null, "Samsung Galaxy S24 Ultra", 159999.0,
                "Flagship Android phone with powerful camera and AI features",
                "Electronics", 9.7, "Flipkart", 15,List.of("/products/Samsung_Galaxy_S24 Ultra.webp")),

        new Product(null, "OnePlus 12 Pro", 74999.0,
                "Fast performance with smooth AMOLED display",
                "Electronics", 9.5, "Amazon", 20,List.of("/products/OnePlus_12_Pro.png")),

        new Product( null, "Google Pixel 9 Pro", 139999.0,
                "Best-in-class AI camera and clean Android experience",
                "Electronics", 9.6, "Flipkart", 12,List.of("/products/Google_Pixel_9_Pro.webp")),

        new Product(null, "Xiaomi 14 Ultra", 99999.0,
                "Professional-grade camera with flagship performance",
                "Electronics", 9.4, "Amazon", 18, List.of("/products/Xiaomi_14_Ultra.webp")),

        new Product(null, "Sony Xperia 1 VI", 129999.0,
                "Cinematic display with professional camera controls",
                "Electronics", 9.2, "Amazon", 8,List.of("/products/Sony_Xperia_1_VI.jpg")),

        new Product(null, "Nothing Phone (3)", 59999.0,
                "Minimal design with clean software and unique glyph interface",
                "Electronics", 9.1, "Flipkart", 25,List.of("/products/Nothing_Phone_(3).webp")),

       
        new Product(null, "Vivo X100 Pro", 89999.0,
                "Zeiss-powered camera with excellent low-light performance",
                "Electronics", 9.3, "Flipkart", 14,List.of("/products/Vivo_X100_Pro.png")),

       

        new Product(null, "Men Formal Shirt", 1499.0,
                "Cotton slim-fit formal shirt for office wear",
                "Shirt", 8.8, "Amazon", 40, List.of("/products/Men_Formal_Shirt.webp")),

        new Product(null, "Men Round Neck T-Shirt", 799.0,
                "Comfortable cotton t-shirt for daily use",
                "T-Shirt", 8.6, "Flipkart", 60,List.of("/products/Men_Round_Neck_T-Shirt.jpg")),

        new Product(null, "HP Pavilion Laptop", 67999.0,
                "Powerful laptop for work and entertainment",
                "Laptop", 9.2, "Amazon", 12,List.of("/products/HP_Pavilion_Laptop.jpg")),

        new Product(null, "Sony Wireless Headphones", 12999.0,
                "Noise cancelling over-ear headphones",
                "Headphones", 9.1, "Flipkart", 18,List.of("/products/Sony_Wireless_Headphones.avif")),

        new Product(null, "Mi 33W Mobile Charger", 1999.0,
                "Fast charging adapter with USB-C support",
                "Mobile Charger", 8.9, "Amazon", 35,List.of("/products/Mi_33W_Mobile_Charger.jpg")),

        new Product(null, "Amul Grocery Combo Pack", 999.0,
                "Daily essentials grocery items combo",
                "Grocery", 8.5, "Amazon", 50,List.of("/products/1.jpg")),

        new Product(null, "Prestige Electric Grill", 4499.0,
                "Electric grill for healthy indoor cooking",
                "Grill Item", 9.0, "Flipkart", 15,List.of("/products/Prestige_Electric_Grill.jpg")),

        new Product(null, "Boat Airdopes 141", 2999.0,
                "True wireless earbuds with long battery life",
                "Earbuds", 8.7, "Amazon", 45, List.of("/products/Boat_Airdopes_141.jpeg")),

        new Product(null, "Lenovo Wireless Mouse", 999.0,
                "Ergonomic wireless mouse for office use",
                "Accessories", 8.4, "Flipkart", 70,List.of("/products/Lenovo_Wireless_Mouse.jpg"))
        );
        productRepository.saveAll(demProducts);
        System.out.print("Seeded Demo Products");

       }else{
        System.out.print("Product Alread Exists! Skippin seed");
       }
    }
    
}
