package com.example.datarecyclerview

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.datarecyclerview.databinding.ActivityMainBinding
import org.json.JSONException


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var mRequestQueue: RequestQueue? = null
    private var facebookFeedModalArrayList: ArrayList<FacebookFeedModal>? = null
    private var progressBar: ProgressBar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        //enableEdgeToEdge()
        setContentView(binding.root)

        progressBar = binding.idLoadingPB

        getFacebookFeeds();
    }

    private fun getFacebookFeeds() {
        facebookFeedModalArrayList = ArrayList()

        mRequestQueue = Volley.newRequestQueue(this)
        mRequestQueue!!.cache.clear()

        val url = "https://jsonkeeper.com/b/OB3B"

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.GET, url, null,
            { response ->
                progressBar!!.visibility = View.GONE
                try {
                    val authorName = response.getString("authorName")
                    val authorImage = response.getString("authorImage")

                    val feedsArray = response.getJSONArray("feeds")

                    for (i in 0 until feedsArray.length()) {
                        val feedsObj = feedsArray.getJSONObject(i)

                        val feedModal = FacebookFeedModal(
                            authorImage,
                            authorName,
                            feedsObj.getString("postDate"),
                            feedsObj.getString("postDescription"),
                            feedsObj.getString("postIV"),
                            feedsObj.getString("postLikes"),
                            feedsObj.getString("postComments")
                        )

                        facebookFeedModalArrayList!!.add(feedModal)
                    }

                    val adapter = FacebookFeedRVAdapter(this, facebookFeedModalArrayList!!)
                    binding.idRVInstaFeeds.layoutManager =
                        LinearLayoutManager(this, RecyclerView.VERTICAL, false)
                    binding.idRVInstaFeeds.adapter = adapter
                    checkEmptyState()

                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            },
            { error ->
                Toast.makeText(this, "Fail to get data: $error", Toast.LENGTH_SHORT).show()
            }
        )

        mRequestQueue!!.add(jsonObjectRequest)
    }

    private fun checkEmptyState() {
        if (facebookFeedModalArrayList!!.isEmpty()) {
            binding.idRVInstaFeeds.visibility = View.GONE
            binding.emptyView.visibility = View.VISIBLE
        } else {
            binding.idRVInstaFeeds.visibility = View.VISIBLE
            binding.emptyView.visibility = View.GONE
        }
    }
}