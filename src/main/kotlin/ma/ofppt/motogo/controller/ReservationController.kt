package ma.ofppt.motogo.controller

import ma.ofppt.motogo.entity.Reservation
import ma.ofppt.motogo.service.ReservationService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/reservations")
class ReservationController(private val reservationService: ReservationService) {

    @GetMapping
    fun getAllReservations(): ResponseEntity<List<Reservation>> = ResponseEntity.ok(reservationService.getAllReservations())

    @GetMapping("/{id}")
    fun getReservationById(@PathVariable id: Long): ResponseEntity<Reservation> {
        val reservation = reservationService.getReservationById(id)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(reservation)
    }

    @PostMapping
    fun createReservation(@RequestBody reservation: Reservation): ResponseEntity<Reservation> {
        val nouvelleReservation = reservationService.createReservation(reservation)
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleReservation)
    }

    @PutMapping("/{id}")
    fun updateReservation(@PathVariable id: Long, @RequestBody reservationDetails: Reservation): ResponseEntity<Reservation> {
        val reservationModifiee = reservationService.updateReservation(id, reservationDetails)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(reservationModifiee)
    }

    @DeleteMapping("/{id}")
    fun deleteReservation(@PathVariable id: Long): ResponseEntity<Void> =
        if (reservationService.deleteReservation(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
}
