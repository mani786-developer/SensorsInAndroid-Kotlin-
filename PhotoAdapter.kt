package com.example.hardwareandsensors

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PhotoAdapter(
    private val context: Context,
    private val photoList: MutableList<PhotoItem>
) : RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder>() {

    class PhotoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbImage: ImageView = itemView.findViewById(R.id.thumbImage)
        val locationText: TextView = itemView.findViewById(R.id.locationText)
        val mapIcon: ImageView = itemView.findViewById(R.id.mapIcon)   // FIXED
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.photo_item, parent, false)
        return PhotoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PhotoViewHolder, position: Int) {
        val photo = photoList[position]

        // Load image using Glide
        Glide.with(context)
            .load(photo.filePath)
            .into(holder.thumbImage)

        // Show latitude & longitude
        holder.locationText.text = "Lat: ${photo.latitude}, Lon: ${photo.longitude}"

        // Open Google Maps when map icon clicked
        holder.mapIcon.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:${photo.latitude},${photo.longitude}")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            context.startActivity(mapIntent)
        }

        // Open full-screen image when thumbnail clicked
        holder.thumbImage.setOnClickListener {
            val intent = Intent(context, FullScreenPhotoActivity::class.java)
            intent.putExtra("photoPath", photo.filePath)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = photoList.size

    fun addPhoto(photo: PhotoItem) {
        photoList.add(0, photo)
        notifyItemInserted(0)
    }
}
