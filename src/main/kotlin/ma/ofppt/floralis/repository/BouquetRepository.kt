package ma.ofppt.floralis.repository

import ma.ofppt.floralis.entity.Bouquet
import org.springframework.data.jpa.repository.JpaRepository

interface BouquetRepository : JpaRepository<Bouquet, Long>