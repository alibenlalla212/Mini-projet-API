package ma.ofppt.motogo.service

import ma.ofppt.motogo.entity.Reservation
import ma.ofppt.motogo.entity.StatutReservation
import ma.ofppt.motogo.repository.ClientRepository
import ma.ofppt.motogo.repository.MotoRepository
import ma.ofppt.motogo.repository.ReservationRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.time.temporal.ChronoUnit

@Service
class ReservationService(
    private val reservationRepository: ReservationRepository,
    private val motoRepository: MotoRepository,
    private val clientRepository: ClientRepository
) {

    fun getAllReservations(): List<Reservation> = reservationRepository.findAll()

    fun getReservationById(id: Long): Reservation? =
        reservationRepository.findById(id).orElse(null)

    private fun preparerReservation(
        reservation: Reservation,
        reservationId: Long? = null
    ): Reservation {
        if (!reservation.dateFin.isAfter(reservation.dateDebut)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "La date de fin doit etre apres la date de debut")
        }

        val motoId = reservation.moto?.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Moto obligatoire")

        val moto = motoRepository.findById(motoId).orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "Moto introuvable")
            }

        if (reservation.statut != StatutReservation.ANNULEE && !moto.disponible){
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "Cette moto n est pas disponible"
            )
        }

        val clientId = reservation.client?.id
            ?: throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Client obligatoire"
            )

        val client = clientRepository.findById(clientId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable")
            }

        if (reservation.statut != StatutReservation.ANNULEE) {
            val existe = reservationRepository.existsReservationForDates(
                motoId,
                reservation.dateDebut,
                reservation.dateFin,
                StatutReservation.ANNULEE,
                reservationId
            )

            if (existe) {
                throw ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "cette moto est deja reservee pendant cette periode"
                )
            }
        }

        val nombreJours = ChronoUnit.DAYS.between(
            reservation.dateDebut,
            reservation.dateFin
        )

        reservation.moto = moto
        reservation.client = client
        reservation.prixTotal = moto.prixParJour * nombreJours

        return reservation
    }

    @Transactional
    fun createReservation(reservation: Reservation): Reservation {
        val nouvelleReservation = preparerReservation(reservation)
        return reservationRepository.save(nouvelleReservation)
    }

    @Transactional
    fun updateReservation(id: Long, reservationDetails: Reservation): Reservation? {
        val reservation = getReservationById(id) ?: return null

        reservation.dateDebut = reservationDetails.dateDebut
        reservation.dateFin = reservationDetails.dateFin
        reservation.options = reservationDetails.options
        reservation.statut = reservationDetails.statut
        reservation.moto = reservationDetails.moto
        reservation.client = reservationDetails.client

        val reservationModifiee = preparerReservation(reservation, id)
        return reservationRepository.save(reservationModifiee)
    }

    fun deleteReservation(id: Long): Boolean {
        if (!reservationRepository.existsById(id))

            return false

        reservationRepository.deleteById(id)

        return true
    }
}
