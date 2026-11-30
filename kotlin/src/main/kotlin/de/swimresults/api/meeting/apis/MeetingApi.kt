package de.swimresults.api.meeting.apis

import de.swimresults.api.meeting.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.google.gson.annotations.SerializedName

import de.swimresults.api.meeting.models.Error
import de.swimresults.api.meeting.models.Meeting
import de.swimresults.api.meeting.models.MeetingApprovalRequest
import de.swimresults.api.meeting.models.MeetingIterationRequest

interface MeetingApi {
    /**
     * POST meeting
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; and a user token (the service key alone is rejected, the meeting needs a creator). Creates the meeting with &#x60;approval: PENDING&#x60; and &#x60;created_by&#x60; &#x3D; token &#x60;sub&#x60;, creates the Keycloak group &#x60;/manager/events/&lt;meet_id&gt;&#x60; and adds the creator to it. Refresh the token afterwards so its &#x60;events&#x60; claim contains the new meeting. &#x60;meet_id&#x60; must match &#x60;^[A-Z0-9]{3,12}$&#x60; and be unused; &#x60;series._id&#x60; must reference an existing series. Without an &#x60;iteration&#x60; field the meeting gets the series&#39; highest iteration + 1, or none if no meeting of the series is numbered; a given &#x60;iteration&#x60; is kept (&#x60;0&#x60; &#x3D; no iteration, negative &#x3D; 400). &#x60;approval*&#x60;, &#x60;created_by&#x60;, &#x60;_id&#x60;, &#x60;added_at&#x60; and &#x60;updated_at&#x60; in the body are ignored.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `course`, `meet_id`, missing or unknown series, no user token)
     *  - 409: Conflict (`meet_id` already used by a meeting or a Keycloak group)
     *  - 502: Bad Gateway (Keycloak request failed; nothing was created)
     *  - 503: Service Unavailable (Keycloak admin access not configured)
     *  - 500: Internal Server Error
     *
     * @param meeting 
     * @return [Meeting]
     */
    @POST("meeting")
    suspend fun addMeeting(@Body meeting: Meeting): Response<Meeting>

    /**
     * POST meeting/iteration/{id}
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; and a user token. Creates the next iteration of the source meeting&#39;s series, like &#x60;POST /meeting&#x60;: copies the source meeting document only (series, location, organizer, course, subtitles, tags, data, layout), sets &#x60;state&#x60; to &#x60;ANNOUNCED&#x60; and clears &#x60;warnings&#x60; and &#x60;data.push_notification_channel&#x60;. &#x60;iteration&#x60; as in the body, see &#x60;MeetingIterationRequest&#x60;. No events, age groups, files or incidents are copied. The source must be visible to the caller (approved, or managed by the caller).
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid body or `meet_id`, source has no series, no user token)
     *  - 404: Not Found (source meeting)
     *  - 409: Conflict (`meet_id` already used by a meeting or a Keycloak group)
     *  - 502: Bad Gateway (Keycloak request failed; nothing was created)
     *  - 503: Service Unavailable (Keycloak admin access not configured)
     *
     * @param id &#x60;_id&#x60; of the source meeting
     * @param meetingIterationRequest 
     * @return [Meeting]
     */
    @POST("meeting/iteration/{id}")
    suspend fun addMeetingIteration(@Path("id") id: kotlin.String, @Body meetingIterationRequest: MeetingIterationRequest): Response<Meeting>

    /**
     * GET meeting/manage
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60;. All meetings the caller may manage, in any approval state: admins get every meeting, managers those whose &#x60;meet_id&#x60; is in the token &#x60;events&#x60; claim. Newest first.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (no user token)
     *  - 500: Internal Server Error
     *
     * @return [kotlin.collections.List<Meeting>]
     */
    @GET("meeting/manage")
    suspend fun getManageableMeetings(): Response<kotlin.collections.List<Meeting>>

    /**
     * GET meeting/{id}
     * 
     * Public — no authentication required. A meeting that isn&#39;t approved is returned only to admins, its managers (&#x60;meet_id&#x60; in the token &#x60;events&#x60; claim) and service-key callers; everyone else gets 404.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param id 
     * @return [Meeting]
     */
    @GET("meeting/{id}")
    suspend fun getMeeting(@Path("id") id: kotlin.String): Response<Meeting>

    /**
     * GET meeting/meet/{meet_id}
     * 
     * Public — no authentication required. A meeting that isn&#39;t approved is returned only to admins, its managers (&#x60;meet_id&#x60; in the token &#x60;events&#x60; claim) and service-key callers; everyone else gets 404.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meetId 
     * @return [Meeting]
     */
    @GET("meeting/meet/{meet_id}")
    suspend fun getMeetingByMeetId(@Path("meet_id") meetId: kotlin.String): Response<Meeting>

    /**
     * GET meeting/between/{date_start}/{date_end}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 501: Not Implemented
     *
     * @param dateStart 
     * @param dateEnd 
     * @return [Unit]
     */
    @GET("meeting/between/{date_start}/{date_end}")
    suspend fun getMeetingWithDateBetween(@Path("date_start") dateStart: kotlin.String, @Path("date_end") dateEnd: kotlin.String): Response<Unit>

    /**
     * GET meeting
     * 
     * Public — no authentication required. Returns **approved** meetings only (&#x60;approval&#x60; absent or &#x60;APPROVED&#x60;), also for admins and service-key callers. Meetings a caller may manage, in any approval state: &#x60;GET /meeting/manage&#x60;.
     * Responses:
     *  - 200: OK
     *  - 500: Internal Server Error
     *
     * @param search  (optional)
     * @return [kotlin.collections.List<Meeting>]
     */
    @GET("meeting")
    suspend fun getMeetings(@Query("search") search: kotlin.String? = null): Response<kotlin.collections.List<Meeting>>

    /**
     * DELETE meeting/{id}
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60;, or the service key; the handler then checks the stored meeting: admins and service-key callers may delete any meeting, its managers only while it is &#x60;PENDING&#x60; or &#x60;REJECTED&#x60;. Also deletes the meeting&#39;s Keycloak group if this service created it.
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request
     *  - 403: Forbidden (not allowed to delete this meeting)
     *  - 404: Not Found
     *
     * @param id 
     * @return [Unit]
     */
    @DELETE("meeting/{id}")
    suspend fun removeMeeting(@Path("id") id: kotlin.String): Response<Unit>

    /**
     * PUT meeting/approval/{id}
     * 
     * Requires Keycloak realm role &#x60;admin&#x60; (or the service key). Approves or rejects a meeting; sets &#x60;approval&#x60;, &#x60;approval_note&#x60;, &#x60;approved_by&#x60; (token &#x60;sub&#x60;) and &#x60;approved_at&#x60;. Only approved meetings appear in the public meeting lists. Works in any state: rejecting an approved meeting revokes its approval.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid id or body)
     *  - 404: Not Found
     *  - 500: Internal Server Error
     *
     * @param id 
     * @param meetingApprovalRequest 
     * @return [Meeting]
     */
    @PUT("meeting/approval/{id}")
    suspend fun setMeetingApproval(@Path("id") id: kotlin.String, @Body meetingApprovalRequest: MeetingApprovalRequest): Response<Meeting>

    /**
     * PUT meeting
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with the body&#39;s &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. &#x60;meet_id&#x60; can&#39;t be changed (400 if it differs from the stored meeting). &#x60;approval*&#x60;, &#x60;created_by&#x60; and &#x60;added_at&#x60; are kept from the stored meeting; updating a &#x60;REJECTED&#x60; meeting sets it back to &#x60;PENDING&#x60;.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `course`, `meet_id` changed)
     *  - 404: Not Found
     *  - 500: Internal Server Error
     *
     * @param meeting 
     * @return [Meeting]
     */
    @PUT("meeting")
    suspend fun updateMeeting(@Body meeting: Meeting): Response<Meeting>

}
