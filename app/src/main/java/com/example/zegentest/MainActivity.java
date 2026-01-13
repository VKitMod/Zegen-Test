package com.example.zegentest;

import android.app.DownloadManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONException;
import org.json.JSONObject;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import android.content.Intent;

import java.util.ArrayList;

import models.User;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    EditText searchInput;
    ArrayList<User> userList = new ArrayList<>();
    ArrayList<User> filteredList = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView = findViewById(R.id.listView);
        searchInput = findViewById(R.id.searchInput);

        fetchUsers();
        setupSearch();
        setupClick();
    }

    private void fetchUsers(){
        RequestQueue queue = Volley.newRequestQueue(this);
        String url = "https://jsonplaceholder.typicode.com/users";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    userList.clear();
                    filteredList.clear();

                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            userList.add(new User(
                                    obj.getString("id"),
                                    obj.getString("name"),
                                    obj.getString("email")
                            ));
                        }

                        filteredList.addAll(userList);
                        updateListView();

                    }catch (JSONException e){
                        showError("Data Error");
                    }
                },
                error -> showError("Failed to load Data")
        );
        queue.add(request);
    }

    private void updateListView(){
        ArrayList<String> names = new ArrayList<>();
        for (User u : filteredList){
            names.add(u.getName());
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                names
        );
        listView.setAdapter(adapter);
    }

    private void setupSearch(){
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filteredList.clear();

                for (User u : userList){
                    if (u.getName().toLowerCase().contains(s.toString().toLowerCase())) {
                        filteredList.add(u);
                    }
                }
                updateListView();
            }
        });
    }

//    private void setupClick(){
//        listView.setOnClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//
//                User selectedUser = filteredList.get(position);
//
//                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
//                intent.putExtra("name", selectedUser.getName());
//                intent.putExtra("email", selectedUser.getEmail());
//
//                startActivity(intent);
//            }
//        });
//    }

    private void setupClick() {
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                User selectedUser = filteredList.get(position);

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("name", selectedUser.getName());
                intent.putExtra("email", selectedUser.getEmail());

                startActivity(intent);
            }
        });
    }


    private void showError(String message){
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }



}