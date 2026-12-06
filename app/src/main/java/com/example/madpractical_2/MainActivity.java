package com.example.madpractical_2;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextInputLayout emailLayout =
                findViewById(R.id.emailLayout);

        TextInputLayout passwordLayout =
                findViewById(R.id.passwordLayout);

        TextInputEditText emailEditText =
                findViewById(R.id.emailEditText);

        TextInputEditText passwordEditText =
                findViewById(R.id.passwordEditText);

        MaterialButton loginButton =
                findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {

            String email = emailEditText.getText() != null
                    ? emailEditText.getText().toString().trim() : "";

            String password = passwordEditText.getText() != null
                    ? passwordEditText.getText().toString() : "";

            emailLayout.setError(null);
            passwordLayout.setError(null);

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailLayout.setError("Enter a valid email");
            }
            else if (password.isEmpty()) {
                passwordLayout.setError("Enter your password");
            }
            else {
                Toast.makeText(this,
                        "Login Successful",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
