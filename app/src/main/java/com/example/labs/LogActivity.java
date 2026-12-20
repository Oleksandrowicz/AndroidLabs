package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class LogActivity extends AppCompatActivity{
void log(String m){Log.d("LIFECYCLE",getClass().getSimpleName()+" "+m);}
@Override protected void onStart(){super.onStart();log("onStart");}
@Override protected void onResume(){super.onResume();log("onResume");}
@Override protected void onPause(){super.onPause();log("onPause");}
@Override protected void onStop(){super.onStop();log("onStop");}
@Override protected void onRestart(){super.onRestart();log("onRestart");}
@Override protected void onDestroy(){super.onDestroy();log("onDestroy");}
@Override protected void onCreate(Bundle s){super.onCreate(s);log("onCreate");}
}
