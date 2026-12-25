package ma.ofppt.floralis.service

import ma.ofppt.floralis.entity.Occasion
import ma.ofppt.floralis.repository.OccasionRepository
import org.springframework.stereotype.Service
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException

@Service
class OccasionService(val repository: OccasionRepository) {

    fun getAll() = repository.findAll()

    fun getById(id: Long): Occasion =
        repository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND)
        }

    fun create(occasion: Occasion): Occasion {
        occasion.id = 0
        return repository.save(occasion)
    }

    fun update(id: Long, occasion: Occasion): Occasion {
        val ancienne = getById(id)
        ancienne.nom = occasion.nom
        ancienne.description = occasion.description
        return repository.save(ancienne)
    }

    fun delete(id: Long) {
        repository.delete(getById(id))
    }
}