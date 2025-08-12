package com.example.myapplication.ui

import android.annotation.SuppressLint
import android.graphics.PorterDuff
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.ui.model.ComponentsItems
import com.example.test.R

class ComponentsAdapter(
    private val context: MainActivity,
    private val componentsItemsList: MutableList<ComponentsItems>,
) : RecyclerView.Adapter<ComponentsAdapter.ViewHolder>() {

    private var selectedPosition: Int = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item, parent, false)
        return ViewHolder(view)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {

        with(holder) {
            val item = componentsItemsList[position]

            tvTitle.text = item.title
            tvSubTitle.text = item.subtitle
            tvAmount.text = item.displayAmount

            if (position == selectedPosition) {
                ivSelect.setImageResource(R.drawable.circle_png)
                ivSelect.setColorFilter(
                    ContextCompat.getColor(context, R.color.pink),
                    PorterDuff.Mode.SRC_IN
                )
                clRoot.background = ContextCompat.getDrawable(context, R.drawable.bg_card_white_pink_border)
            } else {
                ivSelect.setImageResource(R.drawable.black_circle_thin_icon)
                ivSelect.setColorFilter(
                    ContextCompat.getColor(context, R.color.black),
                    PorterDuff.Mode.SRC_IN
                )
                clRoot.setBackgroundColor(ContextCompat.getColor(context, R.color.white))
            }

            ivSelect.setOnClickListener {
                val previousPosition = selectedPosition
                selectedPosition = position
                notifyItemChanged(previousPosition)
                notifyItemChanged(selectedPosition)
            }

            if (item.info != null) {
                tvAmount.visibility = View.GONE
                cvEasyEMI.visibility = View.VISIBLE
                cvBackBlack.visibility = View.VISIBLE
                tvEasyEMI.text = item.info
                tvHint.text = item.hint

            } else {
                tvAmount.visibility = View.VISIBLE
                cvEasyEMI.visibility = View.GONE
                cvBackBlack.visibility = View.GONE
            }
        }
    }

    override fun getItemCount(): Int = componentsItemsList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        val tvSubTitle: TextView = itemView.findViewById(R.id.tv_subtitle)
        val tvAmount: TextView = itemView.findViewById(R.id.tv_amount)
        val cvEasyEMI: CardView = itemView.findViewById(R.id.cv_EasyEMI)
        val tvEasyEMI: TextView = itemView.findViewById(R.id.tv_EasyEMI)
        val tvHint: TextView = itemView.findViewById(R.id.tv_hint)
        val ivInfoIcon: ImageView = itemView.findViewById(R.id.iv_info)
        val cvBackBlack: CardView = itemView.findViewById(R.id.cv_back_black)
        val clRoot: ConstraintLayout = itemView.findViewById(R.id.cl_root)
        val ivSelect: ImageView = itemView.findViewById(R.id.iv_select)
    }
}
