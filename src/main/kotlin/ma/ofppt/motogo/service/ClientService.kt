package ma.ofppt.motogo.service

import ma.ofppt.motogo.entity.Client
import ma.ofppt.motogo.repository.ClientRepository
import ma.ofppt.motogo.repository.ReservationRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ClientService(private val clientRepository: ClientRepository, private val reservationRepository: ReservationRepository){
    fun getAllClients(): List<Client> = clientRepository.findAll()

    fun getClientById(id: Long): Client? = clientRepository.findById(id).orElse(null)

    private fun verifier(client: Client) {
        if (client.nom.isBlank() || client.telephone.isBlank()) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Nom et telephone obligatoires")
        }
    }

    fun createClient(client: Client): Client {
        verifier(client)
        return clientRepository.save(client)
    }

    fun updateClient(id: Long, clientDetails: Client): Client?{
        val client = getClientById(id) ?: return null
        verifier(clientDetails)

        client.nom = clientDetails.nom

        client.telephone = clientDetails.telephone

        return clientRepository.save(client)
    }
    fun deleteClient(id: Long): Boolean{

        if (!clientRepository.existsById(id)){

            return false

        }

        if (reservationRepository.existsByClientId(id)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Client lie a des reservations")
        }
        clientRepository.deleteById(id)

        return true
    }
}
