package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab8Activity extends AppCompatActivity {
@Override public boolean onCreateOptionsMenu(Menu m){getMenuInflater().inflate(R.menu.m,m);return true;}
@Override public boolean onOptionsItemSelected(MenuItem i){TextView t=findViewById(R.id.t);
 if(i.getItemId()==R.id.apple)t.setText("Обрано: Яблука");
 else if(i.getItemId()==R.id.del)new AlertDialog.Builder(this).setTitle("Підтвердження").setMessage("Видалити дані?").setPositiveButton("Так",(d,w)->t.setText("Дані видалено")).setNegativeButton("Ні",null).show();
 return super.onOptionsItemSelected(i);}
@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab8);

}
}
