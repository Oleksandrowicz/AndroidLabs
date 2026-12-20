package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab5Activity extends AppCompatActivity {
EditText e; CheckBox[] c=new CheckBox[15];
void apply(){
 int st=(c[0].isChecked()?1:0)|(c[1].isChecked()?2:0);e.setTypeface(c[9].isChecked()?Typeface.SERIF:c[10].isChecked()?Typeface.MONOSPACE:Typeface.DEFAULT,st);
 e.setPaintFlags(Paint.ANTI_ALIAS_FLAG|(c[2].isChecked()?Paint.UNDERLINE_TEXT_FLAG:0)|(c[3].isChecked()?Paint.STRIKE_THRU_TEXT_FLAG:0));
 e.setTextColor(c[4].isChecked()?Color.RED:c[5].isChecked()?Color.BLUE:Color.GRAY);
 e.setTextSize(c[6].isChecked()?28:18);e.setBackgroundColor(c[7].isChecked()?Color.YELLOW:Color.TRANSPARENT);
 e.setAllCaps(c[8].isChecked());e.setGravity(c[11].isChecked()?Gravity.CENTER:Gravity.START);
 e.setLetterSpacing(c[12].isChecked()?0.2f:0);e.setAlpha(c[13].isChecked()?0.5f:1);
 if(c[14].isChecked())e.setShadowLayer(4,3,3,Color.DKGRAY);else e.setShadowLayer(0,0,0,0);}
@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab5);
e=findViewById(R.id.e);e.setHint("Прізвище Ім'я По батькові");
String[] n={"Жирний","Курсив","Підкреслений","Закреслений","Червоний","Синій","Великий","Жовтий фон","ВЕЛИКІ ЛІТЕРИ","Serif","Monospace","По центру","Розрядка","Прозорість","Тінь"};
LinearLayout root=findViewById(R.id.root);
for(int i=0;i<15;i++){c[i]=new CheckBox(this);c[i].setText(n[i]);root.addView(c[i]);
 c[i].setOnCheckedChangeListener((b,on)->{apply();if(b.isPressed())Snackbar.make(root,"Стиль змінено",Snackbar.LENGTH_LONG).setAction("Скинути",v->{for(CheckBox k:c)k.setChecked(false);}).show();});}
((Switch)findViewById(R.id.sw)).setOnCheckedChangeListener((b,on)->e.setEnabled(!on));apply();
}
}
