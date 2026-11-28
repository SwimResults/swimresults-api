package de.swimresults.api

import de.swimresults.api.meeting.infrastructure.Serializer
import de.swimresults.api.meeting.models.Event
import de.swimresults.api.start.infrastructure.Serializer as StartSerializer
import de.swimresults.api.start.models.LiveMessageMode
import de.swimresults.api.start.models.LiveStatus
import de.swimresults.api.start.models.LiveStatusType
import java.time.OffsetDateTime
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DecodingTest {
    // Real payload shape from GET /meeting/v1/event/meet/IESC19, plus a Go zero time.
    private val json = """
        [{"_id":"65090ef59c01934b665a9bd3","number":1,"distance":100,"meeting":"IESC19","gender":"FEMALE",
          "style":{"_id":"64f0926ebdaab70007122eb5","name":"BUTTERFLY","aliases":["Schmetterling","FLY"]},
          "final":{},"part":{"number":1},"ordering":1,
          "added_at":"2023-09-19T03:01:09.904Z","updated_at":"0001-01-01T00:00:00Z"}]
    """.trimIndent()

    @Test
    fun decodesEventsWithGoTimestamps() {
        val events: Array<Event> = Serializer.gson.fromJson(json, Array<Event>::class.java)
        assertEquals(1, events.size)
        assertEquals(1, events[0].number)
        assertEquals("BUTTERFLY", events[0].style.name)
        assertEquals(OffsetDateTime.parse("2023-09-19T03:01:09.904Z"), events[0].addedAt)
        assertEquals(1, events[0].updatedAt.year)
    }

    @Test
    fun decodesLiveStatus() {
        val json = """
            {"meeting":"IESC26","meeting_state":"RUNNING","server_time":"2026-11-28T11:05:00.123Z",
             "time_zone":"Europe/Berlin","type":"BREAK","starts_at":"2026-11-28T13:00:00Z",
             "message":{"text":"Siegerehrung","mode":"INFO","updated_at":"2026-11-28T11:00:00Z"},
             "current":null,"next":null,"event":null,"heat_count":4,"warnings":null,"last_data_at":null,
             "data_delayed":false}
        """.trimIndent()
        val status = StartSerializer.gson.fromJson(json, LiveStatus::class.java)
        assertEquals(LiveStatusType.BREAK, status.type)
        assertEquals(OffsetDateTime.parse("2026-11-28T13:00:00Z"), status.startsAt)
        assertEquals(LiveMessageMode.INFO, status.message?.mode)
        assertNull(status.current)
        assertNull(status.lastDataAt)
    }
}
