package ma.ofppt.floralis.repository

import ma.ofppt.floralis.entity.Occasion
import org.springframework.data.jpa.repository.JpaRepository

interface OccasionRepository : JpaRepository<Occasion, Long>