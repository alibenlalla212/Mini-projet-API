package ma.ofppt.motogo.repository

import ma.ofppt.motogo.entity.Categorie
import org.springframework.data.jpa.repository.JpaRepository

interface CategorieRepository : JpaRepository<Categorie, Long>
