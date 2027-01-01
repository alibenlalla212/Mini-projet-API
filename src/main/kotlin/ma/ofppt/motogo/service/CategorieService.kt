package ma.ofppt.motogo.service

import ma.ofppt.motogo.entity.Categorie
import ma.ofppt.motogo.repository.CategorieRepository
import ma.ofppt.motogo.repository.MotoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class CategorieService(private val categorieRepository: CategorieRepository, private val motoRepository: MotoRepository){
    fun getAllCategories(): List<Categorie> = categorieRepository.findAll()

    fun getCategorieById(id: Long): Categorie? = categorieRepository.findById(id).orElse(null)

    private fun verifier(categorie: Categorie) {
        if (categorie.nom.isBlank()) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Le nom est obligatoire")
        }
    }

    fun createCategorie(categorie: Categorie): Categorie {
        verifier(categorie)
        return categorieRepository.save(categorie)
    }

    fun updateCategorie(id: Long, categorieDetails: Categorie): Categorie?{

        val categorie = getCategorieById(id) ?: return null
        verifier(categorieDetails)

        categorie.nom = categorieDetails.nom

        categorie.description = categorieDetails.description

        return categorieRepository.save(categorie)
    }

    fun deleteCategorie(id: Long): Boolean{
        if (!categorieRepository.existsById(id)){

            return false
        }

        if (motoRepository.existsByCategorieId(id)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Categorie utilisee par des motos")
        }
        categorieRepository.deleteById(id)

        return true
    }
}
