package com.ori.orproject.screens;

import android.content.Intent;
import android.os.Bundle;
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

public class Register extends AppCompatActivity implements View.OnClickListener {

    EditText et_username,et_email,et_pass;
    String username,email,pass;
    Button btn_confirm;
    User user1;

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
        et_email =findViewById(R.id.et_email);


        et_username =findViewById(R.id.et_username);
        et_pass =findViewById(R.id.et_pass);
        btn_confirm=findViewById(R.id.btn_confirm);


        btn_confirm.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {

        username=et_username.getText().toString();
        email=et_email.getText().toString();
        pass=et_pass.getText().toString();
        boolean isValidUser = true;
        if(!username.isEmpty()&&!email.isEmpty()&&!pass.isEmpty()){

        }else{
            Toast.makeText(this,"you didn't fill all the fields",Toast.LENGTH_LONG).show();
            isValidUser = false;
        }

        //בדיקת האימיל
        String emailTemp =email;
        String emailTemp2 ="";
        boolean bool =false;
        while(emailTemp.length()>0&&!bool){
            for(int i=1;i<emailTemp.length();i++){
                emailTemp2 += emailTemp.charAt(i);;
            }
            emailTemp=emailTemp2;
            emailTemp2 ="";
            if(emailTemp.equals("@gmail.com")){
                bool = true;
            }
        }
        if(!bool){
            Toast.makeText(this,"not a real email",Toast.LENGTH_LONG).show();
            isValidUser = false;
        }


        //בדיקת אורך השם
        if(!(username.length()>2)) {
            Toast.makeText(this, "name is too short", Toast.LENGTH_LONG).show();
            isValidUser = false;
        }


        if(isValidUser){
            String password = pass;
            user1=new User("...................................................................................",username,email,password);
            Intent intent1 = new Intent(this, MainActivity.class);
            intent1.putExtra("user",user1.toString());
            startActivity(intent1);
        }



    }

}