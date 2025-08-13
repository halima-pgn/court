package com.example.mahkama.courtmanagementsystem.Repository;


import com.example.mahkama.courtmanagementsystem.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

