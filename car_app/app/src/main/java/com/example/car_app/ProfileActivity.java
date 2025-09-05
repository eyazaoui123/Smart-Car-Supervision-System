package com.example.car_app;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;


import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Toolbar;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONException;
import org.json.JSONObject;
import java.io.*;




import java.util.HashMap;

public class ProfileActivity extends AppCompatActivity  implements NavigationView.OnNavigationItemSelectedListener {
    private DrawerLayout drawerLayout;
    //public ActionBarDrawerToggle actionBarDrawerToggle;
    TextView tv_ultrason1, tv_ultrason2, tv_fumee;
    Button sign_out_btn, fume_button;
    EditText et_email, et_password;
    RequestQueue queue ;
    final String url = "http://192.168.43.196:9080/api/v1/user/data";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        //  Toolbar toolbar = findViewById(R.id.toolbar); //Ignore red line errors
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawerLayout = findViewById(R.id.my_drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open_nav,
                R.string.close_nav);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment()).commit();
            navigationView.setCheckedItem(R.id.nav_home);
        }
        // drawer layout instance to toggle the menu icon to open
        // drawer and back button to close drawer
        /*drawerLayout = findViewById(R.id.my_drawer_layout);
        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.nav_open, R.string.nav_close);

        // pass the Open and Close toggle for the drawer layout listener
        // to toggle the button
        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();

        // to make the Navigation drawer icon always appear on the action bar
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        } else {
            // Handle the case when the action bar is null
            Log.e("ProfileActivity", "Action Bar is null");
        }*/
        // Hook Text View Objects:
        tv_fumee = findViewById(R.id.fumee);
        tv_ultrason1 = findViewById(R.id.ultrason1);
        tv_ultrason2 = findViewById(R.id.ultrason2);


        // Get Intent Extra Values:
       /* String first_name = getIntent().getStringExtra("first_name");
        String last_name = getIntent().getStringExtra("last_name");*/
        // String email = getIntent().getStringExtra("email");

        // Set Text View Profile Values:
       /* tv_first_name.setText(first_name);
        tv_last_name.setText(last_name);
        tv_email.setText("111");*/
        queue = Volley.newRequestQueue(ProfileActivity.this);
        final Handler handler = new Handler();
        final int delay = 4000; // 1000 milliseconds == 1 second

        handler.postDelayed(new Runnable() {
            public void run() {
                getdata(); // Do your work here
                handler.postDelayed(this, delay);
            }
        }, delay);
        // The URL Posting TO:

        //  tv_email.setText("444");
        //set parameters

        // End Of Set Request Object.






        // Hook Sign Out Button:
        fume_button = findViewById(R.id.fume_button);
        // Hook Sign Out Button:
        sign_out_btn = findViewById(R.id.sign_out_btn);

        // Set On Click Listener:
        sign_out_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signUserOut();
            }
        });
        fume_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ProfileOut();
            }
        });
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "your_channel_id",
                    "Your Channel Name",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }
    // Inside onCreate method or elsewhere appropriate

    private void sendNotification() {
          NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "your_channel_id")
                  .setSmallIcon(R.drawable.nav_home)
                  .setContentTitle("Fumme Alert")
                  .setContentText("Fumme value has passed 1.")
                  .setPriority(NotificationCompat.PRIORITY_DEFAULT);

          NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
          notificationManager.notify(1, builder.build());
      }


    public void getdata(){
        JsonObjectRequest jsonObjectRequest=new JsonObjectRequest(Request.Method.POST, url, new JSONObject(), new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                String fumee= null;
                String ultrason1,ultrason2;
                try {
                    fumee = (String) response.get("fumee");
                    ultrason1 = (String) response.get("ultrason1");
                    ultrason2 = (String) response.get("ultrason2");


                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                int intValue = Integer.parseInt(fumee);
                if (intValue > 1) {
                    // Appeler le service de notification avec la valeur de "fumée"
                   sendNotification();

                    /*onStop();*/
                    fumee = "il ya fumee !!!!!";
                } else {
                    fumee = "pas de fumee";
                }
                tv_fumee.setText(fumee);
                tv_ultrason1.setText(ultrason1+"cm");
                tv_ultrason2.setText(ultrason2+"cm");

                // refresh


                //pass values to profile activity
                // End Of Try Block.

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                System.out.println(error.getMessage());
                Toast.makeText(ProfileActivity.this, "Login Failed", Toast.LENGTH_LONG).show();
            }
        });
        queue.add(jsonObjectRequest);
    }


    /*@Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }*/
    public void signUserOut(){

        // Set Text View Profile Values:
        tv_fumee.setText(null);
        tv_ultrason2.setText(null);
        tv_ultrason2.setText(null);

        // Return User Back To Home:
        Intent goToHome = new Intent(ProfileActivity.this, MainActivity.class);
        startActivity(goToHome);
        finish();

    }
    /*public void authenticateUser(){


        // Instantiate The Request Queue:
        RequestQueue queue_1 = Volley.newRequestQueue(ProfileActivity.this);
        // The URL Posting TO:
        String url_1 = "http://192.168.56.1:9080/api/v1/user/login";

        // Set Parameters:
        HashMap<String, String> params = new HashMap<String, String>();
        params.put("email", et_email.getText().toString());
        params.put("password", et_password.getText().toString());

        // Set Request Object:
        JsonObjectRequest jsonObjectRequest_1 = new JsonObjectRequest(Request.Method.POST, url_1, new JSONObject(params),
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // Get Values From Response Object:
                            String first_name = (String) response.get("first_name");
                            String last_name = (String) response.get("last_name");
                            String email = (String) response.get("email");

                            // Set Intent Actions:
                            Intent goToProfile = new Intent(ProfileActivity.this, DetailsActivity.class);
                            // Pass Values To Profile Activity:
                            goToProfile.putExtra("first_name", first_name);
                            goToProfile.putExtra("last_name", last_name);
                            goToProfile.putExtra("email", email);
                            // Start Activity:
                            startActivity(goToProfile);
                            finish();
                        }catch (JSONException e){
                            e.printStackTrace();
                            System.out.println(e.getMessage());
                        }
                        // End Of Try Block.
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                System.out.println(error.getMessage());
                Toast.makeText(ProfileActivity.this, "Login Failed", Toast.LENGTH_LONG).show();
            }
        });// End Of Set Request Object.

        queue_1.add(jsonObjectRequest_1);

    }*/
    public void ProfileOut()
    {
        Intent goToProfile = new Intent(ProfileActivity.this, ProfileActivity.class);
        startActivity(goToProfile);
        finish();
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.nav_home:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment()).commit();
                break;
            case R.id.nav_settings:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new SettingsFragment()).commit();
                break;
            case R.id.nav_share:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new ShareFragment()).commit();
                break;
            case R.id.nav_about:
                    /*getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new AboutFragment()).commit();
                    Intent intent = new Intent(this, DetailsActivity.class);
                    startActivity(intent);
                    finish();*/
                // Crée une intention pour démarrer DetailsActivity
                Intent intent = new Intent(this, DetailsActivity.class);

                // Démarrer l'activité DetailsActivity
                startActivity(intent);

                // Facultatif : ajoutez cette ligne si vous souhaitez fermer la navigation drawer après la sélection
                drawerLayout.closeDrawer(GravityCompat.START);

                // Facultatif : ajoutez cette ligne si vous souhaitez terminer l'activité actuelle
                finish();
                break;
            case R.id.nav_logout:
                Toast.makeText(this, "Logout!", Toast.LENGTH_SHORT).show();
                Intent intent1 = new Intent(this, SignInActivity.class);
                startActivity(intent1);
                finish();
                break;
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}