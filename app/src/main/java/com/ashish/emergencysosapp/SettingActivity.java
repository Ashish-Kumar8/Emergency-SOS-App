package com.ashish.emergencysosapp;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class SettingActivity extends AppCompatActivity {

    EditText editContact;
    Button btnAdd;
    ListView listContacts;
    ArrayAdapter<String> adapter;
    ArrayList<String> contacts;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        editContact = findViewById(R.id.editContact);
        btnAdd = findViewById(R.id.btnAdd);
        listContacts = findViewById(R.id.listContacts);

        prefs = getSharedPreferences("SOSApp", MODE_PRIVATE);
        contacts = new ArrayList<>(prefs.getStringSet("contacts", new HashSet<>()));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contacts);
        listContacts.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String number = editContact.getText().toString().trim();
            if (!number.isEmpty() && !contacts.contains(number)) {
                contacts.add(number);
                saveContacts();
                adapter.notifyDataSetChanged();
                editContact.setText("");
            } else {
                Toast.makeText(this, "Invalid or duplicate number", Toast.LENGTH_SHORT).show();
            }
        });

        listContacts.setOnItemLongClickListener((parent, view, position, id) -> {
            String number = contacts.get(position);
            contacts.remove(number);
            saveContacts();
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Deleted: " + number, Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void saveContacts() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putStringSet("contacts", new HashSet<>(contacts));
        editor.apply();
    }
}
