package com.example.gridviewcostomlista17

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.item.*

class MainActivity : AppCompatActivity() {
    var namecity=ArrayList<String>()
    val img = ArrayList<Int>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        adafa.setOnClickListener {
            val nameneww = textnew.text.toString()
            namecity.add(nameneww)

            when(nameneww){
                "جنين" -> img.add(R.drawable.jenin)
                "نابلس" -> img.add(R.drawable.nablus)
                "طولكرم" -> img.add(R.drawable.tolkarm)
                "اريحا" -> img.add(R.drawable.areha)
                "غزة" -> img.add(R.drawable.gzaa)
                "خليل" -> img.add(R.drawable.klel)
                "قلقيلية" -> img.add(R.drawable.klelya)
                "قدس" -> img.add(R.drawable.qds)
                "رام الله" -> img.add(R.drawable.ram)
                "سلفيت" -> img.add(R.drawable.slfet)
                "طوباس" -> img.add(R.drawable.topas)
                "بيت لحم" -> img.add(R.drawable.bet)
                else -> img.add(R.drawable.nophoto)
            }

            updAdp()

        }



        remov.setOnClickListener {
            namecity.removeLast()
            img.removeLast()
            updAdp()
        }


        grid.setOnItemClickListener { adapterView, view, i, l ->
            var z=adapterView.getItemAtPosition(i)
            var intent=Intent(this,MainActivity2::class.java)
            intent.putExtra("massns",z.toString())
            intent.putExtra("massimg",img[i].toString())
            startActivity(intent)

        }
    }
    fun updAdp(){
        val a=costomadabterr(this,img,namecity)
        grid.adapter=a
        textnew.text.clear()
    }
}