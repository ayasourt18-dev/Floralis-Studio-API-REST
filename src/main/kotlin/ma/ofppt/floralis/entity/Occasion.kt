package ma.ofppt.floralis.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Occasion(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var nom: String = "",
    var description: String = "",

    @OneToMany(mappedBy = "occasion")
    @JsonIgnore
    var bouquets: List<Bouquet> = emptyList()
)