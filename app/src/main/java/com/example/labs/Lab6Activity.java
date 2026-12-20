package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab6Activity extends AppCompatActivity {

@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab6);
TextView log=findViewById(R.id.log);
findViewById(R.id.go).setOnClickListener(v->{log.setText("");for(int i=1;i<=3;i++){int k=i;new Handler(Looper.getMainLooper()).postDelayed(()->
 Snackbar.make(v,"SnackBar №"+k,Snackbar.LENGTH_LONG).addCallback(new Snackbar.Callback(){@Override public void onDismissed(Snackbar b,int ev){
 log.append("№"+k+(ev==DISMISS_EVENT_CONSECUTIVE?" замінений наступним\n":" закритий\n"));}}).show(),(k-1)*1000L);}});
}
}
