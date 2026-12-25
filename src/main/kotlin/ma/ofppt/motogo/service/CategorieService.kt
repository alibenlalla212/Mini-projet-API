package ma.ofppt.motogo.service

import ma.ofppt.motogo.entity.Categorie
import ma.ofppt.motogo.repository.CategorieRepository
import org.springframework.stereotype.Service

@Service
class CategorieService(private val categorieRepository: CategorieRepository){
    fun getAllCategories(): List<Categorie> = categorieRepository.findAll()

    fun getCategorieById(id: Long): Categorie? = categorieRepository.findById(id).orElse(null)

    fun createCategorie(categorie: Categorie): Categorie = categorieRepository.save(categorie)

    fun updateCategorie(id: Long, categorieDetails: Categorie): Categorie?{

        val categorie = getCategorieById(id) ?: return null

        categorie.nom = categorieDetails.nom

        categorie.description = categorieDetails.description

        return categorieRepository.save(categorie)
    }

    fun deleteCategorie(id: Long): Boolean{
        if (!categorieRepository.existsById(id)){

            return false
        }

        categorieRepository.deleteById(id)

        return true
    }
}
