package com.example.stylenest.utils;

import com.example.stylenest.models.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {

    private static final String[] BRANDS = {"StyleNest", "Zara", "H&M", "Nike", "Adidas", "Gucci", "Prada", "ASOS", "Levi's", "Puma"};
    
    public static List<Product> generateProducts(String category, int count) {
        List<Product> products = new ArrayList<>();
        Random random = new Random();
        
        String query = category.toLowerCase();
        
        // Better tags for LoremFlickr to ensure fashion/clothing photos and avoid random cats
        String baseTopic = "fashion,clothes";
        String subTopic = "";
        
        if (query.contains("women")) {
            subTopic = "woman,dress,clothing";
        } else if (query.contains("men")) {
            subTopic = "man,shirt,clothing";
        } else if (query.contains("kids") || query.contains("children")) {
            subTopic = "child,kids,clothing";
        } else if (query.contains("shoes")) {
            subTopic = "shoes,footwear";
        } else if (query.contains("jewelry")) {
            subTopic = "jewelry,necklace,gold";
        } else if (query.contains("accessories")) {
            subTopic = "handbag,watch,fashion";
        } else if (query.contains("active")) {
            subTopic = "sportswear,gym,clothing";
        } else if (query.contains("jacket")) {
            subTopic = "jacket,outerwear";
        } else {
            subTopic = "fashion,apparel";
        }

        for (int i = 1; i <= count; i++) {
            String name = category + " Item #" + i;
            String brand = BRANDS[random.nextInt(BRANDS.length)];
            String price = "$" + (random.nextInt(200) + 20) + ".99";
            
            // Randomly select a few fashion related keywords
            String imageUrl = "https://loremflickr.com/500/700/" + baseTopic + "," + subTopic + "/all?lock=" + (category.hashCode() + i + random.nextInt(1000));
            
            products.add(new Product(name, brand, price, imageUrl));
        }
        return products;
    }
}