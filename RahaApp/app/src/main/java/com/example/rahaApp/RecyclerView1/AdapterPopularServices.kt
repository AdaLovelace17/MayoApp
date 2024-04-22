package com.example.rahaApp.RecyclerView1
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.R
import com.example.rahaApp.ServiceActivity

class AdapterPopularServices(private val servicesList:ArrayList<PopularServices>):
    RecyclerView.Adapter<AdapterPopularServices.HolderAdapter>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderAdapter {
        val ItemView=LayoutInflater.from(parent.context).inflate(R.layout.list_items,parent,false)
        return HolderAdapter(ItemView)
    }
    override fun getItemCount(): Int {
        return (servicesList.size + 1) / 2
    }

    override fun onBindViewHolder(holder: HolderAdapter, position: Int) {
        val item1Position = position * 2
        val item2Position = position * 2 + 1

        if (item1Position < servicesList.size) {
            holder.bindItem1(servicesList[item1Position])
        }

        if (item2Position < servicesList.size) {
            holder.bindItem2(servicesList[item2Position])
        }

    }

    class HolderAdapter(itemView:View):RecyclerView.ViewHolder(itemView){
        val ServiceImage: AppCompatImageView =itemView.findViewById(R.id.image_)
        val servicesTitle:TextView=itemView.findViewById(R.id.Title)
        val providerImage:AppCompatImageView=itemView.findViewById(R.id.PoviderImage)
        val ProviderName:TextView=itemView.findViewById(R.id.ProviderName)
        val price:TextView=itemView.findViewById((R.id.Price))
        val rating:TextView=itemView.findViewById(R.id.rating)

        private val serviceImage2: AppCompatImageView = itemView.findViewById(R.id.image_2)
        private val servicesTitle2: TextView = itemView.findViewById(R.id.Title_2)
        private val providerImage2: AppCompatImageView = itemView.findViewById(R.id.PoviderImage_2)
        private val providerName2: TextView = itemView.findViewById(R.id.ProviderName_2)
        private val price2: TextView = itemView.findViewById(R.id.Price_2)
        private val rating2: TextView = itemView.findViewById(R.id.rating_2)

        fun bindItem1(item: PopularServices) {
            ServiceImage.setImageResource(item.ServiceImage)
            servicesTitle.text = item.serviceName
            providerImage.setImageResource(item.ProviderImage)
            ProviderName.text = item.providerName
            price.text = item.price
            rating.text = item.rating
        }

        fun bindItem2(item: PopularServices) {
            serviceImage2.setImageResource(item.ServiceImage)
            servicesTitle2.text = item.serviceName
            providerImage2.setImageResource(item.ProviderImage)
            providerName2.text = item.providerName
            price2.text = item.price
            rating2.text = item.rating
        }

        val SeeMore:TextView=itemView.findViewById(R.id.SeeMore)
        val SeeMore2:TextView=itemView.findViewById(R.id.SeeMore_2)
        init{
            val clickListener = View.OnClickListener {
                val intent = Intent(itemView.context, ServiceActivity::class.java)
                itemView.context.startActivity(intent)
            }
            SeeMore.setOnClickListener(clickListener)
            SeeMore2.setOnClickListener(clickListener)
        }
    }
}

