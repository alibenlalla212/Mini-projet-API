package ma.ofppt.motogo.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "clients")
class Client(@Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    var id: Long? = null,

    var nom: String = "",

    var telephone: String = ""

) {
    @OneToMany(mappedBy = "client")
    @JsonIgnore
    var reservations: MutableList<Reservation> = mutableListOf()
}
