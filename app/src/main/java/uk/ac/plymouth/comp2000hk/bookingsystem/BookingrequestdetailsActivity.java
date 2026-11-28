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

public class BookingrequestdetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_bookingrequestdetails);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button approvebtn = findViewById(R.id.approvebtn);
        //EditText inText = findViewById(R.id.editTextText);

        approvebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//                goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(BookingrequestdetailsActivity.this, ApprovebookingActivity.class);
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
        Button rejectbtn = findViewById(R.id.rejectbtn);
        //EditText inText = findViewById(R.id.editTextText);

        rejectbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Explicit Intent
//                goToSecondActivity();

                //String text = inText.getText().toString();

                // intent is a messaging object (exchange data)
                //                             current activity               next activity
                Intent intent = new Intent(BookingrequestdetailsActivity.this, RejectbookingActivity.class);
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
                Intent intent = new Intent(BookingrequestdetailsActivity.this, DashboardActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);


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
                Intent intent = new Intent(BookingrequestdetailsActivity.this, ProfileActivity.class);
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
                Intent intent = new Intent(BookingrequestdetailsActivity.this, AllbookingsActivity.class);
                //               key          value
                //intent.putExtra("text", text);
                intent.putExtra("fruit", "Apple");
                intent.putExtra("number", 3.14);
                startActivity(intent);
            }

        });
    }

}