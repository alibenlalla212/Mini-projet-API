package ma.ofppt.motogo.repository

import ma.ofppt.motogo.entity.Client
import org.springframework.data.jpa.repository.JpaRepository

interface ClientRepository : JpaRepository<Client, Long>
