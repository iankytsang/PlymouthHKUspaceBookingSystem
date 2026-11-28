package uk.ac.plymouth.comp2000hk.bookingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button profilebtn = findViewById(R.id.profilebtn);
        //EditText inText = findViewById(R.id.editTextText);

        profilebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//              // goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }

        });
        // Get the TextView from the layout
        TextView textView = findViewById(R.id.textView2);

        // Get the value from the Intent
        Bundle extras = getIntent().getExtras();

        // Set the value of the TextView
        if (extras != null) {
            String value = extras.getString("text");
            String fruit = extras.getString("fruit");
            float number = extras.getFloat("number");
            textView.setText("Welcome, " + value);
        }
        Button allroomsbtn = findViewById(R.id.allroomsbtn);
        allroomsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, AllroomsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }
        });
        Button bkbtn = findViewById(R.id.bkbtn);
        bkbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        Button allrequestsbtn = findViewById(R.id.allrequestsbtn);
        allrequestsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, AllrequestsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }
        });
        Button allbookingsbtn = findViewById(R.id.allbookingsbtn);
        allbookingsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, AllbookingsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }
        });
        Button overviewbtn = findViewById(R.id.overviewbtn);
        //EditText inText = findViewById(R.id.editTextText);

        overviewbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//                goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(DashboardActivity.this, StatusoverviewActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);


            }
        });
        Button allroomsbtn2 = findViewById(R.id.allroomsbtn2);
        allroomsbtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, AllroomsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }
        });
        Button allbookingsbtn2 = findViewById(R.id.allbookingsbtn2);
        //EditText inText = findViewById(R.id.editTextText);

        allbookingsbtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//              // goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(DashboardActivity.this, AllbookingsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }

        });
    }
}