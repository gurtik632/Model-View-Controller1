package edu.zntu.myapplication.controller;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

import edu.zntu.myapplication.R;
import edu.zntu.myapplication.model.Contact;

public class AddContactActivity extends AppCompatActivity {

    private EditText etName, etPhone, etNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etNote = findViewById(R.id.etNote);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveContact());
    }

    private void saveContact() {
        String name = etName.getText().toString();
        String phone = etPhone.getText().toString();
        String note = etNote.getText().toString();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Заповніть ім'я та телефон", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Завантажуємо старий список
        SharedPreferences sharedPreferences = getSharedPreferences("ContactApp", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("contacts", null);
        Type type = new TypeToken<ArrayList<Contact>>() {}.getType();
        ArrayList<Contact> contactList = gson.fromJson(json, type);

        if (contactList == null) contactList = new ArrayList<>();

        // 2. Додаємо новий
        contactList.add(new Contact(name, phone, note));

        // 3. Зберігаємо оновлений список
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("contacts", gson.toJson(contactList));
        editor.apply();

        finish(); // Закриваємо вікно і повертаємось назад
    }
}