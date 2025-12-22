package com.example.rahaApp.RecyclerView1

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.app.ActivityCompat.startActivityForResult
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.R
import com.example.rahaApp.ServiceActivity
import com.example.rahaApp.databinding.ActivityMyServicesBinding
import com.example.rahaApp.databinding.ListServicesBinding
import com.google.firebase.database.FirebaseDatabase

class AdabterMyServices(private val servicesList: ArrayList<ServiceData>)
    : RecyclerView.Adapter<AdabterMyServices.HolderAdapter>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HolderAdapter {
        val ItemView= LayoutInflater.from(parent.context).inflate(R.layout.list_services,parent,false)
        return HolderAdapter(ItemView)
    }

    override fun getItemCount(): Int {
        val itemCount = (servicesList.size+1) / 2

        return itemCount

    }

    override fun onBindViewHolder(holder: HolderAdapter, position: Int) {
        val item1Position = position * 2
        val item2Position = position * 2 + 1

        if (item1Position < servicesList.size) {
            holder.bindItem1(servicesList[item1Position])
        }

        if (item2Position < servicesList.size) {
            holder.bindItem2(servicesList[item2Position])
        } else {
            // If there's no second item, hide the view for the second service
            holder.hideItem2()
        }
    }

    class HolderAdapter(itemView: View):RecyclerView.ViewHolder(itemView){
        val ServiceImage: AppCompatImageView =itemView.findViewById(R.id.image_)
        val servicesTitle:TextView=itemView.findViewById(R.id.Title)
        //val providerImage:AppCompatImageView=itemView.findViewById(R.id.PoviderImage)
        //val ProviderName:TextView=itemView.findViewById(R.id.ProviderName)
        val price:TextView=itemView.findViewById((R.id.Price))
        //val rating:TextView=itemView.findViewById(R.id.rating)

        private val serviceImage2: AppCompatImageView = itemView.findViewById(R.id.image_2)
        private val servicesTitle2: TextView = itemView.findViewById(R.id.Title_2)
        //private val providerImage2: AppCompatImageView = itemView.findViewById(R.id.PoviderImage_2)
        //private val providerName2: TextView = itemView.findViewById(R.id.ProviderName_2)
        private val price2: TextView = itemView.findViewById(R.id.Price_2)
       // private val rating2: TextView = itemView.findViewById(R.id.rating_2)
        var title:String?=null
        var description:String?=null
        var Price:String?=null
        var wilaya:String?=null
        var category:String?=null
        var picture:String?=null
        var userId:String?=null
        var serviceId:String?=null

        var title2:String?=null
        var description2:String?=null
        var Price2:String?=null
        var wilaya2:String?=null
        var category2:String?=null
        var picture2:String?=null
        var userId2:String?=null
        var serviceId2:String?=null


        fun bindItem1(item: ServiceData) {
            Glide.with(ServiceImage.context)
                .load(item.pictureService)
                .error(R.drawable.t1) // Placeholder for error
                .into(ServiceImage)
            servicesTitle.text = item.title
            //providerImage.setImageResource(item.ProviderImage)
            //ProviderName.text = item.providerName
            price.text = item.price.toString() +"Dzd"
            //rating.text = item.rating
            title=item.title
            description=item.description
            Price=item.price.toString()
            wilaya=item.wilaya
            category=item.category
            picture=item.pictureService
            userId=item.userId
            serviceId=item.servicesId
        }

        fun bindItem2(item: ServiceData) {
            Glide.with(serviceImage2.context)
                .load(item.pictureService)
                .error(R.drawable.t1) // Placeholder for error
                .into(serviceImage2)
            servicesTitle2.text = item.title
            //providerImage2.setImageResource(item.ProviderImage)
           // providerName2.text = item.providerName
            price2.text = item.price.toString()+"Dzd"
            //rating2.text = item.rating
            title2=item.title
            description2=item.description
            Price2=item.price.toString()
            wilaya2=item.wilaya
            category2=item.category
            picture2=item.pictureService
            userId2=item.userId
            serviceId2=item.servicesId

        }

        val SeeMore:TextView=itemView.findViewById(R.id.SeeMore)
        val SeeMore2:TextView=itemView.findViewById(R.id.SeeMore_2)
        init{
            SeeMore.setOnClickListener {
                val intent = Intent(itemView.context, ServiceActivity::class.java)
                intent.putExtra("title1", title)
                intent.putExtra("description1", description)
                intent.putExtra("price1", Price)
                intent.putExtra("wilaya1", wilaya)
                intent.putExtra("category1", category)
                intent.putExtra("picture1", picture)
                intent.putExtra("userId1", userId)
                intent.putExtra("serviceId1", serviceId)
                intent.putExtra("X", "0")
                itemView.context.startActivity(intent)
            }
           SeeMore2.setOnClickListener {
               val intent = Intent(itemView.context, ServiceActivity::class.java)
               intent.putExtra("title2", title2)
               intent.putExtra("description2", description2)
               intent.putExtra("price2", Price2)
               intent.putExtra("wilaya2", wilaya2)
               intent.putExtra("category2", category2)
               intent.putExtra("picture2", picture2)
               intent.putExtra("userId2", userId2)
               intent.putExtra("serviceId2", serviceId2)
               intent.putExtra("X", "1")
               itemView.context.startActivity(intent)
           }
        }
        fun hideItem2() {
            val layout2 = itemView.findViewById<LinearLayout>(R.id.service2)
            layout2.visibility = View.INVISIBLE
        }
    }


    }
