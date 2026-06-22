package com.pluralsight.sneakerdrop.data;

import com.pluralsight.sneakerdrop.models.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepository extends JpaRepository<Brand, Long> {
}
