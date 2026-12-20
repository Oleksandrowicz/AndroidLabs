package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab7Activity extends AppCompatActivity {

@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab7);
String[] d={"Програмування","Бази даних","Мобільна розробка","Алгоритми","Комп'ютерні мережі"};
ListView l=findViewById(R.id.list);l.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,d));l.getLayoutParams().height=(int)(300*getResources().getDisplayMetrics().density);
LinearLayout root=findViewById(R.id.root);CheckBox[] c=new CheckBox[3];String[] n={"Жирний","Курсив","Підкреслений"};
for(int i=0;i<3;i++){c[i]=new CheckBox(this);c[i].setText(n[i]);root.addView(c[i]);}
l.setOnItemClickListener((p,view,pos,id)->{TextView t=(TextView)view;
 t.setTypeface(Typeface.DEFAULT,(c[0].isChecked()?1:0)|(c[1].isChecked()?2:0));t.setPaintFlags(c[2].isChecked()?t.getPaintFlags()|Paint.UNDERLINE_TEXT_FLAG:t.getPaintFlags()&~Paint.UNDERLINE_TEXT_FLAG);
 Snackbar.make(root,d[pos],Snackbar.LENGTH_LONG).setAction("Очистити",v->{for(CheckBox k:c)k.setChecked(false);t.setTypeface(Typeface.DEFAULT);t.setPaintFlags(t.getPaintFlags()&~Paint.UNDERLINE_TEXT_FLAG);}).show();});
}
}
