package org.icollectthing;

import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;
import org.icollectthing.repository.ItemRepository;
import org.icollectthing.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jdbc.core.mapping.AggregateReference;

@SpringBootApplication
public class ServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }


    @Autowired
    UserRepository userRepository;

    @Autowired
    ItemRepository itemRepository;

    @Bean
    public CommandLineRunner commandLineRunner() {
        return args -> {
            User u = new User("Dalo", "Malo@gmial.com");
            AggregateReference<User, Long> me = AggregateReference.to(userRepository.save(u).getId());

            Item item = new Item("Super duper ", null, me);

            itemRepository.save(item);
//            userRepository.save(u);
        };
    }
}
