package uk.ac.plymouth.comp2000hk.bookingsystem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SigninActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_signin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btn = findViewById(R.id.btn);
        EditText inText = findViewById(R.id.editTextText);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//                goToSecondActivity();

                String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(SigninActivity.this, DashboardActivity.class);
                //               key          value
                intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);


            }
        });
        // 2- Implicit Intents
        Button btn2 = findViewById(R.id.openBrowser);
        btn2.setVisibility(View.VISIBLE);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                gotolink();
            }
        });

    }
    public void gotolink(){
        Intent intent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.okta.com/user/password"));
        startActivity(intent);
    }

    public void goToSecondActivity(){
        Intent intent = new Intent(SigninActivity.this, DashboardActivity.class );
        startActivity(intent);
    }
}