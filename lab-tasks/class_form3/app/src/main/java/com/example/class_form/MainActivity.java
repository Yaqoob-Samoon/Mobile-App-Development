package com.example.class_form;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Voter> voters;
    private EditText name, cnic, age, electoralArea, contactNumber;
    private Spinner gender, province, city, politicalParty;
    private CheckBox isFirstTimeVoter;
    private Button register;
    private VoterAdapter adapter;
    private ListView listView;

    private String[] gender_data = {"Select Gender", "Male", "Female", "Other"};
    private String[] province_data = {"Select Province", "Sindh", "Punjab", "Balochistan", "Khyber Pakhtunkhwa", "Gilgit-Baltistan"};
    private String[] city_data = {"Select City", "Karachi", "Lahore", "Rawalpindi", "Quetta", "Peshawar", "Gilgit"};
    private String[] party_data = {"Select Party", "PPP", "PMLN", "PTI", "TLP"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        init();

        setupSpinners();

        adapter = new VoterAdapter(this, voters);
        listView.setAdapter(adapter);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInputs()) {
                    registerVoter();
                }
            }
        });
    }

    private void setupSpinners() {
        ArrayAdapter<String> gender_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, gender_data);
        gender.setAdapter(gender_adapter);

        ArrayAdapter<String> province_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, province_data);
        province.setAdapter(province_adapter);

        ArrayAdapter<String> city_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, city_data);
        city.setAdapter(city_adapter);

        ArrayAdapter<String> party_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, party_data);
        politicalParty.setAdapter(party_adapter);
    }

    private boolean validateInputs() {
        if (name.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Full Name is required.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (cnic.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "CNIC is required.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (age.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Age is required.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (gender.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select a gender.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (province.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select a province.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (city.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select a city.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (politicalParty.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select a political party.", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void registerVoter() {
        String voterName = name.getText().toString();
        String voterCnic = cnic.getText().toString();
        String voterAge = age.getText().toString();
        String voterElectoralArea = electoralArea.getText().toString();
        String voterContact = contactNumber.getText().toString();
        String voterGender = gender.getSelectedItem().toString();
        String voterProvince = province.getSelectedItem().toString();
        String voterCity = city.getSelectedItem().toString();
        String voterParty = politicalParty.getSelectedItem().toString();
        boolean isFirstTime = isFirstTimeVoter.isChecked();

        Voter newVoter = new Voter(voterName, voterCnic, voterAge, voterGender, voterProvince, voterCity, voterElectoralArea, voterParty, voterContact, isFirstTime);
        voters.add(newVoter);
        adapter.notifyDataSetChanged();
        Toast.makeText(getApplicationContext(), "VOTER REGISTERED SUCCESSFULLY!", Toast.LENGTH_LONG).show();

        clearForm();
    }

    private void clearForm() {
        name.setText("");
        cnic.setText("");
        age.setText("");
        electoralArea.setText("");
        contactNumber.setText("");
        gender.setSelection(0);
        province.setSelection(0);
        city.setSelection(0);
        politicalParty.setSelection(0);
        isFirstTimeVoter.setChecked(false);
        name.requestFocus(); // Move cursor back to the name field
    }

    void init() {
        name = findViewById(R.id.edt_name);
        cnic = findViewById(R.id.edt_cnic);
        age = findViewById(R.id.edt_age);
        electoralArea = findViewById(R.id.edt_electoral_area);
        contactNumber = findViewById(R.id.edt_contact_number);
        gender = findViewById(R.id.sp_gender);
        province = findViewById(R.id.sp_province);
        city = findViewById(R.id.sp_city);
        politicalParty = findViewById(R.id.sp_political_party);
        isFirstTimeVoter = findViewById(R.id.chk_first_time_voter);
        register = findViewById(R.id.btn_register);
        listView = findViewById(R.id.voter_list);
        voters = new ArrayList<>();
    }
}
