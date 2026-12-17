package com.ori.orproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ori.orproject.Model.User;

public class LogInActivity extends AppCompatActivity implements View.OnClickListener {
    EditText et_username,et_email,et_pass;
    String username,email,pass;
    Button btn_confirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_log_in);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_email =findViewById(R.id.et_email);


        et_username =findViewById(R.id.et_username);
        et_pass =findViewById(R.id.et_pass);
        btn_confirm=findViewById(R.id.btn_confirm);

        btn_confirm.setOnClickListener(this);

    }



    @Override
    public void onClick(View v) {
        username = et_username.getText().toString();
        email = et_email.getText().toString();
        pass = et_pass.getText().toString();

        /*

        for(int i=0; i < רשימת המשתמשים; i++)
        {
            User user = משתמש מהרשימה;
            if(user.getPassword().equals(pass)&&
                user.getUsername().equals(username)&&
                user.getEmail().equals(email))
            {

            }
        }







         */

    }
}