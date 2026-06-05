package org.example.spring.config;


import org.example.spring.model.Book;
import org.example.spring.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class BookConfig {

    @Bean
    CommandLineRunner commandLineRunner(BookRepository bookRepository) {
        return args -> {
            var books = List.of(
                    new Book(null, "Кобзар", "Тарас Шевченко", 1840,
                            "Основа", "Поезія", 320,
                            "Збірка поезій великого українського поета",
                            5000, true),

                    new Book(null, "Тіні забутих предків", "Михайло Коцюбинський", 1911,
                            "Основа", "Повість", 180,
                            "Повість про життя гуцулів та їх традиції",
                            3000, true),

                    new Book(null, "Місто", "Валер'ян Підмогильний", 2024,
                            "Видавництво Старого Лева", "Роман", 400,
                            "Роман про молодого хлопця який приїхав до міста",
                            7000, false),

                    new Book(null, "Захар Беркут", "Іван Франко", 2024,
                            "Основа", "Роман", 260,
                            "Історична повість про боротьбу з монголами",
                            4000, true)
            );
            bookRepository.saveAll(books);
        };
    }
}
