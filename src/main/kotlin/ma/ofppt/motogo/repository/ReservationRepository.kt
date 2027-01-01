package ma.ofppt.motogo.repository

import ma.ofppt.motogo.entity.Reservation
import ma.ofppt.motogo.entity.StatutReservation
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDate

interface ReservationRepository : JpaRepository<Reservation, Long> {

    fun existsByMotoId(motoId: Long): Boolean

    fun existsByClientId(clientId: Long): Boolean

    @Query("""
        SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END
        FROM Reservation r
        WHERE r.moto.id = :motoId
          AND r.statut <> :statutAnnulee
          AND r.dateDebut < :dateFin
          AND r.dateFin > :dateDebut
          AND (:reservationId IS NULL OR r.id <> :reservationId)
          """)
    fun existsReservationForDates(
        @Param("motoId") motoId: Long,
        @Param("dateDebut") dateDebut: LocalDate,
        @Param("dateFin") dateFin: LocalDate,
        @Param("statutAnnulee") statutAnnulee: StatutReservation,
        @Param("reservationId") reservationId: Long?): Boolean
}
