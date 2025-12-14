package com.example.nfdb.network

import com.example.nfdb.network.detail.*
import retrofit2.Call
import retrofit2.Retrofit
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.RequestBody
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.*

private const val BASE_URL = "https://api.themoviedb.org/3/"

private const val REGION = "&region=be"

private const val KEY_API = "?api_key=bbd36e52b6eec3fa03a90d1891b37faf"

private const val LANGUAGE = "&language=fr-FR"

private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

private val retrofit = Retrofit.Builder().addConverterFactory(MoshiConverterFactory.create(moshi))
    .baseUrl(BASE_URL)
    .build()

/**
 * Interface that handle the api to the application
 */
interface TheMovieDBApiService {

    /**
     * Get the list of movie that user can discover
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("discover/movie$KEY_API$LANGUAGE")
    suspend fun getDiscoverMovies(@Query("page") nbPage: Int?): DiscoverMovieProperty

    /**
     * Get a new session id for a guest user
     * @return GuestProperty
     */
    @GET("authentication/guest_session/new$KEY_API")
    suspend fun createGuest(): GuestProperty

    /**
     * Get the detail for a movie with the id
     * @param movieId the id of the movie
     * @return DetailMovieProperty
     */
    @GET("movie/{movieId}$KEY_API$LANGUAGE")
    suspend fun getDetailsMovie(@Path("movieId") movieId: Int): DetailMovieProperty

    /**
     * Get the detail of a cast for the movie with the id
     * @param movieId the id of the movie
     * @return DetailCastProperty
     */
    @GET("movie/{movieId}/credits$KEY_API$LANGUAGE")
    suspend fun getDetailCastMovie(@Path("movieId") movieId: Int): DetailCastProperty

    /**
     * Get a list of movie recommended for the movie given with his id
     * @param movieId the id of the movie
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("movie/{movieId}/recommendations$KEY_API$LANGUAGE")
    suspend fun getRecommendationMovie(
        @Path("movieId") movieId: Int,
        @Query("page") nbPage: Int?
    ): DiscoverMovieProperty

    /**
     * Get the detail for a person with his id
     * @param personId the id of the person
     * @return DetailPersonProperty
     */
    @GET("person/{personId}$KEY_API$LANGUAGE")
    suspend fun getDetailPerson(@Path("personId") personId: Int): DetailPersonProperty

    /**
     * Get the detail of the credit for a person with his id
     * @param personId the id of the person
     * @return DetailMovieCreditProperty
     */
    @GET("person/{personId}/movie_credits$KEY_API$LANGUAGE")
    suspend fun getDetailMovieCreditPerson(@Path("personId") personId: Int): DetailMovieCreditProperty

    /**
     * Get the list of popular movie right now
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("movie/popular$KEY_API$REGION$LANGUAGE")
    suspend fun getPopularMovies(@Query("page") nbPage: Int?): DiscoverMovieProperty

    /**
     * Get the list of top rated movie right now
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("movie/top_rated$KEY_API$REGION$LANGUAGE")
    suspend fun getTopRatedMovies(@Query("page") nbPage: Int?): DiscoverMovieProperty

    /**
     * Get the list of popular actors right now
     * @param nbPage the current page to display
     * @return DiscoverActorProperty
     */
    @GET("person/popular$KEY_API$REGION$LANGUAGE")
    suspend fun getPopularActors(@Query("page") nbPage: Int?): DiscoverActorProperty

    /**
     * Get the list of movie with the request given
     * @param query the request given
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("search/movie$KEY_API$LANGUAGE")
    suspend fun getSearchMovie(
        @Query("query") query: String,
        @Query("page") nbPage: Int?
    ): DiscoverMovieProperty

    /**
     * Get the list of person with the request given
     * @param query the request given
     * @param nbPage the current page to display
     * @return PersonSearchProperty
     */
    @GET("search/person$KEY_API$LANGUAGE")
    suspend fun getSearchPerson(
        @Query("query") query: String,
        @Query("page") nbPage: Int?
    ): PersonSearchProperty

    /**
     * Get the token for a new session
     * @return TokenProperty
     */
    @GET("authentication/token/new$KEY_API")
    suspend fun getNewToken(): TokenProperty

    /**
     * Get the token for a new session with a login
     * @param requestBody the request body with required data
     * @return TokenProperty
     */
    @POST("authentication/token/validate_with_login$KEY_API")
    suspend fun createSessionWithLogin(@Body requestBody: RequestBody): TokenProperty

    /**
     * Create a session and get the id of the session for the application
     * @param requestBody the request body with required data
     * @return SessionProperty
     */
    @POST("authentication/session/new$KEY_API")
    suspend fun createSessionId(@Body requestBody: RequestBody): SessionProperty

    /**
     * Delete the current session of the application
     * @param requestBody the request body with required data
     * @return LogoutProperty
     */
    @HTTP(method = "DELETE", path = "authentication/session$KEY_API", hasBody = true)
    suspend fun logoutSessionId(@Body requestBody: RequestBody): LogoutProperty

    /**
     * Get the detail of the current account with the current session id
     * @param sessionId the current session id of the account
     * @return AccountProperty
     */
    @GET("account$KEY_API")
    suspend fun getAccountDetail(@Query("session_id") sessionId: String): AccountProperty

    /**
     * Get the list of favorite movies of the account
     * @param accountId the id of the account
     * @param sessionId the current session id
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("account/{account_id}/favorite/movies$KEY_API$LANGUAGE")
    suspend fun getFavoriteMovies(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
        @Query("page") nbPage: Int?
    ): DiscoverMovieProperty

    /**
     * Add the current movie to the list of favorite movies of the account
     * @param accountId the id of the account
     * @param sessionId the session id of the application with the current account connected
     * @param requestBody the request body with requested data
     * @return ResponseProperty
     */
    @Headers("Content-Type: application/json;charset=utf-8")
    @POST("account/{account_id}/favorite$KEY_API")
    suspend fun addToFavorite(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
        @Body requestBody: RequestBody
    ): ResponseProperty

    /**
     * Rate the current movie with the require value in request body
     * @param movieId the movie id the use want to rate
     * @param guestSessionId the session id of the guest
     * @param sessionId the session id of the account user
     * @param requestBody the request body with requested data
     * @return ResponseProperty
     */
    @Headers("Content-Type: application/json;charset=utf-8")
    @POST("movie/{movie_id}/rating$KEY_API")
    suspend fun rateMovie(
        @Path("movie_id") movieId: Int,
        @Query("guest_session_id") guestSessionId: String?,
        @Query("session_id") sessionId: String?,
        @Body requestBody: RequestBody
    ): ResponseProperty

    /**
     * Get the list of rated movie of the user account
     * @param accountId the id of the account
     * @param sessionId the id of the current session
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("account/{account_id}/rated/movies$KEY_API$LANGUAGE")
    suspend fun getRatedMovies(
        @Path("account_id") accountId: Int?,
        @Query("session_id") sessionId: String,
        @Query("page") nbPage: Int?
    ): DiscoverMovieProperty

    /**
     * Add the current movie to the watchlist movies of the account user
     * @param accountId the id of the account
     * @param sessionId the id of the current session
     * @param requestBody the request body with requested data
     * @return ResponseProperty
     */
    @Headers("Content-Type: application/json;charset=utf-8")
    @POST("account/{account_id}/watchlist$KEY_API")
    suspend fun addToWatchlist(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
        @Body requestBody: RequestBody
    ): ResponseProperty

    /**
     * Get the list of movies from the watchlist movies of the account user
     * @param accountId the id of the account
     * @param sessionId the id  of the current session
     * @param nbPage the current page to display
     * @return DiscoverMovieProperty
     */
    @GET("account/{account_id}/watchlist/movies$KEY_API$LANGUAGE")
    suspend fun getWatchListMovies(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
        @Query("page") nbPage: Int?
    ): DiscoverMovieProperty
}

object TheMovieDBApi {
    val retrofitService: TheMovieDBApiService by lazy {
        retrofit.create(TheMovieDBApiService::class.java)
    }
}