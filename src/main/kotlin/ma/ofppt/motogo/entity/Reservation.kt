package ma.ofppt.motogo.entity

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "reservations")
class Reservation(@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var dateDebut: LocalDate = LocalDate.now(),

    var dateFin: LocalDate = LocalDate.now().plusDays(1),

    var options: String = "",

    var prixTotal: Double = 0.0,

    @Enumerated(EnumType.STRING)
    var statut: StatutReservation = StatutReservation.EN_ATTENTE,

    @ManyToOne
    @JoinColumn(name = "moto_id")
    var moto: Moto? = null,

    @ManyToOne
    @JoinColumn(name = "client_id")
    var client: Client? = null)
