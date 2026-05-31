package ragavi.com.retrofit25
import retrofit2.Call
import retrofit2.http.GET

interface WineApiService {
    @GET("coffee/hot")
    fun getRedWines(): Call<List<Wine>>
}