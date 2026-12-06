package com.hossam.booster
import android.app.*
import android.content.*
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.os.*
import android.view.*
import android.widget.*

class BoosterService:Service(){
 private lateinit var wm:WindowManager;private var bubble:TextView?=null;private var panel:LinearLayout?=null;private val ch="booster"
 override fun onCreate(){super.onCreate();if(Build.VERSION.SDK_INT>=26){val nm=getSystemService(NotificationManager::class.java);nm.createNotificationChannel(NotificationChannel(ch,"Booster",NotificationManager.IMPORTANCE_LOW))}
 val n=if(Build.VERSION.SDK_INT>=26)Notification.Builder(this,ch).setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("HOSSAM GAMING BOOSTER").setContentText("زر H يعمل").build() else @Suppress("DEPRECATION") Notification.Builder(this).setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("Booster").build()
 startForeground(7,n);wm=getSystemService(WINDOW_SERVICE) as WindowManager;showBubble()}
 private fun lp(w:Int,h:Int)=WindowManager.LayoutParams(w,h,if(Build.VERSION.SDK_INT>=26)WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT).apply{gravity=Gravity.TOP or Gravity.START;x=25;y=220}
 private fun showBubble(){val b=TextView(this).apply{text="H";textSize=25f;gravity=Gravity.CENTER;setTextColor(Color.WHITE);background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(0xFF00D9FF.toInt(),0xFF5147FF.toInt())).apply{shape=1;setStroke(3,Color.WHITE)}}
 val p=lp(62,62);var x=0;var y=0;var dx=0f;var dy=0f;var moved=false
 b.setOnTouchListener{_,e->when(e.action){0->{x=p.x;y=p.y;dx=e.rawX;dy=e.rawY;moved=false;true};2->{val a=(e.rawX-dx).toInt();val c=(e.rawY-dy).toInt();if(kotlin.math.abs(a)>5||kotlin.math.abs(c)>5)moved=true;p.x=x+a;p.y=y+c;wm.updateViewLayout(b,p);true};1->{if(!moved)toggle();true};else->false}}
 wm.addView(b,p);bubble=b}
 private fun toggle(){if(panel!=null){try{wm.removeView(panel)}catch(_:Exception){};panel=null;return}
 val box=LinearLayout(this).apply{orientation=1;setPadding(16,14,16,14);background=GradientDrawable().apply{setColor(0xEE071A2C.toInt());cornerRadius=24f;setStroke(2,0xFF35D8FF.toInt())}}
 box.addView(TextView(this).apply{text="HOSSAM GAMING";textSize=18f;gravity=Gravity.CENTER;setTextColor(0xFF35D8FF.toInt())})
 fun slider(n:String){val t=TextView(this).apply{text="$n : 100";setTextColor(Color.WHITE)};val s=SeekBar(this).apply{max=199;progress=99;setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener{override fun onProgressChanged(b:SeekBar?,v:Int,u:Boolean){t.text="$n : ${v+1}"};override fun onStartTrackingTouch(b:SeekBar?){};override fun onStopTrackingTouch(b:SeekBar?){}})};box.addView(t);box.addView(s)}
 slider("X أفقي");slider("Y رأسي")
 box.addView(TextView(this).apply{text="فتح لوحة الألعاب";gravity=Gravity.CENTER;setTextColor(Color.WHITE);setPadding(8,16,8,8);setOnClickListener{startActivity(Intent(this@BoosterService,MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))}})
 box.addView(TextView(this).apply{text="إغلاق";gravity=Gravity.CENTER;setTextColor(0xFFFFAAAA.toInt());setPadding(8,10,8,8);setOnClickListener{toggle()}})
 val p=lp(270,-2).apply{x=70;y=280};wm.addView(box,p);panel=box}
 override fun onDestroy(){try{bubble?.let{wm.removeView(it)};panel?.let{wm.removeView(it)}}catch(_:Exception){};super.onDestroy()}
 override fun onBind(i:Intent?):IBinder?=null
}