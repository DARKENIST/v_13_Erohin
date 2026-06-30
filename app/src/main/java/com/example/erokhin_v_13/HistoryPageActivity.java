package com.example.erokhin_v_13;
import static android.widget.Toast.makeText;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class HistoryPageActivity {
        private Button buttonReset;
        private ImageButton buttonExit;
        private ImageButton buttonProfile;
        private RadioGroup radioGroup;
        @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_history_page);

                buttonReset = buttonReset.findViewById(R.id.reset_button);
                buttonExit = buttonExit.findViewById(R.id.exit_button2);
                buttonProfile = buttonProfile.findViewById(R.id.back_to_profile_button);
                radioGroup = radioGroup.findViewById(R.id.radiogroup);
                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(RadioGroup group, int checkedId) {
                            if (checkedId == R.id.radio1) {
                                Toast.makeText(HistoryPageActivity.this, "Включено отображение сначала новые старты", Toast.LENGTH_SHORT).show();
                            } else if (checkedId == R.id.radio2) {
                                Toast.makeText(HistoryPageActivity.this, "Включено отображение сначала старые старты", Toast.LENGTH_SHORT).show();
                            } else if (checkedId == R.id.radio3) {
                                Toast.makeText(HistoryPageActivity.this, "Включено отображение пренесенные старты", Toast.LENGTH_SHORT).show();
                            }
                        }

                buttonExit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            startActivity(new Intent(HistoryPageActivity.this, SignInActivity.class));
                        }
                    }
                buttonProfile.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            startActivity(new Intent(HistoryPageActivity.this, ProfileActivity.class));
                        }
                    }
        });
    }
}
