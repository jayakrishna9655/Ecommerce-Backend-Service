package com.example.Ecommerce.C_Repository;

import com.example.Ecommerce.C_Entite.ContactEntite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<ContactEntite, Long> {
}
