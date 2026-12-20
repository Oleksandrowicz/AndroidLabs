package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab4Activity extends AppCompatActivity {
int count,score,x; boolean right;
TextView t(int id){return findViewById(id);}
void next(){x=1+(int)(Math.random()*10);right=Math.random()<0.5;t(R.id.q).setText("2 * "+x+" = ?");t(R.id.a).setText(String.valueOf(right?2*x:2*x+1+(int)(Math.random()*3)));}
void answer(boolean yes){
 if(t(R.id.name).length()==0){t(R.id.name).setError("Введіть ім'я");return;}
 if(yes==right)score++;
 if(++count<10){next();return;}
 t(R.id.res).setText(t(R.id.name).getText()+": оцінка "+score+" з 10");count=score=0;next();}
@Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);b.putIntArray("v",new int[]{count,score});}
@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab4);
((EditText)findViewById(R.id.name)).setHint("Ваше ім'я");if(s!=null){count=s.getIntArray("v")[0];score=s.getIntArray("v")[1];}
next();findViewById(R.id.yes).setOnClickListener(v->answer(true));findViewById(R.id.no).setOnClickListener(v->answer(false));
}
}
