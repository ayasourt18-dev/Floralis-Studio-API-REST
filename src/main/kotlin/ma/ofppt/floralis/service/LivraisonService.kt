package ma.ofppt.floralis.service

import ma.ofppt.floralis.entity.Livraison
import ma.ofppt.floralis.repository.LivraisonRepository
import ma.ofppt.floralis.repository.BouquetRepository
import org.springframework.stereotype.Service
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException

@Service
class LivraisonService(
    val repository: LivraisonRepository,
    val bouquetRepository: BouquetRepository
) {

    fun getAll() = repository.findAll()

    fun getById(id: Long): Livraison =
        repository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND)
        }

    fun create(livraison: Livraison): Livraison {
        val bouquetId = livraison.bouquet?.id
            ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST)

        livraison.bouquet = bouquetRepository.findById(bouquetId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.BAD_REQUEST)
            }

        livraison.id = 0
        livraison.statut = "En préparation"

        return repository.save(livraison)
    }

    fun update(id: Long, livraison: Livraison): Livraison {
        val ancienne = getById(id)

        ancienne.nomClient = livraison.nomClient
        ancienne.nomDestinataire = livraison.nomDestinataire
        ancienne.telephone = livraison.telephone
        ancienne.adresse = livraison.adresse
        ancienne.couleurChoisie = livraison.couleurChoisie
        ancienne.personnalisationFleurs = livraison.personnalisationFleurs
        ancienne.emballage = livraison.emballage
        ancienne.messageCarte = livraison.messageCarte
        ancienne.dateLivraison = livraison.dateLivraison
        ancienne.statut = livraison.statut

        val bouquetId = livraison.bouquet?.id
            ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST)

        ancienne.bouquet = bouquetRepository.findById(bouquetId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.BAD_REQUEST)
            }

        return repository.save(ancienne)
    }

    fun delete(id: Long) {
        repository.delete(getById(id))
    }
}