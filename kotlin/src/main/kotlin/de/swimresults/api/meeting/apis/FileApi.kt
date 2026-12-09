package de.swimresults.api.meeting.apis

import de.swimresults.api.meeting.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.google.gson.annotations.SerializedName

import de.swimresults.api.meeting.models.AuthError
import de.swimresults.api.meeting.models.Error
import de.swimresults.api.meeting.models.StorageFile

import okhttp3.MultipartBody

interface FileApi {
    /**
     * POST file
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; (any meeting), or the service key.
     * Responses:
     *  - 200: OK
     *  - 500: Internal Server Error
     *
     * @param storageFile 
     * @return [StorageFile]
     */
    @POST("file")
    suspend fun addFile(@Body storageFile: StorageFile): Response<StorageFile>

    /**
     * POST file/meet/{meet_id}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. Creates a file record of the meeting. &#x60;_id&#x60;, &#x60;meeting&#x60; (from the path; a different &#x60;meeting&#x60; in the body is rejected), &#x60;downloads&#x60;, &#x60;added_at&#x60; and &#x60;updated_at&#x60; are set by the service. &#x60;name&#x60; (1 to 120 characters) is required; it is a translation key in the apps (&#x60;MEETING_INFO&#x60;, &#x60;START_LIST&#x60;, &#x60;RESULTS_LIST&#x60;, …) or a name shown as written. &#x60;url&#x60; must be http(s); &#x60;path&#x60; is relative to the download server. To attach a file, upload it afterwards (&#x60;POST /file/meet/{meet_id}/{id}/upload&#x60;).
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `meet_id`, id or body)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param storageFile 
     * @return [StorageFile]
     */
    @POST("file/meet/{meet_id}")
    suspend fun addFileToMeeting(@Path("meet_id") meetId: kotlin.String, @Body storageFile: StorageFile): Response<StorageFile>

    /**
     * GET file/{id}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param id 
     * @return [StorageFile]
     */
    @GET("file/{id}")
    suspend fun getFile(@Path("id") id: kotlin.String): Response<StorageFile>

    /**
     * GET file/meeting/{meeting}/name/{name}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param meeting 
     * @param name 
     * @return [StorageFile]
     */
    @GET("file/meeting/{meeting}/name/{name}")
    suspend fun getFileByNameAndMeeting(@Path("meeting") meeting: kotlin.String, @Path("name") name: kotlin.String): Response<StorageFile>

    /**
     * GET file/meeting/list/{meeting}
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 500: Internal Server Error
     *
     * @param meeting 
     * @return [kotlin.collections.List<StorageFile>]
     */
    @GET("file/meeting/list/{meeting}")
    suspend fun getFileListByMeeting(@Path("meeting") meeting: kotlin.String): Response<kotlin.collections.List<StorageFile>>

    /**
     * GET file
     * 
     * Public — no authentication required.
     * Responses:
     *  - 200: OK
     *  - 500: Internal Server Error
     *
     * @return [kotlin.collections.List<StorageFile>]
     */
    @GET("file")
    suspend fun getFiles(): Response<kotlin.collections.List<StorageFile>>

    /**
     * GET file/meet/{meet_id}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. All files of the meeting, also those not in the public file list (&#x60;in_file_list&#x60; false, &#x60;hidden&#x60;), sorted by &#x60;ordering&#x60;. For the organisers&#39; file management in the ManagerApplication.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `meet_id`, id or body)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @return [kotlin.collections.List<StorageFile>]
     */
    @GET("file/meet/{meet_id}")
    suspend fun getFilesOfMeeting(@Path("meet_id") meetId: kotlin.String): Response<kotlin.collections.List<StorageFile>>

    /**
     * POST file/increment
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; (any meeting), or the service key.
     * Responses:
     *  - 200: OK
     *  - 404: Not Found
     *  - 500: Internal Server Error
     *
     * @param body 
     * @return [Unit]
     */
    @POST("file/increment")
    suspend fun incrementDownloads(@Body body: kotlin.String): Response<Unit>

    /**
     * DELETE file/{id}
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; (any meeting), or the service key.
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request
     *  - 404: Not Found
     *
     * @param id 
     * @return [Unit]
     */
    @DELETE("file/{id}")
    suspend fun removeFile(@Path("id") id: kotlin.String): Response<Unit>

    /**
     * DELETE file/meet/{meet_id}/{id}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. Deletes the record and the file uploaded for it, if any. Files placed on the server otherwise (SFTP, imports) are kept.
     * Responses:
     *  - 204: No Content
     *  - 400: Bad Request (invalid `meet_id`, id or body)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 404: Not Found (no file with this id in this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param id 
     * @return [Unit]
     */
    @DELETE("file/meet/{meet_id}/{id}")
    suspend fun removeFileOfMeeting(@Path("meet_id") meetId: kotlin.String, @Path("id") id: kotlin.String): Response<Unit>

    /**
     * PUT file
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; (any meeting), or the service key.
     * Responses:
     *  - 200: OK
     *  - 404: Not Found
     *  - 500: Internal Server Error
     *
     * @param storageFile 
     * @return [StorageFile]
     */
    @PUT("file")
    suspend fun updateFile(@Body storageFile: StorageFile): Response<StorageFile>

    /**
     * PUT file/meet/{meet_id}/{id}
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. Changes &#x60;name&#x60;, &#x60;path&#x60;, &#x60;url&#x60;, &#x60;extension&#x60;, &#x60;in_file_list&#x60;, &#x60;hidden&#x60;, &#x60;existing&#x60; and &#x60;ordering&#x60; (all of them: send the whole record). &#x60;meeting&#x60;, &#x60;downloads&#x60; and &#x60;added_at&#x60; stay as stored. If &#x60;path&#x60; moves away from a file uploaded for this record, the upload is deleted.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `meet_id`, id or body)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 404: Not Found (no file with this id in this meeting)
     *  - 500: Internal Server Error
     *
     * @param meetId 
     * @param id 
     * @param storageFile 
     * @return [StorageFile]
     */
    @PUT("file/meet/{meet_id}/{id}")
    suspend fun updateFileOfMeeting(@Path("meet_id") meetId: kotlin.String, @Path("id") id: kotlin.String, @Body storageFile: StorageFile): Response<StorageFile>

    /**
     * POST file/meet/{meet_id}/{id}/upload
     * 
     * Requires &#x60;admin&#x60;, or &#x60;manager&#x60; with &#x60;meet_id&#x60; in the token &#x60;events&#x60; claim, or the service key. Uploads the file for an existing record (multipart field &#x60;file&#x60;, at most 50 MB) and returns the record with &#x60;path&#x60; (&#x60;/&lt;meet_id&gt;/uploads/&lt;id&gt;/&lt;name&gt;&#x60;, served by the DownloadPage at &#x60;https://download.swimresults.de&lt;path&gt;&#x60;), &#x60;extension&#x60; from the file name, &#x60;existing&#x60; true and &#x60;url&#x60; cleared. The name is reduced to letters, digits, &#x60;.&#x60;, &#x60;_&#x60; and &#x60;-&#x60;. Replaces the record&#39;s previous upload. Allowed types: pdf, txt, csv, doc, docx, odt, rtf, xls, xlsx, ods, ppt, pptx, odp, dsv6, dsv7, dsv8, dsv8z, lef, lxf, zip, jpg, jpeg, png, webp, gif.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request (invalid `meet_id`, id or body)
     *  - 401: Unauthorized (no or invalid token)
     *  - 403: Forbidden (not an admin or a manager of this meeting)
     *  - 404: Not Found (no file with this id in this meeting)
     *  - 413: Payload Too Large (more than 50 MB)
     *  - 415: Unsupported Media Type (file type not allowed, or HTML content)
     *  - 500: Internal Server Error
     *  - 503: Service Unavailable (uploads are not configured on this server)
     *
     * @param meetId 
     * @param id 
     * @param file 
     * @return [StorageFile]
     */
    @Multipart
    @POST("file/meet/{meet_id}/{id}/upload")
    suspend fun uploadFileContent(@Path("meet_id") meetId: kotlin.String, @Path("id") id: kotlin.String, @Part file: MultipartBody.Part): Response<StorageFile>

}
