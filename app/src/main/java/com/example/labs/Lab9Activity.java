package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class Lab9Activity extends LogActivity {
String status="";
ActivityResultLauncher<Intent> cart=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),r->{if(r.getResultCode()==RESULT_OK){status="Замовлення прийнято";((TextView)findViewById(R.id.st)).setText(status);}});
@Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);b.putString("st",status);log("onSaveInstanceState");}
@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.lab9);
((EditText)findViewById(R.id.name)).setHint("Ваше ім'я");if(s!=null){status=s.getString("st","");((TextView)findViewById(R.id.st)).setText(status);}
findViewById(R.id.go).setOnClickListener(v->{String o="";int sum=0,i=0;int[] ids={R.id.c1,R.id.c2,R.id.c3},p={45,80,25};
 for(int id:ids){CheckBox c=findViewById(id);if(c.isChecked()){o+=c.getText()+"\n";sum+=p[i];}i++;}
 if(sum==0){Toast.makeText(this,"Оберіть товар",Toast.LENGTH_SHORT).show();return;}
 cart.launch(new Intent(this,CartActivity.class).putExtra("o",((EditText)findViewById(R.id.name)).getText()+"\n"+o+"Разом: "+sum+" грн"));});
}
}
