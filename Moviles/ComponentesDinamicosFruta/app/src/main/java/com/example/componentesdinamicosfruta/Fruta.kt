package com.example.componentesdinamicosfruta

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.fragment.app.Fragment
import com.example.componentesdinamicosfruta.R

class Fruta : Fragment() {
    private lateinit var img: ImageView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        img = ImageView(requireContext())
        img.setImageResource(R.drawable.frutas)
        img.scaleType = ImageView.ScaleType.FIT_CENTER

        return img
    }
    fun cambiar(@DrawableRes nuevaImg: Int){
        img.setImageResource(nuevaImg)
    }
}