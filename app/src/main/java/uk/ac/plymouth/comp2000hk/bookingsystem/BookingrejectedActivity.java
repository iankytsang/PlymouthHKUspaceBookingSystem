package uk.ac.plymouth.comp2000hk.bookingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class BookingrejectedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_bookingrejected);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button allrequestsbtn = findViewById(R.id.allrequestsbtn);
        //EditText inText = findViewById(R.id.editTextText);

        allrequestsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//                goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(BookingrejectedActivity.this, AllrequestsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);


            }
        });
        Button homebtn = findViewById(R.id.homebtn);
        //EditText inText = findViewById(R.id.editTextText);

        homebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//                goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(BookingrejectedActivity.this, DashboardActivity.class);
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
                Intent intent = new Intent(BookingrejectedActivity.this, ProfileActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }

        });
        Button allbookingsbtn = findViewById(R.id.allbookingsbtn);
        //EditText inText = findViewById(R.id.editTextText);

        allbookingsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//              // goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(BookingrejectedActivity.this, AllbookingsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }

        });
    }
}