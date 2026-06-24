package kr.ac.kopo.android.multidirectiondata;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editNum1, editNum2;
    TextView textResult;

    RadioGroup rg;
    Button btnMake;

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

        editNum1 = findViewById(R.id.edit_num1);
        editNum2 = findViewById(R.id.edit_num2);
        textResult = findViewById(R.id.text_result);
        rg = findViewById(R.id.rg);
        btnMake = findViewById(R.id.btn_make);

        rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                int selecteRgId = rg.getCheckedRadioButtonId();

                if(selecteRgId == R.id.rb_plus){
                    btnMake.setText("더하기");
                } else if (selecteRgId == R.id.rb_min){
                    btnMake.setText("빼기");
                } else if (selecteRgId == R.id.rb_mul){
                    btnMake.setText("곱하기");
                } else if (selecteRgId == R.id.rb_div){
                    btnMake.setText("나누기");
                }
            }
        });

        btnMake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int num1 = Integer.parseInt(editNum1.getText().toString());
                int num2 = Integer.parseInt(editNum2.getText().toString());

                editNum1.setText("");
                editNum2.setText("");

                Intent intent = new Intent(getApplicationContext(), SecondActivity.class);
                intent.putExtra("num1",num1);
                intent.putExtra("num2",num2);

                int selecteRgId = rg.getCheckedRadioButtonId();
                String operator = "+";

                if(selecteRgId == R.id.rb_plus){
                    operator = "+";
                } else if (selecteRgId == R.id.rb_min){
                    operator = "-";
                } else if (selecteRgId == R.id.rb_mul){
                    operator = "*";
                } else if (selecteRgId == R.id.rb_div){
                    operator = "/";
                }

                intent.putExtra("operator", operator);
                startActivityForResult(intent, 0);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null){
            int hap = data.getIntExtra("hap",0);
            textResult.setText("정답은 " + hap);
        }
    }
}
