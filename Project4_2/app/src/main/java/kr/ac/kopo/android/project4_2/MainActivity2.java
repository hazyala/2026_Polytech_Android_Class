package kr.ac.kopo.android.project4_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    Switch switchStart;
    LinearLayout linearSub;
    RadioGroup rg;
    ImageView imgv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        switchStart = findViewById(R.id.switch_start);
        linearSub = findViewById(R.id.linear_sub);
        Button btnFinish = findViewById(R.id.btn_finish);
        Button btnFirst = findViewById(R.id.btn_first);
        rg = findViewById(R.id.rg);
        imgv = findViewById(R.id.imgv);

        btnFinish.setOnClickListener(btnListener);
        btnFirst.setOnClickListener(btnListener);

        switchStart.setOnCheckedChangeListener(checkListener);
        rg.setOnCheckedChangeListener(rgListener);
    }

    RadioGroup.OnCheckedChangeListener rgListener = new RadioGroup.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
            int imgRes = 0;
            if(checkedId == R.id.rb_puppy)
                imgRes = R.drawable.puppy;
            else if(checkedId == R.id.rb_cat)
                imgRes = R.drawable.cat;
            else
                imgRes = R.drawable.rabbit;

            imgv.setImageResource(imgRes);
        }
    };

    CompoundButton.OnCheckedChangeListener checkListener = new CompoundButton.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
            if (isChecked)
                linearSub.setVisibility(View.VISIBLE);
            else
                linearSub.setVisibility(View.INVISIBLE);
        }
    };

    View.OnClickListener btnListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            int clickedId = v.getId();
            if (clickedId == R.id.btn_finish)
                finish();
            else {
                switchStart.setChecked(false);
                rg.clearCheck();
                imgv.setImageResource(0);
            }
        }
    };
}