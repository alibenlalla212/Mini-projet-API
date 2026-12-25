package ma.ofppt.motogo.service

import ma.ofppt.motogo.entity.Client
import ma.ofppt.motogo.repository.ClientRepository
import org.springframework.stereotype.Service

@Service
class ClientService(private val clientRepository: ClientRepository){
    fun getAllClients(): List<Client> = clientRepository.findAll()

    fun getClientById(id: Long): Client? = clientRepository.findById(id).orElse(null)

    fun createClient(client: Client): Client = clientRepository.save(client)

    fun updateClient(id: Long, clientDetails: Client): Client?{
        val client = getClientById(id) ?: return null

        client.nom = clientDetails.nom

        client.telephone = clientDetails.telephone

        return clientRepository.save(client)
    }
    fun deleteClient(id: Long): Boolean{

        if (!clientRepository.existsById(id)){

            return false

        }

        clientRepository.deleteById(id)

        return true
    }
}
