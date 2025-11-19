package ru.romanov.springtest.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.romanov.springtest.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
}