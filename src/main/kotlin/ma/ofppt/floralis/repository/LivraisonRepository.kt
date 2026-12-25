package ma.ofppt.floralis.repository

import ma.ofppt.floralis.entity.Livraison
import org.springframework.data.jpa.repository.JpaRepository

interface LivraisonRepository : JpaRepository<Livraison, Long>