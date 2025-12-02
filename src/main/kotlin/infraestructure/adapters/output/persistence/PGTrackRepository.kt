package com.luisperez.infraestructure.adapters.output.persistence

import com.luisperez.domain.models.Track
import com.luisperez.domain.ports.output.TrackRepository
import com.luisperez.infraestructure.database.DatabaseFactory.dbQuery
import com.luisperez.infraestructure.database.tables.TrackTable
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.update
import java.util.UUID

class PGTrackRepository: TrackRepository {
    override suspend fun findAll(): List<Track> = dbQuery {
        TrackTable.selectAll().map { toTrack(it) }
    }

    override suspend fun findById(id: UUID): Track? = dbQuery {
        TrackTable.selectAll().where { TrackTable.id eq id }
            .mapNotNull { toTrack(it) }
            .singleOrNull()
    }

    override suspend fun save(track: Track): Track = dbQuery {
        val insertStatement = TrackTable.insert {
            it[title] = track.title
            it[duration] = track.duration
            it[albumId] = track.albumId
        }
        track.copy(
            id = insertStatement[TrackTable.id],
            createdAt = insertStatement[TrackTable.createdAt],
            updatedAt = insertStatement[TrackTable.updatedAt]
        )
    }

    override suspend fun update(id: UUID, track: Track): Track? = dbQuery {
        val updated = TrackTable.update({ TrackTable.id eq id }) {
            it[title] = track.title
            it[duration] = track.duration
        }
        if (updated > 0) findById(id) else null
    }

    override suspend fun delete(id: UUID): Boolean = dbQuery {
        TrackTable.deleteWhere { TrackTable.id eq id } > 0
    }

    private fun toTrack(row: ResultRow): Track =
        Track(
            id = row[TrackTable.id],
            title = row[TrackTable.title],
            duration = row[TrackTable.duration],
            albumId = row[TrackTable.albumId],
            createdAt = row[TrackTable.createdAt],
            updatedAt = row[TrackTable.updatedAt]
        )
}