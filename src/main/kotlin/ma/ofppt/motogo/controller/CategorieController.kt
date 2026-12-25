package ma.ofppt.motogo.controller

import ma.ofppt.motogo.entity.Categorie
import ma.ofppt.motogo.service.CategorieService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/categories")

class CategorieController(private val categorieService: CategorieService) {

    @GetMapping
    fun getAllCategories(): ResponseEntity<List<Categorie>> = ResponseEntity.ok(categorieService.getAllCategories())

    @GetMapping("/{id}")
    fun getCategorieById(@PathVariable id: Long): ResponseEntity<Categorie> {

        val categorie = categorieService.getCategorieById(id)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(categorie)
    }


    @PostMapping
    fun createCategorie(@RequestBody categorie: Categorie): ResponseEntity<Categorie> {
        val nouvelleCategorie = categorieService.createCategorie(categorie)
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleCategorie)
    }


    @PutMapping("/{id}")
    fun updateCategorie(@PathVariable id: Long, @RequestBody categorieDetails: Categorie): ResponseEntity<Categorie> {
        val categorieModifiee = categorieService.updateCategorie(id, categorieDetails)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(categorieModifiee)
    }


    @DeleteMapping("/{id}")
    fun deleteCategorie(@PathVariable id: Long): ResponseEntity<Void> {
        return if (categorieService.deleteCategorie(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
