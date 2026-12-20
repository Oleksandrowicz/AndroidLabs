package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab3bActivity extends AppCompatActivity {

@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab3b);
for(int i=1;i<=42;i++){int num=i;findViewById(getResources().getIdentifier("b"+i,"id",getPackageName())).setOnClickListener(v->Toast.makeText(this,"Елемент "+num,Toast.LENGTH_SHORT).show());}
}
}
