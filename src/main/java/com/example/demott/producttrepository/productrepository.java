package com.example.demott.producttrepository;

import com.example.demott.protuctmodel.productmodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productrepository extends JpaRepository<productmodel,Long> {
}
