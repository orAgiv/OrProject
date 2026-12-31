package com.ori.orproject.screens;

import static android.widget.Toast.LENGTH_LONG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ori.orproject.Model.User;
import com.ori.orproject.R;
import com.ori.orproject.services.DatabaseService;

public class RegisterActivity extends AppCompatActivity implements View.OnClickListener {

    EditText et_username,et_email,et_pass;
    String username,email,pass;
    Button btn_confirm, btnRegister;
    User user1;

    DatabaseService databaseService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        databaseService=DatabaseService.getInstance();

        et_email =findViewById(R.id.et_email);


        et_username =findViewById(R.id.et_username);
        et_pass =findViewById(R.id.et_pass);
        btn_confirm=findViewById(R.id.btn_confirm);
        btnRegister=findViewById(R.id.btnRegister);


        btnRegister.setOnClickListener(this);
        btn_confirm.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {

        if(v== btn_confirm){
            username=et_username.getText().toString();
            email=et_email.getText().toString();
            pass=et_pass.getText().toString();
            boolean isValidUser = true;
            if(!username.isEmpty()&&!email.isEmpty()&&!pass.isEmpty()){

            }else{
                Toast.makeText(this,"you didn't fill all the fields", LENGTH_LONG).show();
                isValidUser = false;
            }

            //בדיקת האימיל
            String emailTemp =email;
           /* String emailTemp2 ="";
            boolean isValidEmail =false;
            while(emailTemp.length()>0&&!isValidEmail){
                for(int i=1;i<emailTemp.length();i++){
                    emailTemp2 += emailTemp.charAt(i);;
                }
                emailTemp=emailTemp2;
                emailTemp2 ="";
                if(emailTemp.equals("@gmail.com")){
                    isValidEmail = true;
                }
            }
            if(!isValidEmail){
                Toast.makeText(this,"not a real email",Toast.LENGTH_LONG).show();
                isValidUser = false;
            }*/
            if (!email.endsWith("@gmail.com")){
                Toast.makeText(this,"not a real email", LENGTH_LONG).show();
            }


            //בדיקת אורך השם
            if(!(username.length()>2)) {
                Toast.makeText(this, "name is too short", LENGTH_LONG).show();
                isValidUser = false;
            }

            //יצירת המשתמש
            if(isValidUser){
                String password = pass;
                user1=new User("..................",username,email,password);

                databaseService.createNewUser(user1, new DatabaseService.DatabaseCallback<String>() {
                    @Override
                    public void onCompleted(String id) {

                        Intent intent1 = new Intent(RegisterActivity.this, MainActivity.class);
                        intent1.putExtra("user",user1.toString());
                        startActivity(intent1);

                    }

                    @Override
                    public void onFailed(Exception e) {
                        Log.d("Creat new user",e.toString());
                        Toast.makeText(RegisterActivity.this,e+"Action faild",LENGTH_LONG);
                    }
                });


            }

        }

        if(v== btnRegister){
            Intent intent2 = new Intent(this, LogInActivity.class);

            startActivity(intent2);
        }



    }

}