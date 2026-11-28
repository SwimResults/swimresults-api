package de.swimresults.api.start.apis

import de.swimresults.api.start.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.google.gson.annotations.SerializedName

import de.swimresults.api.start.models.Error
import de.swimresults.api.start.models.LiveDataRequest
import de.swimresults.api.start.models.LiveMessageRequest
import de.swimresults.api.start.models.LiveStatus

interface LiveApi {
    /**
     * DELETE live/meet/{meet_id}/message
     * Clear the manual live message
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body.
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @return [Unit]
     */
    @DELETE("live/meet/{meet_id}/message")
    suspend fun clearLiveMessage(@Path("meet_id") meetId: kotlin.String): Response<Unit>

    /**
     * GET live/meet/{meet_id}
     * Live status of a meeting
     * Public — no authentication required. One status for the live bar, the live screen and the live notifications of all apps. The server decides the status &#x60;type&#x60; from the heat times; clients translate and format it (times in &#x60;time_zone&#x60;, ages against &#x60;server_time&#x60;).
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @return [LiveStatus]
     */
    @GET("live/meet/{meet_id}")
    suspend fun getLiveStatus(@Path("meet_id") meetId: kotlin.String): Response<LiveStatus>

    /**
     * POST live/meet/{meet_id}/data
     * Record that timing data was received
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body. Called by import-service for every timing request (including pings); sets &#x60;last_data_at&#x60; to the server time.
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param liveDataRequest 
     * @return [Unit]
     */
    @POST("live/meet/{meet_id}/data")
    suspend fun recordLiveData(@Path("meet_id") meetId: kotlin.String, @Body liveDataRequest: LiveDataRequest): Response<Unit>

    /**
     * PUT live/meet/{meet_id}/message
     * Set the manual live message
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the meeting id in the token&#39;s &#x60;events&#x60; claim; or the service key. The meeting id is read from &#x60;meet_id&#x60;/&#x60;meetid&#x60;/&#x60;meeting&#x60; in path, query or JSON body. Replaces the current manual message. Responds with the updated live status.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param liveMessageRequest 
     * @return [LiveStatus]
     */
    @PUT("live/meet/{meet_id}/message")
    suspend fun setLiveMessage(@Path("meet_id") meetId: kotlin.String, @Body liveMessageRequest: LiveMessageRequest): Response<LiveStatus>

}
