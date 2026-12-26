package de.swimresults.api.start.apis

import de.swimresults.api.start.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.google.gson.annotations.SerializedName

import de.swimresults.api.start.models.Error
import de.swimresults.api.start.models.EventStartResultRequestDto
import de.swimresults.api.start.models.GetHeatsByMeetingAndEvent400Response
import de.swimresults.api.start.models.HeatLineupRequest
import de.swimresults.api.start.models.ImportStartRequestDto
import de.swimresults.api.start.models.LivestreamDto
import de.swimresults.api.start.models.LivestreamHeatStateDto
import de.swimresults.api.start.models.MoveResultRequest
import de.swimresults.api.start.models.ResultCorrectionResponse
import de.swimresults.api.start.models.SetResultRequest
import de.swimresults.api.start.models.Start
import de.swimresults.api.start.models.StartsByYearAndGenderStatsDto

interface StartApi {
    /**
     * POST start
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key).
     * Responses:
     *  - 200: OK
     *  - 500: Internal Server Error
     *
     * @param start 
     * @return [Start]
     */
    @POST("start")
    suspend fun addStart(@Body start: Start): Response<Start>

    /**
     * DELETE start/meet/{meet_id}/event/{event_id}
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key).
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @param eventId 
     * @return [Unit]
     */
    @DELETE("start/meet/{meet_id}/event/{event_id}")
    suspend fun deleteStartsByMeetingAndEvent(@Path("meet_id") meetId: kotlin.String, @Path("event_id") eventId: kotlin.Int): Response<Unit>

    /**
     * GET start/meet/{meet_id}/current
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start/meet/{meet_id}/current")
    suspend fun getCurrentStarts(@Path("meet_id") meetId: kotlin.String): Response<kotlin.collections.List<Start>>

    /**
     * GET start/meet/{meet_id}/livestream
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @return [LivestreamDto]
     */
    @GET("start/meet/{meet_id}/livestream")
    suspend fun getLivestreamData(@Path("meet_id") meetId: kotlin.String): Response<LivestreamDto>

    /**
     * GET start/meet/{meet_id}/livestream/state
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @return [LivestreamHeatStateDto]
     */
    @GET("start/meet/{meet_id}/livestream/state")
    suspend fun getLivestreamHeatState(@Path("meet_id") meetId: kotlin.String): Response<LivestreamHeatStateDto>

    /**
     * GET start/{id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param id 
     * @return [Start]
     */
    @GET("start/{id}")
    suspend fun getStart(@Path("id") id: kotlin.String): Response<Start>

    /**
     * GET start/meet/{meet_id}/event/{event_id}/heat/{heat_id}/lane/{lane_number}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @param eventId 
     * @param heatId 
     * @param laneNumber 
     * @return [Start]
     */
    @GET("start/meet/{meet_id}/event/{event_id}/heat/{heat_id}/lane/{lane_number}")
    suspend fun getStartByMeetingAndEventAndHeatAndLane(@Path("meet_id") meetId: kotlin.String, @Path("event_id") eventId: kotlin.Int, @Path("heat_id") heatId: kotlin.Int, @Path("lane_number") laneNumber: kotlin.Int): Response<Start>

    /**
     * GET start/meet/{meet_id}/stats
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @return [kotlin.collections.List<StartsByYearAndGenderStatsDto>]
     */
    @GET("start/meet/{meet_id}/stats")
    suspend fun getStartStatsByMeeting(@Path("meet_id") meetId: kotlin.String): Response<kotlin.collections.List<StartsByYearAndGenderStatsDto>>

    /**
     * GET start
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key).
     * Responses:
     *  - 200: OK
     *  - 500: Internal Server Error
     *
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start")
    suspend fun getStarts(): Response<kotlin.collections.List<Start>>

    /**
     * GET start/amount
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 500: Internal Server Error
     *
     * @return [kotlin.Int]
     */
    @GET("start/amount")
    suspend fun getStartsAmount(): Response<kotlin.Int>

    /**
     * GET start/meet/{meet_id}/amount
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @return [kotlin.Int]
     */
    @GET("start/meet/{meet_id}/amount")
    suspend fun getStartsAmountByMeeting(@Path("meet_id") meetId: kotlin.String): Response<kotlin.Int>

    /**
     * GET start/athlete/{ath_id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param athId 
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start/athlete/{ath_id}")
    suspend fun getStartsByAthlete(@Path("ath_id") athId: kotlin.String): Response<kotlin.collections.List<Start>>

    /**
     * GET start/meet/{meet_id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start/meet/{meet_id}")
    suspend fun getStartsByMeeting(@Path("meet_id") meetId: kotlin.String): Response<kotlin.collections.List<Start>>

    /**
     * GET start/meet/{meet_id}/athlete/{ath_id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @param athId 
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start/meet/{meet_id}/athlete/{ath_id}")
    suspend fun getStartsByMeetingAndAthlete(@Path("meet_id") meetId: kotlin.String, @Path("ath_id") athId: kotlin.String): Response<kotlin.collections.List<Start>>

    /**
     * GET start/meet/{meet_id}/event/{event_id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @param eventId 
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start/meet/{meet_id}/event/{event_id}")
    suspend fun getStartsByMeetingAndEvent(@Path("meet_id") meetId: kotlin.String, @Path("event_id") eventId: kotlin.Int): Response<kotlin.collections.List<Start>>

    /**
     * GET start/meet/{meet_id}/event/{event_id}/heat/{heat_id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @param eventId 
     * @param heatId 
     * @return [kotlin.collections.List<Start>]
     */
    @GET("start/meet/{meet_id}/event/{event_id}/heat/{heat_id}")
    suspend fun getStartsByMeetingAndEventAndHeat(@Path("meet_id") meetId: kotlin.String, @Path("event_id") eventId: kotlin.Int, @Path("heat_id") heatId: kotlin.Int): Response<kotlin.collections.List<Start>>

    /**
     * GET start/meet/{meet_id}/event/{event_id}/results
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @param eventId 
     * @return [kotlin.collections.List<EventStartResultRequestDto>]
     */
    @GET("start/meet/{meet_id}/event/{event_id}/results")
    suspend fun getStartsByMeetingAndEventAsResult(@Path("meet_id") meetId: kotlin.String, @Path("event_id") eventId: kotlin.Int): Response<kotlin.collections.List<EventStartResultRequestDto>>

    /**
     * POST start/import
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key).
     * Responses:
     *  - 200: OK
     *  - 201: Created
     *  - 400: Bad Request
     *  - 500: Internal Server Error
     *
     * @param importStartRequestDto 
     * @return [Start]
     */
    @POST("start/import")
    suspend fun importStart(@Body importStartRequestDto: ImportStartRequestDto): Response<Start>

    /**
     * POST start/meet/{meet_id}/start/{start_id}/result/move
     * Give the result of a start to another start of the same event
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body.  Moves final time, laps and reaction time; registration times stay. With &#x60;swap&#x60; both results are exchanged. Places are recalculated if the stored places followed the times before (see &#x60;places&#x60;). The points of the corrected starts are removed; disqualifications stay.
     * Responses:
     *  - 200: OK
     *  - 400: Invalid id, the same start twice, or no result to move
     *  - 404: Start not found in this meeting (or event)
     *  - 409: The other start has a result and `swap` is not set, or a start was changed in the meantime; nothing was changed
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param startId 
     * @param moveResultRequest 
     * @return [ResultCorrectionResponse]
     */
    @POST("start/meet/{meet_id}/start/{start_id}/result/move")
    suspend fun moveStartResult(@Path("meet_id") meetId: kotlin.String, @Path("start_id") startId: kotlin.String, @Body moveResultRequest: MoveResultRequest): Response<ResultCorrectionResponse>

    /**
     * DELETE start/{id}
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key).
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param id 
     * @return [Unit]
     */
    @DELETE("start/{id}")
    suspend fun removeStart(@Path("id") id: kotlin.String): Response<Unit>

    /**
     * DELETE start/meet/{meet_id}/start/{start_id}/result
     * Remove the final time of a start
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body.  Laps and reaction time stay. Places are recalculated if the stored places followed the times before (see &#x60;places&#x60;). The points of the corrected starts are removed; disqualifications stay.
     * Responses:
     *  - 200: OK
     *  - 400: Invalid id
     *  - 404: Start not found in this meeting (or event)
     *  - 409: The start was changed in the meantime; nothing was changed
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param startId 
     * @return [ResultCorrectionResponse]
     */
    @DELETE("start/meet/{meet_id}/start/{start_id}/result")
    suspend fun removeStartResult(@Path("meet_id") meetId: kotlin.String, @Path("start_id") startId: kotlin.String): Response<ResultCorrectionResponse>

    /**
     * PUT start/meet/{meet_id}/event/{event_id}/heat/{heat_id}/lineup
     * Set the complete line-up of a heat
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body.  The body is the complete desired line-up of the heat. Existing starts of the heat are matched by &#x60;athlete&#x60;, else by &#x60;athlete_name&#x60; + &#x60;athlete_year&#x60;. Matched starts get the new &#x60;lane&#x60; and &#x60;style&#x60; (empty athlete fields are filled); entries without a match are created; starts of the heat that are not in the line-up are deleted (with their disqualification). Creates the heat if it doesn&#39;t exist. Responds with the heat&#39;s starts.
     * Responses:
     *  - 200: OK, the heat's starts after the change
     *  - 400: Invalid line-up (negative lane, invalid style, entry without athlete and name, lane or athlete used twice)
     *  - 409: A start that would be deleted has results; nothing was changed
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param eventId 
     * @param heatId 
     * @param heatLineupRequest 
     * @return [kotlin.collections.List<Start>]
     */
    @PUT("start/meet/{meet_id}/event/{event_id}/heat/{heat_id}/lineup")
    suspend fun setHeatLineup(@Path("meet_id") meetId: kotlin.String, @Path("event_id") eventId: kotlin.Int, @Path("heat_id") heatId: kotlin.Int, @Body heatLineupRequest: HeatLineupRequest): Response<kotlin.collections.List<Start>>

    /**
     * PUT start/meet/{meet_id}/start/{start_id}/result
     * Correct the final time of a start
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body.  Replaces the final time of the result list, else the one of the live timing, or adds one. A later import or live time replaces the correction. Places are recalculated if the stored places followed the times before (see &#x60;places&#x60;). The points of the corrected starts are removed; disqualifications stay.
     * Responses:
     *  - 200: OK
     *  - 400: Invalid id or time (must be above 0 and below 24 hours)
     *  - 404: Start not found in this meeting (or event)
     *  - 409: The start was changed in the meantime; nothing was changed
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param startId 
     * @param setResultRequest 
     * @return [ResultCorrectionResponse]
     */
    @PUT("start/meet/{meet_id}/start/{start_id}/result")
    suspend fun setStartResult(@Path("meet_id") meetId: kotlin.String, @Path("start_id") startId: kotlin.String, @Body setResultRequest: SetResultRequest): Response<ResultCorrectionResponse>

    /**
     * PUT start
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key).
     * Responses:
     *  - 200: OK
     *  - 404: Not Found
     *  - 500: Internal Server Error
     *
     * @param start 
     * @return [Start]
     */
    @PUT("start")
    suspend fun updateStart(@Body start: Start): Response<Start>

}
