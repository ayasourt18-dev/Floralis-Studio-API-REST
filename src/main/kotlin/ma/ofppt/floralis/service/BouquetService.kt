package ma.ofppt.floralis.service

import ma.ofppt.floralis.entity.Bouquet
import ma.ofppt.floralis.repository.BouquetRepository
import ma.ofppt.floralis.repository.OccasionRepository
import org.springframework.stereotype.Service
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException

@Service
class BouquetService(
    val repository: BouquetRepository,
    val occasionRepository: OccasionRepository
) {
    fun getAll() = repository.findAll()

    fun getById(id: Long): Bouquet =
        repository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND)
        }

    fun create(bouquet: Bouquet): Bouquet {
        val occasionId = bouquet.occasion?.id
            ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST)

        bouquet.occasion = occasionRepository.findById(occasionId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.BAD_REQUEST)
            }

        bouquet.id = 0
        return repository.save(bouquet)
    }

    fun update(id: Long, bouquet: Bouquet): Bouquet {
        val ancien = getById(id)

        ancien.titre = bouquet.titre
        ancien.fleursPrincipales = bouquet.fleursPrincipales
        ancien.couleursDisponibles = bouquet.couleursDisponibles
        ancien.taille = bouquet.taille
        ancien.prix = bouquet.prix

        val occasionId = bouquet.occasion?.id
            ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST)

        ancien.occasion = occasionRepository.findById(occasionId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.BAD_REQUEST)
            }

        return repository.save(ancien)
    }

    fun delete(id: Long) {
        repository.delete(getById(id))
    }
}