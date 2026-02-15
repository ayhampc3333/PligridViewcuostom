package com.example.gridviewcostomlista17

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main2.*
import kotlinx.android.synthetic.main.item.view.*

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        var mst8bl = intent.extras
        var namenew = mst8bl!!["massns"]
        var imgnew = mst8bl!!["massimg"].toString().toInt()
        var shr7 = arrayOf(
            "جنين صمود - جنين واجهت الاجتياحات المتكررة في مخيمها بصمود بطولي، وتُعد رمزًا للمقاومة.",
            "نابلس صمود - جبل النار، مركز للمواجهات والاحتجاجات، وتاريخها مليء بالتضحيات.",
            "طولكرم صمود - مدينة محاطة بالحواجز، لكنها تواصل الحياة وتُقاوم بصمت يومي.",
            "القدس صمود - العاصمة الروحية، تصمد أمام التهويد والاقتحامات المتكررة للمقدسات.",
            "رام الله صمود - مركز سياسي وثقافي، تحتضن الفعاليات الوطنية وتواجه التحديات اليومية.",
            "بيت لحم صمود - مدينة السلام، تفصلها الجدران لكنها تواصل رسالتها الحضارية.",
            "الخليل صمود - تواجه الاستيطان في قلبها، وتُحاصر مدارسها لكنها تواصل التعليم والمقاومة.",
            "قلقيلية صمود - محاطة بالجدار من ثلاث جهات، لكنها تزرع وتعيش وتُقاوم.",
            "سلفيت صمود - تتعرض لهجمة استيطانية شرسة، لكنها تحافظ على أرضها وتُقاوم التهجير.",
            "أريحا صمود - أقدم مدينة في التاريخ، تصمد رغم الحصار والاقتحامات لمخيماتها.",
            "غزة صمود - رغم الحروب والحصار، تُعيد بناء نفسها وتُقاوم بكل ما تملك.",
            "طوباس صمود - مدينة زراعية تقاوم التهجير وتُعد من رموز الصمود الوطني."
        )
        textView2.text = namenew.toString()
        imageView2.setImageResource(imgnew)
        back.setOnClickListener {
            var intent= Intent(this,MainActivity::class.java)
            startActivity(intent)
        }
        when (namenew) {
            "جنين" -> textView3.text=shr7[0]
            "نابلس" -> textView3.text=shr7[1]
            "طولكرم" -> textView3.text=shr7[2]
            "القدس" -> textView3.text=shr7[3]
            "رام الله" -> textView3.text=shr7[4]
            "بيت لحم" -> textView3.text=shr7[5]
            "الخليل" -> textView3.text=shr7[6]
            "قلقيلية" -> textView3.text=shr7[7]
            "سلفيت" -> textView3.text=shr7[8]
            "اريحا" -> textView3.text=shr7[9]
            "غزة" -> textView3.text=shr7[10]
            "طوباس" -> textView3.text=shr7[11]
            else -> {
                Toast.makeText(this, "لا توجد صورة ولا معلومات  عن هذه مدينة", Toast.LENGTH_LONG).show()
                textView3.text="نأسف على عدم تواجد المعلومات التي تريدها ويرجى ابلاغنا باقرب وقت يا غالي "

            }

        }
    }
}