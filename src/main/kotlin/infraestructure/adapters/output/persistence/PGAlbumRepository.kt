package com.luisperez.infraestructure.adapters.output.persistence

import com.luisperez.domain.models.Album
import com.luisperez.domain.ports.output.AlbumRepository
import com.luisperez.infraestructure.database.DatabaseFactory.dbQuery
import com.luisperez.infraestructure.database.tables.AlbumTable
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.update
import java.util.UUID

class PGAlbumRepository: AlbumRepository {
    override suspend fun findAll(): List<Album> = dbQuery {
        AlbumTable.selectAll().map { toAlbum(it) }
    }

    override suspend fun findById(id: UUID): Album? = dbQuery {
        AlbumTable.selectAll().where { AlbumTable.id eq id }
            .mapNotNull { toAlbum(it) }
            .singleOrNull()
    }

    override suspend fun save(album: Album): Album = dbQuery {
        val insertStatement = AlbumTable.insert {
            it[title] = album.title
            it[releaseYear] = album.releaseYear
            it[artistId] = album.artistId
        }
        album.copy(
            id = insertStatement[AlbumTable.id],
            createdAt = insertStatement[AlbumTable.createdAt],
            updatedAt = insertStatement[AlbumTable.updatedAt]
        )
    }

    override suspend fun update(id: UUID, album: Album): Album? = dbQuery {
        val updated = AlbumTable.update({ AlbumTable.id eq id }) {
            it[title] = album.title
            it[releaseYear] = album.releaseYear
        }
        if (updated > 0) findById(id) else null
    }

    override suspend fun delete(id: UUID): Boolean = dbQuery {
        AlbumTable.deleteWhere { AlbumTable.id eq id } > 0
    }

    private fun toAlbum(row: ResultRow): Album =
        Album(
            id = row[AlbumTable.id],
            title = row[AlbumTable.title],
            releaseYear = row[AlbumTable.releaseYear],
            artistId = row[AlbumTable.artistId],
            createdAt = row[AlbumTable.createdAt],
            updatedAt = row[AlbumTable.updatedAt]
        )
}