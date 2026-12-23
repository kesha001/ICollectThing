package org.icollectthing;

import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.Role;
import org.icollectthing.model.entity.User;
import org.icollectthing.repository.CollectionRepository;
import org.icollectthing.repository.ItemRepository;
import org.icollectthing.repository.RoleRepository;
import org.icollectthing.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication()
public class ServerApplication {
    private static final Logger log = LoggerFactory.getLogger(ServerApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }

//
//    @Autowired
//    UserRepository userRepository;
//
//    @Autowired
//    ItemRepository itemRepository;
//
//    @Autowired
//    CollectionRepository collectionRepository;
//
//    @Autowired
//    RoleRepository roleRepository;
//
//    @Autowired
//    PasswordEncoder passwordEncoder;
//
//    @Bean
//    public CommandLineRunner commandLineRunner() {
//        return args -> {
//
//            String testPass = passwordEncoder.encode("password");
//
//            User me = new User("Dalo", "Dalo@yahoo.com", testPass);
//            AggregateReference<User, Long> meRef = AggregateReference.to(userRepository.save(me).getId());
//
//            User me2 = new User("Miko", "Miko@gmail.com", testPass);
//            AggregateReference<User, Long> meRef2 = AggregateReference.to(userRepository.save(me2).getId());
//
//            Collection myCol = new Collection("My funny collection", "so funny!", meRef);
//            AggregateReference<Collection, Long> myColRef = AggregateReference.to(collectionRepository.save(myCol).getOwner().getId());
//
//            Collection myCol2 = new Collection("My funny SECOND collection", "so funny!", meRef2);
//            AggregateReference<Collection, Long> myColRef2 = AggregateReference.to(collectionRepository.save(myCol2).getOwner().getId());
//
//
//            Item item = new Item("Super duper ", null, meRef, myColRef);
//            Item item2 = new Item("Super 2 ", null, meRef, myColRef);
//
//            Item item3 = new Item("SUPER ITEM WITH MEREF2 MYCOLREF2 ", null, meRef2, myColRef2);
//            Item item4 = new Item("Super 2 MEREF MYCOLREF2 ", null, meRef, myColRef2);
//
//            itemRepository.save(item);
//            itemRepository.save(item2);
//            itemRepository.save(item3);
//            itemRepository.save(item4);
//
//            roleRepository.save(new Role("USER"));
//            roleRepository.save(new Role("ADMIN"));
//
//            Role r = roleRepository.findById(1L).orElse(null);
//            Role r2 = roleRepository.findById(2L).orElse(null);
//
//            userRepository.insertUserRole(me.getId(), r.getId());
//            // MAY BE HANDLE IT SIMILAR IN USER SERVICE
//            try {
//                userRepository.insertUserRole(me.getId(), r.getId());
//            } catch(Exception e){
//                ;
//            }
//            userRepository.insertUserRole(me.getId(), r2.getId());
//            userRepository.insertUserRole(me2.getId(), r.getId());
//
//            List<Long> roleIds = userRepository.findUsersRoleIdsByUserId(me.getId());
//
//            log.debug(roleIds.toString());
//
//            List<Role> roles = (List<Role>) roleRepository.findAllById(roleIds);
//
//            log.debug(roles.toString());
//
//
//
//
//        };
//    }
}
