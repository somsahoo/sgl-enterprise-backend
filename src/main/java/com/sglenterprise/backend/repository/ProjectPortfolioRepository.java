package com.sglenterprise.backend.repository;

import com.sglenterprise.backend.entity.ProjectPortfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectPortfolioRepository extends JpaRepository<ProjectPortfolio, Long> {
}
