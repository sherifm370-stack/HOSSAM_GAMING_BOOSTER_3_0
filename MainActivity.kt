package com.hossam.booster
import android.app.*
import android.content.*
import android.content.pm.ResolveInfo
import android.net.Uri
import android.os.*
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity:Activity(){
 private val apps= mutableListOf<ResolveInfo>(); private var chosen:String?=null
 override fun onCreate(b:Bundle?){super.onCreate(b); val root=LinearLayout(this).apply{orientation=1;setPadding(22,30,22,20);setBackgroundColor(0xFF071525.toInt())}
 fun txt(s:String,size:Float,color:Int=Color.WHITE)=TextView(this).apply{text=s;textSize=size;setTextColor(color);setPadding(4,12,4,8)}
 root.addView(txt("HOSSAM GAMING BOOSTER",23f,0xFF36D8FF.toInt()))
 root.addView(txt("GAME CENTER",14f,0xFFB8D8EA.toInt()))
 val spin=Spinner(this); val q=Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
 @Suppress("DEPRECATION") val found=packageManager.queryIntentActivities(q,0).filter{it.activityInfo.packageName!=packageName}.sortedBy{it.loadLabel(packageManager).toString()}
 apps.addAll(found); spin.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,found.map{it.loadLabel(packageManager).toString()}); spin.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{override fun onNothingSelected(p:AdapterView<*>?){chosen=null};override fun onItemSelected(p:AdapterView<*>?,v:android.view.View?,i:Int,id:Long){chosen=apps.getOrNull(i)?.activityInfo?.packageName}}
 root.addView(spin)
 fun button(s:String,act:()->Unit){root.addView(Button(this).apply{text=s;isAllCaps=false;setOnClickListener{act()}})}
 button("▶ تشغيل اللعبة المختارة"){chosen?.let{packageManager.getLaunchIntentForPackage(it)?.let{startActivity(it)}}?:Toast.makeText(this,"اختار لعبة أولاً",0).show()}
 root.addView(txt("SENSITIVITY  X / Y",18f,0xFF36D8FF.toInt()))
 fun slider(label:String){val t=txt("$label : 100",15f);val seek=SeekBar(this).apply{max=199;progress=99;setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener{override fun onProgressChanged(s:SeekBar?,v:Int,u:Boolean){t.text="$label : ${v+1}"};override fun onStartTrackingTouch(s:SeekBar?){};override fun onStopTrackingTouch(s:SeekBar?){}})};root.addView(t);root.addView(seek)}
 slider("X أفقي");slider("Y رأسي")
 root.addView(txt("تنبيه: منزلقات X/Y تتحكم في قيم اللوحة فقط ولا تغيّر لمس التطبيقات أو الألعاب الأخرى.",12f,0xFFB8D8EA.toInt()))
 button("تفعيل الظهور فوق التطبيقات"){if(Build.VERSION.SDK_INT>=23&&!Settings.canDrawOverlays(this))startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:$packageName")))}
 button("تشغيل زر H العائم"){if(Build.VERSION.SDK_INT>=23&&!Settings.canDrawOverlays(this)){startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:$packageName")))}else{val i=Intent(this,BoosterService::class.java);if(Build.VERSION.SDK_INT>=26)startForegroundService(i) else startService(i)}}
 setContentView(ScrollView(this).apply{addView(root)})
 }
}