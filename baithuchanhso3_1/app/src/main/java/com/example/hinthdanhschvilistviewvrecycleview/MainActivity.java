package com.example.hinthdanhschvilistviewvrecycleview;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private EditText edtMonHoc;
    private Button btnThemMonHoc, btnXoaTatCa;
    private ListView listViewMonHoc;

    private ArrayList<String> danhSachMonHoc;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        edtMonHoc = findViewById(R.id.edtMonHoc);
        btnThemMonHoc = findViewById(R.id.btnThemMonHoc);
        btnXoaTatCa = findViewById(R.id.btnXoaTatCa);
        listViewMonHoc = findViewById(R.id.listViewMonHoc);


        danhSachMonHoc = new ArrayList<>();


        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                danhSachMonHoc
        );


        listViewMonHoc.setAdapter(adapter);


        btnThemMonHoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String tenMonHoc = edtMonHoc.getText().toString().trim();

                if (tenMonHoc.isEmpty()) {
                    Toast.makeText(
                            MainActivity.this,
                            "Vui lòng nhập tên môn học hợp lệ",
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    danhSachMonHoc.add(tenMonHoc);
                    adapter.notifyDataSetChanged();

                    edtMonHoc.setText("");
                    edtMonHoc.requestFocus();

                    Toast.makeText(
                            MainActivity.this,
                            "Đã thêm môn học: " + tenMonHoc,
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });


        listViewMonHoc.setOnItemClickListener((parent, view, position, id) -> {
            String monHocDuocChon = danhSachMonHoc.get(position);

            Toast.makeText(
                    MainActivity.this,
                    "Bạn đã chọn: " + monHocDuocChon,
                    Toast.LENGTH_SHORT
            ).show();
        });


        btnXoaTatCa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                danhSachMonHoc.clear();
                adapter.notifyDataSetChanged();

                Toast.makeText(
                        MainActivity.this,
                        "Đã xóa tất cả môn học",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}