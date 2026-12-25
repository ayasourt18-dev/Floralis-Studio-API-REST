package ma.ofppt.floralis.controller

import ma.ofppt.floralis.entity.Bouquet
import ma.ofppt.floralis.service.BouquetService
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus

@RestController
@RequestMapping("/api/bouquets")
class BouquetController(val service: BouquetService) {

    @GetMapping
    fun getAll() = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) =
        service.getById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody bouquet: Bouquet) =
        service.create(bouquet)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody bouquet: Bouquet
    ) = service.update(id, bouquet)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) =
        service.delete(id)
}