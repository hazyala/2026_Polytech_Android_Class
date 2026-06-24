package kr.ac.kopo.android.project4_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    CheckBox checkStart;
    LinearLayout linearSub;
    RadioGroup rg;
    ImageView imgv;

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
        checkStart = findViewById(R.id.check_start);
        linearSub = findViewById(R.id.linear_sub);
        Button btnDone = findViewById(R.id.btn_done);
        rg = findViewById(R.id.rg);
        imgv = findViewById(R.id.imgv);

        btnDone.setOnClickListener(btnListener);

        checkStart.setOnCheckedChangeListener(checkListener);
    }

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
            int checkedId = rg.getCheckedRadioButtonId();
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
}