package com.luisperez.infraestructure.adapters.output.persistence

import com.luisperez.domain.models.Artist
import com.luisperez.domain.ports.output.ArtistRepository
import com.luisperez.infraestructure.database.DatabaseFactory.dbQuery
import com.luisperez.infraestructure.database.tables.ArtistTable
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.update
import java.util.UUID

class PGArtistRepository: ArtistRepository {
    override suspend fun findAll(): List<Artist> = dbQuery {
        ArtistTable.selectAll().map { toArtist(it) }
    }

    override suspend fun findById(id: UUID): Artist? = dbQuery {
        ArtistTable.selectAll().where { ArtistTable.id eq id }
            .mapNotNull { toArtist(it) }
            .singleOrNull()
    }

    override suspend fun save(artist: Artist): Artist = dbQuery {
        val insertStatement = ArtistTable.insert {
            it[name] = artist.name
            it[genre] = artist.genre.toString()
        }
        artist.copy(
            id = insertStatement[ArtistTable.id],
            createdAt = insertStatement[ArtistTable.createdAt],
            updatedAt = insertStatement[ArtistTable.updatedAt]
        )
    }

    override suspend fun update(id: UUID, artist: Artist): Artist? = dbQuery {
        val updated = ArtistTable.update({ ArtistTable.id eq id }) {
            it[name] = artist.name
            it[genre] = artist.genre.toString()
        }
        if (updated > 0) findById(id) else null
    }

    override suspend fun delete(id: UUID): Boolean = dbQuery {
        ArtistTable.deleteWhere { ArtistTable.id eq id } > 0
    }

    private fun toArtist(row: ResultRow): Artist =
        Artist(
            id = row[ArtistTable.id],
            name = row[ArtistTable.name],
            genre = row[ArtistTable.genre],
            createdAt = row[ArtistTable.createdAt],
            updatedAt = row[ArtistTable.updatedAt]
        )

}