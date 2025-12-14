package com.example.nfdb

import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.core.net.toUri
import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.nfdb.database.HistorySearchMovie
import com.example.nfdb.database.HistorySearchPeople
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.detail.ActorGridAdapter
import com.example.nfdb.detail.CrewGridAdapter
import com.example.nfdb.discover.MovieGridAdapter
import com.example.nfdb.homemade.HomemadeGridAdapter
import com.example.nfdb.network.detail.Cast
import com.example.nfdb.network.detail.Crew
import com.example.nfdb.network.Movie
import com.example.nfdb.network.PersonProperty
import com.example.nfdb.search.HistoryMovieGridAdapter
import com.example.nfdb.search.HistoryPersonGridAdapter
import com.example.nfdb.search.person.PersonGridAdapter
import kotlin.collections.ArrayList as ArrayList

private const val IMAGE_URL = "https://image.tmdb.org/t/p/w500/"

/**
 * Load an image from internet and bind it to an image view
 * @param imgView the image view
 * @param imgUrl the image url
 */
@BindingAdapter("imageUrl")
fun bindImage(imgView: ImageView, imgUrl: String?) {
    Log.i("BindingAdapter", "bindImage : imgUrl : $imgUrl")
    if (imgUrl.isNullOrBlank()) {
        Log.i("BindingAdapter", "bindImage : Enter Null imageSource")
        imgView.setImageResource(R.drawable.ic_broken_image)
    } else {
        imgUrl.let {
            val realImgUrl = IMAGE_URL.plus(imgUrl)
            val imgUri = realImgUrl.toUri().buildUpon().scheme("https").build()
            Glide.with(imgView.context).load(imgUri).apply(
                RequestOptions()
                    .placeholder(R.drawable.loading_animation)
                    .error(R.drawable.ic_broken_image)
            ).into(imgView)
        }
    }
}

/**
 * Load an image from an uri and bind it to the image view
 * @param imgView the image view
 * @param imgUri the image uri
 */
@BindingAdapter("setUri")
fun bindImageWithUri(imgView: ImageView, imgUri: String?) {
    if (imgUri.isNullOrBlank()) {
        Log.i("BindingAdapter", "bindImageWithUri : uri empty")
    } else {
        imgUri.let {
            Log.i("BindingAdapter", "bindImageWithUri : uri : $it")
            imgView.setImageURI(it.toUri())
        }
    }
}

/**
 * Set the average rating of a movie to a text view
 * @param textView the text view
 * @param nbDouble the rate average
 */
@BindingAdapter("doubleText")
fun bindDoubleToText(textView: TextView, nbDouble: Double?) {
    Log.i("BindingAdapter", "bindDoubleToText Enter")
    val textFinal = nbDouble.toString().plus("/10")
    textView.text = textFinal
    Log.i("BindingAdapter", "bindDoubleToText End")
}

/**
 * Bind a list of movie to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of movie
 */
@BindingAdapter("listDataMovie")
fun bindRecyclerViewMovie(recyclerView: RecyclerView, data: List<Movie>?) {
    Log.i("BindingAdapter", "bindRecyclerViewMovie Enter")
    val adapter = recyclerView.adapter as MovieGridAdapter
    adapter.submitList(data)
    Log.i("BindingAdapter", "bindRecyclerViewMovie End")
}

/**
 * Bind a list of actor to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of actor
 */
@BindingAdapter("listDataCast")
fun bindRecyclerViewCast(recyclerView: RecyclerView, data: List<Cast>?) {
    Log.i("BindingAdapter", "bindRecyclerViewCast Enter")
    val adapter = recyclerView.adapter as ActorGridAdapter
    adapter.submitList(data)
    Log.i("BindingAdapter", "bindRecyclerViewCast End")
}

/**
 * Bind a list of person to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of person
 */
@BindingAdapter("listDataPerson")
fun bindRecyclerViewPerson(recyclerView: RecyclerView, data: List<PersonProperty>?) {
    val adapter = recyclerView.adapter as PersonGridAdapter
    adapter.submitList(data)
}

/**
 * Bind a list of crew to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of crew
 */
@BindingAdapter("listDataCrew")
fun bindRecyclerViewCrew(recyclerView: RecyclerView, data: List<Crew>?) {
    Log.i("BindingAdapter", "bindRecyclerViewCrew Enter")
    val adapter = recyclerView.adapter as CrewGridAdapter
    adapter.submitList(data)
    Log.i("BindingAdapter", "bindRecyclerViewCrew End")
}

/**
 * Bind a list of history person to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of history person
 */
@BindingAdapter("listDataHistoryPerson")
fun bindRecyclerViewHistoryPerson(recyclerView: RecyclerView, data: List<HistorySearchPeople>?) {
    Log.i("BindingAdapter", "bindRecyclerViewHistoryPerson Enter : recycler : $recyclerView")
    Log.i("BindingAdapter", "bindRecyclerViewHistoryPerson Enter : data : ${data.toString()}")
    val adapter = recyclerView.adapter as HistoryPersonGridAdapter
    adapter.submitList(data)
    Log.i("BindingAdapter", "bindRecyclerViewHistoryPerson End")
}

/**
 * Bind a list of history movie to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of history movie
 */
@BindingAdapter("listDataHistoryMovie")
fun bindRecyclerViewHistoryMovie(recyclerView: RecyclerView, data: List<HistorySearchMovie>?) {
    Log.i("BindingAdapter", "bindRecyclerViewHistoryPerson Enter : recycler : $recyclerView")
    Log.i("BindingAdapter", "bindRecyclerViewHistoryPerson Enter : data : ${data.toString()}")
    val adapter = recyclerView.adapter as HistoryMovieGridAdapter
    adapter.submitList(data)
    Log.i("BindingAdapter", "bindRecyclerViewHistoryMovie End")
}

/**
 * Bind a list of homemade movie to a recycler view
 * @param recyclerView the recycler view
 * @param data the list of homemade movie
 */
@BindingAdapter("listDataHomemadeMovie")
fun bindRecyclerHomemadeMovie(recyclerView: RecyclerView, data: List<HomemadeMovie>?) {
    val adapter = recyclerView.adapter as HomemadeGridAdapter
    adapter.submitList(data)
}

/**
 * Bind the birthday date if null or not to a text view
 * @param textView the text view
 * @param text the birthday date
 */
@BindingAdapter("birthday")
fun bindBirthdayToText(textView: TextView, text: String?) {
    var textFinal = "Né : "
    textFinal = if (text == null) {
        textFinal.plus("-")
    } else {
        textFinal.plus(text)
    }
    textView.text = textFinal
}

/**
 * Bind the deathday date if null or not to a text view
 * @param textView the text view
 * @param text the deathday date
 */
@BindingAdapter("deathday")
fun bindDeathdayToText(textView: TextView, text: String?) {
    var textFinal = "Mort : "
    textFinal = if (text == null) {
        textFinal.plus("-")
    } else {
        textFinal.plus(text)
    }
    textView.text = textFinal
}

/**
 * Bind two information of a crew into the center of a textview
 * @param textView the text view
 * @param crew the person of the crew
 */
@BindingAdapter("centerTextCrew")
fun bindCrewToText(textView: TextView, crew: Crew?) {
    if (crew != null) {
        val finalText = crew.name.plus("\n").plus(crew.job)
        textView.text = finalText
    }
}

/**
 * Bind to the textview the directors of a movie
 * @param textView the textview
 * @param data the list of crew
 */
@BindingAdapter("listDirector")
fun bindListCrewDirectorToText(textView: TextView, data: List<Crew>?) {
    if (data != null) {
        val finalDirectors = ArrayList<String>()
        for (employee in data) {
            if (employee.job == "Director")
                finalDirectors.add(employee.name)
        }
        var finalText = finalDirectors.removeFirst()
        for (director in finalDirectors) {
            finalText = finalText.plus(", $director")
        }
        textView.text = finalText
    }
}

/**
 * Bind to the textview the writers of a movie
 * @param textView the textview
 * @param data the list of crew
 */
@BindingAdapter("listWriting")
fun bindListCrewWritersToText(textView: TextView, data: List<Crew>?) {
    data?.let {
        var finalWriter = ArrayList<String>()
        for (employee in it) {
            if (employee.job == "Writer")
                finalWriter.add(employee.name)
        }
        if (finalWriter.isEmpty()) {
            for (employee in it) {
                if (employee.department == "Writing")
                    finalWriter.add(employee.name)
            }
            finalWriter = LinkedHashSet(finalWriter).toMutableList() as ArrayList<String>
        }
        if (finalWriter.isNotEmpty()) {
            var finalText = finalWriter.removeFirst()
            for (writer in finalWriter) {
                finalText = finalText.plus(", $writer")
            }
            textView.text = finalText
        } else {
            textView.text = "-"
        }

    }
}

/**
 * Bind to a text view a integer
 * @param textView the text view
 * @param nbInt the integer
 */
@BindingAdapter("intToText")
fun bindIntToText(textView: TextView, nbInt: Int) {
    Log.i("BindingAdapter", "bindIntToText Enter")
    textView.text = nbInt.toString()
    Log.i("BindingAdapter", "bindIntToText End")
}

/**
 * Bind to a text view a welcome message with the username of the user
 * @param textView the text view
 * @param text the text of welcome
 */
@BindingAdapter("welcomeAccount")
fun bindWelcomeText(textView: TextView, text: String?) {
    Log.i("BindingAdapter", "bindWelcomeText Enter")
    val finalText = "Bienvenue $text"
    textView.text = finalText
    Log.i("BindingAdapter", "bindWelcomeText End")
}

