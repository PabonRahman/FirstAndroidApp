package com.pabon.myfirstapplication;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin, btnChoiceColor;
    FloatingActionButton fab;
    TextView tvSignup;  // Add this for "Go to Signup"

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnChoiceColor = findViewById(R.id.btnChoiceColor);
        fab = findViewById(R.id.fab);
        tvSignup = findViewById(R.id.tvSignup); // Make sure you add this in layout

        // Go to SignupActivity
        tvSignup.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Redirecting to Signup", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, SignupActivity.class);
            startActivity(intent);
        });

        // Login Button Click
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else if (username.equals("main") && password.equals("123")) {
                Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
            } else {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Delete Item")
                        .setMessage("Are you sure you want to delete this?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) ->
                                Toast.makeText(MainActivity.this, "Deleted", Toast.LENGTH_SHORT).show())
                        .setNegativeButton("No", null)
                        .show();
            }

            Snackbar.make(findViewById(android.R.id.content), "Message deleted", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", v1 ->
                            Toast.makeText(MainActivity.this, "Action undone", Toast.LENGTH_SHORT).show())
                    .show();
        });

        // Choose Color Button Click
        btnChoiceColor.setOnClickListener(v -> {
            int[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.CYAN, Color.MAGENTA};
            int randomColor = colors[new Random().nextInt(colors.length)];
            findViewById(R.id.main).setBackgroundColor(randomColor);
        });

        // FloatingActionButton Click
        fab.setOnClickListener(v ->
                Snackbar.make(v, "FAB clicked!", Snackbar.LENGTH_SHORT).show()
        );

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
