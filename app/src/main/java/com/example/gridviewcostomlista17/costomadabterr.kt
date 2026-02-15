package com.example.gridviewcostomlista17

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import kotlinx.android.synthetic.main.item.view.*

class costomadabterr(context: Context, private val img:ArrayList<out Int>,private val objects: ArrayList<out String>) :
    ArrayAdapter<String>(context, R.layout.item, objects) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var l:LayoutInflater=LayoutInflater.from(context)
        var costomview:View=l.inflate(R.layout.item , parent,false)
        costomview.textView.text=objects[position]
        costomview.imageView.setImageResource(img[position])
        costomview.delet1.setOnClickListener {
            img.removeAt(position)
            objects.removeAt(position)
            notifyDataSetInvalidated()

        }

        return costomview
    }
}