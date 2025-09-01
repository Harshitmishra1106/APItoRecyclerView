package com.example.datarecyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.datarecyclerview.databinding.FacebookFeedRvItemBinding
import com.squareup.picasso.Picasso




class FacebookFeedRVAdapter(var context: Context,var list: ArrayList<FacebookFeedModal>) : RecyclerView.Adapter<FacebookFeedRVAdapter.FacebookFeedViewHolder>() {

    inner class FacebookFeedViewHolder(view: View): RecyclerView.ViewHolder(view){
        var binding: FacebookFeedRvItemBinding = FacebookFeedRvItemBinding.bind(view)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacebookFeedRVAdapter.FacebookFeedViewHolder {
        return FacebookFeedViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.facebook_feed_rv_item,parent,false))

    }

    override fun onBindViewHolder(holder: FacebookFeedRVAdapter.FacebookFeedViewHolder, position: Int) {
        val modal = list[position]

        //Picasso.get().load(modal.authorImage).into(holder.binding.idCVAuthor)
        //image loading not possible as url expired
        holder.binding.idTVAuthorName.text = modal.authorName
        holder.binding.idTVTime.text = modal.postDate
        holder.binding.idTVDescription.text = modal.postDescription
        //Picasso.get().load(modal.postIV).into(holder.binding.idIVPost)
        //image loading not possible as url expired
        holder.binding.idTVLikes.text = modal.postLikes
        holder.binding.idTVComments.text = modal.postComments
    }

    override fun getItemCount(): Int {
        return list.size
    }

}