package com.example.labs;
import android.os.*; import android.widget.*; import android.view.*; import android.content.Intent;
import android.graphics.*; import android.util.Log;
import androidx.appcompat.app.*; import androidx.activity.result.*; import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.material.snackbar.Snackbar;
public class CartActivity extends LogActivity {

@Override protected void onCreate(Bundle s){super.onCreate(s);setContentView(R.layout.cart);
((TextView)findViewById(R.id.t)).setText(getIntent().getStringExtra("o"));
findViewById(R.id.ok).setOnClickListener(v->{setResult(RESULT_OK);finish();});
}
}
