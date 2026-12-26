package de.swimresults.api.imports.apis

import de.swimresults.api.imports.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.google.gson.annotations.SerializedName

import de.swimresults.api.imports.models.Error
import de.swimresults.api.imports.models.ImportFileRequest
import de.swimresults.api.imports.models.ImportPreview

interface FileApi {
    /**
     * POST file
     * 
     * Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; (any meeting), or the service key.
     * Responses:
     *  - 200: OK
     *  - 403: No access to this meeting
     *  - 409: An import is running for this meeting
     *  - 500: Internal Server Error
     *
     * @param importFileRequest 
     * @return [Unit]
     */
    @POST("file")
    suspend fun importFile(@Body importFileRequest: ImportFileRequest): Response<Unit>

    /**
     * POST file/preview
     * 
     * What importing the file would change; nothing is written. Takes the same request as &#x60;POST /file&#x60;. Requires realm role &#x60;manager&#x60; or &#x60;admin&#x60; (any meeting), or the service key.
     * Responses:
     *  - 200: OK
     *  - 400: Bad Request
     *  - 409: An import is running for this meeting
     *  - 422: The file or the settings for it can't be used
     *  - 503: The current data of the meeting could not be read
     *
     * @param importFileRequest 
     * @return [ImportPreview]
     */
    @POST("file/preview")
    suspend fun previewFile(@Body importFileRequest: ImportFileRequest): Response<ImportPreview>

}
