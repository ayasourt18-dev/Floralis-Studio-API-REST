package ma.ofppt.floralis.controller

import ma.ofppt.floralis.entity.Livraison
import ma.ofppt.floralis.service.LivraisonService
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus

@RestController
@RequestMapping("/api/livraisons")
class LivraisonController(val service: LivraisonService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) =
        service.getById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody livraison: Livraison) =
        service.create(livraison)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody livraison: Livraison
    ) = service.update(id, livraison)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) =
        service.delete(id)
}