package ma.ofppt.floralis.controller

import ma.ofppt.floralis.entity.Occasion
import ma.ofppt.floralis.service.OccasionService
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus

@RestController
@RequestMapping("/api/occasions")
class OccasionController(val service: OccasionService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) =
        service.getById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody occasion: Occasion) =
        service.create(occasion)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody occasion: Occasion
    ) = service.update(id, occasion)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) =
        service.delete(id)
}