package kr.ac.kopo.android.contextmenutest;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayout linear;
    Button btnBackColor;
    Button btnChange;
    Button btnAlert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        linear = findViewById(R.id.main);
        btnBackColor = findViewById(R.id.btnBackColor);
        btnChange = findViewById(R.id.btnChange);
        btnAlert = findViewById(R.id.btnAlert);

        ViewCompat.setOnApplyWindowInsetsListener(linear, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int topPadding = systemBars.top + (int) (72 * getResources().getDisplayMetrics().density);
            v.setPadding(systemBars.left, topPadding, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dialog = new AlertDialog.Builder(MainActivity.this);
                dialog.setTitle("배경색 변경");
                dialog.setMessage("배경색을 파랑색으로 변경할까요?");
                dialog.setIcon(R.drawable.icon);
                dialog.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(getApplicationContext(), "확인 버튼을 클릭했어요.", Toast.LENGTH_SHORT).show();
                        linear.setBackgroundColor(Color.BLUE);
                    }
                });
                dialog.setNegativeButton("취소", null);
                dialog.show();
            }
        });

        registerForContextMenu(btnBackColor);
        registerForContextMenu(btnChange);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();

        if (v == btnBackColor) {
            menu.setHeaderTitle("배경색 변경");
            inflater.inflate(R.menu.context_menu1, menu);
        } else if (v == btnChange) {
            menu.setHeaderTitle("버튼 변경");
            inflater.inflate(R.menu.context_menu2, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.itemRed) {
            linear.setBackgroundColor(Color.RED);
            return true;
        } else if (itemId == R.id.itemGreen) {
            linear.setBackgroundColor(Color.GREEN);
            return true;
        } else if (itemId == R.id.itemBlue) {
            linear.setBackgroundColor(Color.BLUE);
            return true;
        } else if (itemId == R.id.itemRotate) {
            btnChange.setRotation(45);
            return true;
        } else if (itemId == R.id.itemZoomIn) {
            btnChange.setScaleX(2);
            btnChange.setScaleY(2);
            return true;
        } else if (itemId == R.id.itemReset) {
            btnChange.setRotation(0);
            btnChange.setScaleX(1);
            btnChange.setScaleY(1);
            return true;
        }

        return super.onContextItemSelected(item);
    }
}
