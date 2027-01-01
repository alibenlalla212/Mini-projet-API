package ma.ofppt.motogo.service

import ma.ofppt.motogo.entity.Categorie
import ma.ofppt.motogo.entity.Moto
import ma.ofppt.motogo.repository.CategorieRepository
import ma.ofppt.motogo.repository.MotoRepository
import ma.ofppt.motogo.repository.ReservationRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class MotoService(private val motoRepository: MotoRepository, private val categorieRepository: CategorieRepository, private val reservationRepository: ReservationRepository) {

    fun getAllMotos(): List<Moto> = motoRepository.findAll()

    fun getMotoById(id: Long): Moto? =
        motoRepository.findById(id).orElse(null)

    private fun verifierMoto(moto: Moto, id: Long? = null) {
        val immatriculation = moto.immatriculation.trim()

        if (immatriculation.isBlank()) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Immatriculation obligatoire"
            )
        }

        if (moto.marque.isBlank() || moto.modele.isBlank()) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La marque et le modele sont obligatoires"
            )
        }

        if (moto.cylindree <= 0 || moto.prixParJour <= 0) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La cylindree et le prix par jour doivent etre positifs"
            )
        }

        val existe = if (id == null) {
            motoRepository.existsByImmatriculation(immatriculation)
        } else {
            motoRepository.existsByImmatriculationAndIdNot(immatriculation, id)
        }

        if (existe) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Cette immatriculation existe deja")
        }
    }

    private fun chargerCategorie(moto: Moto): Categorie {
        val categorieId = moto.categorie?.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Categorie obligatoire")

        return categorieRepository.findById(categorieId).orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "Categorie introuvable")
            }
    }

    @Transactional
    fun createMoto(moto: Moto): Moto {
        verifierMoto(moto)
        moto.immatriculation = moto.immatriculation.trim()
        moto.categorie = chargerCategorie(moto)
        return motoRepository.save(moto)
    }

    @Transactional
    fun updateMoto(id: Long, motoDetails: Moto): Moto? {
        val moto = getMotoById(id) ?: return null

        verifierMoto(motoDetails, id)

        moto.marque = motoDetails.marque.trim()
        moto.modele = motoDetails.modele.trim()
        moto.immatriculation = motoDetails.immatriculation.trim()
        moto.cylindree = motoDetails.cylindree
        moto.prixParJour = motoDetails.prixParJour
        moto.disponible = motoDetails.disponible
        moto.categorie = chargerCategorie(motoDetails)

        return motoRepository.save(moto)
    }

    fun deleteMoto(id: Long): Boolean {
        if (!motoRepository.existsById(id))
            return false
        if (reservationRepository.existsByMotoId(id)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Moto liee a des reservations")
        }
        motoRepository.deleteById(id)
        return true
    }
}
