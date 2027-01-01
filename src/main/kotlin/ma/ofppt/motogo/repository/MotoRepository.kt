package ma.ofppt.motogo.repository

import ma.ofppt.motogo.entity.Moto
import org.springframework.data.jpa.repository.JpaRepository

interface MotoRepository : JpaRepository<Moto, Long> {

    fun existsByCategorieId(categorieId: Long): Boolean

    fun existsByImmatriculation(immatriculation: String): Boolean

    fun existsByImmatriculationAndIdNot(immatriculation: String, id: Long): Boolean
}
