package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class MainActivity extends AppCompatActivity {

@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.main);
Class<?>[] c={Lab2aActivity.class,Lab2bActivity.class,Lab3aActivity.class,Lab3bActivity.class,Lab4Activity.class,Lab5Activity.class,Lab6Activity.class,Lab7Activity.class,Lab8Activity.class,Lab9Activity.class};
int[] id={R.id.m0,R.id.m1,R.id.m2,R.id.m3,R.id.m4,R.id.m5,R.id.m6,R.id.m7,R.id.m8,R.id.m9};
for(int i=0;i<c.length;i++){Class<?> k=c[i];findViewById(id[i]).setOnClickListener(v->startActivity(new Intent(this,k)));}
}
}
