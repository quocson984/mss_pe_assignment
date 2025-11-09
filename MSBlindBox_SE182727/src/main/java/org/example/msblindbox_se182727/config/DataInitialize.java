package org.example.msblindbox_se182727.config;

import org.example.msblindbox_se182727.entity.BlindBoxCategories;
import org.example.msblindbox_se182727.entity.BlindBoxes;
import org.example.msblindbox_se182727.repository.BlindBoxRepository;
import org.example.msblindbox_se182727.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.Date;

@Configuration
public class DataInitialize {

    @Bean
    CommandLineRunner commandLineRunner(BlindBoxRepository blindBoxRepository, CategoryRepository categoryRepository) {
        return args -> {
            BlindBoxCategories category = new BlindBoxCategories();
            category.setCategoryName("Fantasy");
            category.setDescription("Mystical creatures, wizards, and legendary beings.");
            category.setRarityLevel("Common to Ultra Rare");
            category.setPriceRange("$10 - $60");
            categoryRepository.save(category);

            BlindBoxCategories category2 = new BlindBoxCategories();
            category2.setCategoryName("Gaming");
            category2.setDescription("Blind boxes featuring characters from popular video games.");
            category2.setRarityLevel("Common to Epic");
            category2.setPriceRange("$25 - $70");
            categoryRepository.save(category2);

            BlindBoxCategories category3 = new BlindBoxCategories();
            category3.setCategoryName("Sci-Fi");
            category3.setDescription("Space, futuristic themes, and robotic collectibles.");
            category3.setRarityLevel("Rare to Legendary");
            category3.setPriceRange("$30 - $80");
            categoryRepository.save(category3);

            BlindBoxCategories category4 = new BlindBoxCategories();
            category4.setCategoryName("Anime");
            category4.setDescription("Popular anime characters and themed mystery figures.");
            category4.setRarityLevel("Common to Legendary");
            category4.setPriceRange("$15 - $100");
            categoryRepository.save(category4);

            BlindBoxCategories category5 = new BlindBoxCategories();
            category5.setCategoryName("Steampunk");
            category5.setDescription("Victorian-era inspired mechanical and fantasy figures.");
            category5.setRarityLevel("Rare to Epic");
            category5.setPriceRange("$100 - $190");
            categoryRepository.save(category5);

            BlindBoxes blindBoxes = new BlindBoxes();
            blindBoxes.setName("Mystic Creatures Series 1");
            blindBoxes.setCategory(category);
            blindBoxes.setRarity("Rare");
            blindBoxes.setPrice((long)29.9);
            blindBoxes.setDate(LocalDate.of(2024,1,15));
            blindBoxes.setStock(150);
            blindBoxRepository.save(blindBoxes);

            BlindBoxes blindBoxes2 = new BlindBoxes();
            blindBoxes2.setName("Cyberpunk Warriors");
            blindBoxes2.setCategory(category2);
            blindBoxes2.setRarity("Ultra Rare");
            blindBoxes2.setPrice((long)49.9);
            blindBoxes2.setDate(LocalDate.of(2023,11,20));
            blindBoxes2.setStock(75);
            blindBoxRepository.save(blindBoxes2);

            BlindBoxes blindBoxes3 = new BlindBoxes();
            blindBoxes3.setName("Fantasy Legends");
            blindBoxes3.setCategory(category);
            blindBoxes3.setRarity("Common");
            blindBoxes3.setPrice((long)19.9);
            blindBoxes3.setDate(LocalDate.of(2024,2,10));
            blindBoxes3.setStock(200);
            blindBoxRepository.save(blindBoxes3);

            BlindBoxes blindBoxes4 = new BlindBoxes();
            blindBoxes4.setName("Space Explorers");
            blindBoxes4.setCategory(category3);
            blindBoxes4.setRarity("Epic");
            blindBoxes4.setPrice((long)59.9);
            blindBoxes4.setDate(LocalDate.of(2023,12,5));
            blindBoxes4.setStock(50);
            blindBoxRepository.save(blindBoxes4);

            BlindBoxes blindBoxes5 = new BlindBoxes();
            blindBoxes5.setName("Neon Anime Stars");
            blindBoxes5.setCategory(category4);
            blindBoxes5.setRarity("Legendary");
            blindBoxes5.setPrice((long)99.9);
            blindBoxes5.setDate(LocalDate.of(2024,3,1));
            blindBoxes5.setStock(25);
            blindBoxRepository.save(blindBoxes5);

            BlindBoxes blindBoxes6 = new BlindBoxes();
            blindBoxes6.setName("Retro Arcade Heroes");
            blindBoxes6.setCategory(category2);
            blindBoxes6.setRarity("Common");
            blindBoxes6.setPrice((long)24.9);
            blindBoxes6.setDate(LocalDate.of(2023,1,30));
            blindBoxes6.setStock(180);
            blindBoxRepository.save(blindBoxes6);

            BlindBoxes blindBoxes7 = new BlindBoxes();
            blindBoxes7.setName("Mythical Beasts Collection");
            blindBoxes7.setCategory(category);
            blindBoxes7.setRarity("Ultra Rare");
            blindBoxes7.setPrice((long)54.9);
            blindBoxes7.setDate(LocalDate.of(2023,10,10));
            blindBoxes7.setStock(60);
            blindBoxRepository.save(blindBoxes7);

            BlindBoxes blindBoxes8 = new BlindBoxes();
            blindBoxes8.setName("Superhero Legends");
            blindBoxes8.setCategory(category3);
            blindBoxes8.setRarity("Rare");
            blindBoxes8.setPrice((long)39.9);
            blindBoxes8.setDate(LocalDate.of(2024,2,20));
            blindBoxes8.setStock(120);
            blindBoxRepository.save(blindBoxes8);

            BlindBoxes blindBoxes9 = new BlindBoxes();
            blindBoxes9.setName("Steampunk Adventurers");
            blindBoxes9.setCategory(category2);
            blindBoxes9.setRarity("Epic");
            blindBoxes9.setPrice((long)69.9);
            blindBoxes9.setDate(LocalDate.of(2023,12,15));
            blindBoxes9.setStock(40);
            blindBoxRepository.save(blindBoxes9);

            BlindBoxes blindBoxes10 = new BlindBoxes();
            blindBoxes10.setName("Kawaii Anime Pets");
            blindBoxes10.setCategory(category4);
            blindBoxes10.setRarity("Common");
            blindBoxes10.setPrice((long)14.9);
            blindBoxes10.setDate(LocalDate.of(2024,3,5));
            blindBoxes10.setStock(250);
            blindBoxRepository.save(blindBoxes10);
        };
    }
}
