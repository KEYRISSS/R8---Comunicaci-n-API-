package ragavi.com.retrofit25

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class WineAdapter(
    private val list: List<Wine>
) : RecyclerView.Adapter<WineAdapter.WineViewHolder>() {

    class WineViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgWine: ImageView = view.findViewById(R.id.imgWine)
        val txtName: TextView = view.findViewById(R.id.txtWineName)
        val txtWinery: TextView = view.findViewById(R.id.txtWinery)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WineViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wine, parent, false)
        return WineViewHolder(view)
    }

    override fun onBindViewHolder(holder: WineViewHolder, position: Int) {

        val coffee = list[position]

        holder.txtName.text = coffee.title
        holder.txtWinery.text = coffee.description

        Glide.with(holder.itemView.context)
            .load(coffee.image)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_close_clear_cancel)
            .into(holder.imgWine)
    }

    override fun getItemCount(): Int {
        return list.size
    }
}