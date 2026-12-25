package ma.ofppt.motogo.controller

import ma.ofppt.motogo.entity.Client
import ma.ofppt.motogo.service.ClientService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/clients")
class ClientController(
    private val clientService: ClientService
) {

    @GetMapping
    fun getAllClients(): ResponseEntity<List<Client>> =
        ResponseEntity.ok(clientService.getAllClients())


    @GetMapping("/{id}")
    fun getClientById(@PathVariable id: Long): ResponseEntity<Client> {
        val client = clientService.getClientById(id)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(client)
    }


    @PostMapping
    fun createClient(@RequestBody client: Client): ResponseEntity<Client> {
        val nouveauClient = clientService.createClient(client)
        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauClient)
    }


    @PutMapping("/{id}")
    fun updateClient(@PathVariable id: Long, @RequestBody clientDetails: Client): ResponseEntity<Client> {
        val clientModifie = clientService.updateClient(id, clientDetails)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(clientModifie)
    }


    @DeleteMapping("/{id}")
    fun deleteClient(@PathVariable id: Long): ResponseEntity<Void> {
        return if (clientService.deleteClient(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
