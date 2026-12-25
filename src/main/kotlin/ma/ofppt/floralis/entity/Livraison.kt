package ma.ofppt.floralis.entity

import jakarta.persistence.*

@Entity
class Livraison(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var nomClient: String = "",
    var nomDestinataire: String = "",
    var telephone: String = "",
    var adresse: String = "",
    var couleurChoisie: String = "",
    var personnalisationFleurs: String = "",
    var emballage: String = "",
    var messageCarte: String = "",
    var dateLivraison: String = "",
    var statut: String = "En préparation",

    @ManyToOne(optional = false)
    @JoinColumn(name = "bouquet_id")
    var bouquet: Bouquet? = null
)