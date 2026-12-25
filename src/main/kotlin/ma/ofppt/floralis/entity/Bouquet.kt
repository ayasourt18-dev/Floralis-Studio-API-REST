package ma.ofppt.floralis.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore
@Entity
class Bouquet(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var titre: String = "",
    var fleursPrincipales: String = "",
    var couleursDisponibles: String = "",
    var taille: String = "",
    var prix: Double = 0.0,

    @ManyToOne(optional = false)
    @JoinColumn(name = "occasion_id")
    var occasion: Occasion? = null,

    @OneToMany(mappedBy = "bouquet")
    @JsonIgnore
    var livraisons: List<Livraison> = emptyList()
)