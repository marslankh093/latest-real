package com.clean.aa;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.clean.aa.databinding.ActivityPostAddBinding;
import com.google.android.material.tabs.TabLayout;

public class PostAddActivity extends AppCompatActivity {

    private ActivityPostAddBinding binding;
    private static final String TAG = "POST_ADD_TAG";
    private String category = MyUtils.propertyTypes[0];
    private String purpose = MyUtils.PROPERTY_PURPOSE_SELL;
    private ArrayAdapter<String> adapterPropertySubcategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPostAddBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ArrayAdapter<String> adapterAreaSize = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, MyUtils.propertyAreaSizeUnit);
        binding.areaSizeUnitAct.setAdapter(adapterAreaSize);

        propertyCategoryHomes();

        binding.propertyCategoryTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                if (position == 0) {
                    category = MyUtils.propertyTypes[0];
                    propertyCategoryHomes();
                } else if (position == 1) {
                    category = MyUtils.propertyTypes[1];
                    propertyCategoryPlots();
                } else if (position == 2) {
                    category = MyUtils.propertyTypes[2];
                    propertyCategoryCommercial();
                }
                binding.propertySubcategoryAct.setAdapter(adapterPropertySubcategory);
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        binding.propertySubcategoryAct.setOnClickListener(v -> binding.propertySubcategoryAct.showDropDown());

        binding.purposeRg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {
                RadioButton selectedRadioButton = findViewById(checkedId);
                purpose = selectedRadioButton.getText().toString();
            }
        });
    }

    private void propertyCategoryHomes() {
        binding.floorsTil.setVisibility(View.VISIBLE);
        binding.bedRoomsTil.setVisibility(View.VISIBLE);
        binding.bathRoomsTil.setVisibility(View.VISIBLE);
        adapterPropertySubcategory = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, MyUtils.propertyTypesHomes);
        binding.propertySubcategoryAct.setAdapter(adapterPropertySubcategory);
    }

    private void propertyCategoryPlots() {
        binding.floorsTil.setVisibility(View.GONE);
        binding.bedRoomsTil.setVisibility(View.GONE);
        binding.bathRoomsTil.setVisibility(View.GONE);
        adapterPropertySubcategory = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, MyUtils.propertyTypesPlots);
        binding.propertySubcategoryAct.setAdapter(adapterPropertySubcategory);
    }

    private void propertyCategoryCommercial() {
        binding.floorsTil.setVisibility(View.VISIBLE);
        binding.bedRoomsTil.setVisibility(View.GONE);
        binding.bathRoomsTil.setVisibility(View.GONE);
        adapterPropertySubcategory = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, MyUtils.propertyTypesCommercial);
        binding.propertySubcategoryAct.setAdapter(adapterPropertySubcategory);
    }
}
