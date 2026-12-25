package ma.ofppt.motogo.controller

import ma.ofppt.motogo.entity.Moto
import ma.ofppt.motogo.service.MotoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/motos")
class MotoController(
    private val motoService: MotoService
) {

    @GetMapping
    fun getAllMotos(): ResponseEntity<List<Moto>> = ResponseEntity.ok(motoService.getAllMotos())


    @GetMapping("/{id}")
    fun getMotoById(@PathVariable id: Long): ResponseEntity<Moto> {
        val moto = motoService.getMotoById(id)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(moto)
    }


    @PostMapping
    fun createMoto(@RequestBody moto: Moto): ResponseEntity<Moto> {
        val nouvelleMoto = motoService.createMoto(moto)
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleMoto)
    }


    @PutMapping("/{id}")
    fun updateMoto(@PathVariable id: Long, @RequestBody motoDetails: Moto): ResponseEntity<Moto> {
        val motoModifiee = motoService.updateMoto(id, motoDetails)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(motoModifiee)
    }


    @DeleteMapping("/{id}")
    fun deleteMoto(@PathVariable id: Long): ResponseEntity<Void> {
        return if (motoService.deleteMoto(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
