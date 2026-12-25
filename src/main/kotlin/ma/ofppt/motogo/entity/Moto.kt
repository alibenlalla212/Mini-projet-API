package ma.ofppt.motogo.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "motos")
class Moto(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var marque: String = "",

    var modele: String = "",

    @Column(nullable = false, unique = true)
    var immatriculation: String = "",

    var cylindree: Int = 0,

    var prixParJour: Double = 0.0,

    var disponible: Boolean = true,

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    var categorie: Categorie? = null){
    @OneToMany(mappedBy = "moto")
    @JsonIgnore
    var reservations: MutableList<Reservation> = mutableListOf()
}
