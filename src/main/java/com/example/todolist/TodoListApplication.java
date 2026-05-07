package com.example.todolist;

import com.example.todolist.entity.Note;
import com.example.todolist.service.NoteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TodoListApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodoListApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(NoteService service) {
        return args -> {
            service.add(new Note(null, "First", "some text 1"));
            service.add(new Note(null, "Second", "some text 2"));
        };
    }

}
