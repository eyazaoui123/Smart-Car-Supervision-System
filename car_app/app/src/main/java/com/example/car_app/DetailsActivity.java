package com.example.car_app;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.car_app.MainActivity;
import com.example.car_app.ProfileActivity;
import com.example.car_app.R;

import org.json.JSONException;
import org.json.JSONObject;

public class DetailsActivity extends AppCompatActivity {

    TextView tv_first_name, tv_last_name, tv_email;
    Button sign_out_btn, retour;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // Hook Text View Objects:
        tv_first_name = findViewById(R.id.first_name);
        tv_last_name = findViewById(R.id.last_name);
        tv_email = findViewById(R.id.email);
        RequestQueue queue = Volley.newRequestQueue(DetailsActivity.this);
        //////
        JSONObject credentials = new JSONObject();
        try {
            credentials.put("email", "email");
            credentials.put("password", "password");
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(DetailsActivity.this, "Error creating JSON object", Toast.LENGTH_LONG).show();
            return;
        }
        // The URL Posting TO:
        String url = "http://192.168.175.196:9080/api/v1/user/users";

        JsonObjectRequest jsonObjectRequest=new JsonObjectRequest(Request.Method.POST, url, new JSONObject(), new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {

                String first_name, last_name, email;
                try {
                    first_name = (String) response.get("first_name");
                    last_name = (String) response.get("last_name");
                    email = (String) response.get("email");

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                tv_first_name.setText(first_name);
                tv_last_name.setText(last_name);
                tv_email.setText(email);
                //pass values to profile activity
                // End Of Try Block.
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                System.out.println(error.getMessage());
                Toast.makeText(DetailsActivity.this, "Login Failed", Toast.LENGTH_LONG).show();
            }
        });// End Of Set Request Object.

        queue.add(jsonObjectRequest);
        sign_out_btn = findViewById(R.id.sign_out_btn);
        retour = findViewById(R.id.retour);
        sign_out_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signUserOut();
            }
        });
        retour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                retourOut();
            }
        });
    }
    public void signUserOut(){

        // Set Text View Profile Values:
        tv_first_name.setText(null);
        tv_last_name.setText(null);
        tv_email.setText(null);

        // Return User Back To Home:
        Intent goToHome = new Intent(DetailsActivity.this, MainActivity.class);
        startActivity(goToHome);
        finish();

    }
    public void retourOut(){

        // Set Text View Profile Values:
        tv_first_name.setText(null);
        tv_last_name.setText(null);
        tv_email.setText(null);

        // Return User Back To Home:
        Intent goToHome1 = new Intent(DetailsActivity.this, ProfileActivity.class);
        startActivity(goToHome1);
        finish();

    }
}