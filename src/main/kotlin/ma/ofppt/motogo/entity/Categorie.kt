package ma.ofppt.motogo.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "categories")
class Categorie(@Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    var id: Long? = null,

    var nom: String = "",

    var description: String = ""

) {
    @OneToMany(mappedBy = "categorie")
    @JsonIgnore
    var motos: MutableList<Moto> = mutableListOf()
}
