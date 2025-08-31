    package com.example.citycyclerentals;

    import android.content.Intent;
    import android.os.Bundle;
    import android.view.View;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.TextView;
    import android.widget.Toast;
    import androidx.appcompat.app.AppCompatActivity;

    public class UserLoginActivity extends AppCompatActivity {

        EditText userEmail, userPassword;
        Button btnUserLogin, btnSignUp;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_user_login);

            userEmail = findViewById(R.id.userEmail);
            userPassword = findViewById(R.id.userPassword);
            btnUserLogin = findViewById(R.id.btnUserLogin);
            btnSignUp = findViewById(R.id.btnSignUp);

            btnUserLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String email = userEmail.getText().toString();
                    String password = userPassword.getText().toString();

                    if (!email.isEmpty() && !password.isEmpty()) {
                        Toast.makeText(UserLoginActivity.this, "User Login Successful", Toast.LENGTH_SHORT).show();
                        // Redirect to User Dashboard (Replace UserDashboardActivity with actual dashboard activity)
                        Intent intent = new Intent(UserLoginActivity.this, UserDashboardActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(UserLoginActivity.this, "Please enter valid credentials", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            btnSignUp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Redirect to SignUp Activity
                    Intent intent = new Intent(UserLoginActivity.this, UserSignUpActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
