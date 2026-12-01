package de.swimresults.api.meeting.apis

import de.swimresults.api.meeting.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.google.gson.annotations.SerializedName

import de.swimresults.api.meeting.models.AuthError
import de.swimresults.api.meeting.models.Error
import de.swimresults.api.meeting.models.MeetingSettings
import de.swimresults.api.meeting.models.MeetingSettingsConflict
import de.swimresults.api.meeting.models.MeetingSettingsInfo
import de.swimresults.api.meeting.models.MeetingSettingsWrite

interface MeetingSettingsApi {
    /**
     * DELETE meeting/meet/{meet_id}/settings/{kind}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. Deletes the settings document regardless of its version.
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request (invalid `kind`)
     *  - 404: Not Found (no settings of this kind for the meeting)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param kind Settings kind, e.g. &#x60;lineup-rules&#x60; or &#x60;display&#x60; (Manager app).
     * @return [Unit]
     */
    @DELETE("meeting/meet/{meet_id}/settings/{kind}")
    suspend fun deleteMeetingSettings(@Path("meet_id") meetId: kotlin.String, @Path("kind") kind: kotlin.String): Response<Unit>

    /**
     * GET meeting/meet/{meet_id}/settings/{kind}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. One settings document with its &#x60;data&#x60;.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `kind`)
     *  - 404: Not Found (no settings of this kind for the meeting)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param kind Settings kind, e.g. &#x60;lineup-rules&#x60; or &#x60;display&#x60; (Manager app).
     * @return [MeetingSettings]
     */
    @GET("meeting/meet/{meet_id}/settings/{kind}")
    suspend fun getMeetingSettings(@Path("meet_id") meetId: kotlin.String, @Path("kind") kind: kotlin.String): Response<MeetingSettings>

    /**
     * GET meeting/meet/{meet_id}/settings
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. The meeting&#39;s settings documents without &#x60;data&#x60;, sorted by &#x60;kind&#x60;; empty if there are none. Cheap enough for polling: fetch a kind with &#x60;GET .../settings/{kind}&#x60; only when its &#x60;version&#x60; changed.
     * Responses:
     *  - 200: OK
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @return [kotlin.collections.List<MeetingSettingsInfo>]
     */
    @GET("meeting/meet/{meet_id}/settings")
    suspend fun listMeetingSettings(@Path("meet_id") meetId: kotlin.String): Response<kotlin.collections.List<MeetingSettingsInfo>>

    /**
     * PUT meeting/meet/{meet_id}/settings/{kind}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. Stores &#x60;data&#x60; if &#x60;version&#x60; is the stored version (&#x60;0&#x60;: no document exists yet) and returns the document with &#x60;version + 1&#x60;, &#x60;updated_at&#x60; and &#x60;updated_by&#x60; (token &#x60;sub&#x60;, or &#x60;service&#x60; for service-key calls). Otherwise nothing is written and the answer is 409 with the stored document, so the client can let the user decide. To overwrite after a conflict, send the same data again with &#x60;current.version&#x60;.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `kind`, body, `version` missing or negative, `data` not a JSON object)
     *  - 404: Not Found (`version` > 0 but no document exists, e.g. it was deleted)
     *  - 409: Conflict (`version` is not the stored version; `current` is the stored document)
     *  - 413: Payload Too Large (`data` larger than 8 MB as compact JSON)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param kind Settings kind, e.g. &#x60;lineup-rules&#x60; or &#x60;display&#x60; (Manager app).
     * @param meetingSettingsWrite 
     * @return [MeetingSettings]
     */
    @PUT("meeting/meet/{meet_id}/settings/{kind}")
    suspend fun putMeetingSettings(@Path("meet_id") meetId: kotlin.String, @Path("kind") kind: kotlin.String, @Body meetingSettingsWrite: MeetingSettingsWrite): Response<MeetingSettings>

}
