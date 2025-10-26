package com.clean.aa;


import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.clean.aa.databinding.ActivityPostAddBinding;
import com.google.android.material.tabs.TabLayout;

public class bothswitch_ifelse extends AppCompatActivity {

    private ActivityPostAddBinding binding;

    // TAG for logs in Logcat
    private static final String POST_ADD_TAG = "POST_ADD_TAG";

    // private String[] category;

    private String category = "Homes";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Init view binding
        binding = ActivityPostAddBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.propertyCategoryTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                // ---------- Using switch-case ----------


                switch (position) {
                    case 0:
                        // Homes selected
                        int pos = tab.getPosition();
                        if (pos == 0)
                            category = MyUtils.propertyTypes[0];
                        // category = MyUtils.propertyTypes[for home];
                        break;

                    case 1:
                        // Plots selected
                        int pos1 = tab.getPosition();
                        if (pos1 == 1)
                            category = MyUtils.propertyTypes[1];
                        // category = MyUtils.propertyTypes[for plots];
                        break;

                    case 2:
                        // Commercial selected
                        int pos2 = tab.getPosition();
                        if (pos2 == 2)
                            category = MyUtils.propertyTypes[2];
                        // category = MyUtils.propertyTypes[for commercial];
                        break;
                }

                Log.d(POST_ADD_TAG, "onTabSelected: category = " + category);
            }


// ---------- Using if-else ----------
               /* @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    // get selected category
                    int position = tab.getPosition();

                    if (position == 0) {
                        // Homes selected
                        int pos = tab.getPosition();
                        if (pos == 0)
                            category = MyUtils.propertyTypes[0];
                        // category = MyUtils.propertyTypes[for home];
                    } else if (position == 1) {
                        // Plots selected
                        int pos = tab.getPosition();
                        if (pos == 1)
                            category = MyUtils.propertyTypes[1];
                        // category = MyUtils.propertyTypes[for plots];
                    } else if (position == 2) {
                        // Commercial selected
                        int pos = tab.getPosition();
                        if (pos == 2)
                            category = MyUtils.propertyTypes[2];
                        // category = MyUtils.propertyTypes[for commercial];
                    }

                    Log.d(POST_ADD_TAG, "onTabSelected: category = " + category);
                }*/


            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                // Optional: handle unselected tab
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // Optional: handle reselected tab
            }
        });
    }
}

/*
ChatGPT said:

        The error Cannot resolve method 'setAdapter' in 'TextView' means your binding reference
        (binding.propertySubcategoryAct) is pointing to a TextView,

        not an AutoCompleteTextView.

        This happens when your XML element is not recognized as the correct type by ViewBinding.


 */
