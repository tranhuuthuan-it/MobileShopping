package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Xoa extends AppCompatActivity {

    private EditText courseNameEdt, courseTracksEdt, courseDurationEdt, courseDescriptionEdt;
    private Button addCourseBtn, listCourseBtn, deleteCourseBtn;
    private ListView courseLv;
    private DBHandler dbHandler;
    private List<Course> courseList;
    private int selectedCoursePosition = -1; // Khởi tạo vị trí mặc định khi không có mục nào được chọn


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xoa);
        displayActionBar();
        listCourseBtn = findViewById(R.id.idBtnListCourse);
        deleteCourseBtn = findViewById(R.id.idBtnDeleteCourse);
        dbHandler = new DBHandler(Xoa.this);
        listCourseBtn = findViewById(R.id.idBtnListCourse);

        courseLv = findViewById(R.id.listCourse2);
        courseLv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedCoursePosition = position; // Lưu vị trí mục được chọn
                // Hiển thị thông tin hoặc thực hiện các hành động khác nếu cần
            }
        });
        deleteCourseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedCoursePosition != -1) {
                    // Lấy thông tin khóa học được chọn từ danh sách
                    Course selectedCourse = courseList.get(selectedCoursePosition);

                    // Xóa khóa học khỏi cơ sở dữ liệu bằng ID của nó
                    dbHandler.deleteCourse(selectedCourse.getId());

                    // Xóa khóa học khỏi danh sách
                    courseList.remove(selectedCoursePosition);

                    // Cập nhật danh sách sau khi xóa
                    ((ArrayAdapter) courseLv.getAdapter()).notifyDataSetChanged();

                    Toast.makeText(Xoa.this, "Đã xóa !.", Toast.LENGTH_SHORT).show();

                    // Đặt lại giá trị của selectedCoursePosition để sẵn sàng cho lần chọn tiếp theo
                    selectedCoursePosition = -1;
                } else {
                    Toast.makeText(Xoa.this, "Vui lòng chọn vào nơi muốn xóa !.", Toast.LENGTH_SHORT).show();
                }
            }
        });
        listCourseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });

    }
    private void loadData() {
        courseList = new ArrayList<>();
        Cursor cur = dbHandler.listCourse("Select * From mycourses");
        if (cur != null && cur.getCount() > 0) {
            while (cur.moveToNext()) {
                courseList.add(new Course(
                        cur.getInt(0), cur.getString(1), cur.getString(4), cur.getString(2), cur.getString(3)
                ));
            }
            MyAdapter2 adp = new MyAdapter2(Xoa.this, courseList); //////////Hehehheehhehehe
            courseLv.setAdapter(adp);
        } else {
            Toast.makeText(Xoa.this, "Danh sách trống !.", Toast.LENGTH_SHORT).show();
        }
        // Close the Cursor after using it
        if (cur != null) {
            cur.close();
        }
    }
    private void displayActionBar() {
        ActionBar acb= getSupportActionBar();
        acb.setTitle("Máy Lạnh Mùa Đông");
        acb.setSubtitle("Hữu Thuận & Nhựt Tân");
        acb.setIcon(R.drawable.logo);
        acb.setDisplayHomeAsUpEnabled(true);
        acb.setDisplayShowHomeEnabled(true);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.Them) {
            Intent it = new Intent(Xoa.this, Them.class);
            startActivity(it);
            return true;
        } else if (id == R.id.Sua) {
            Intent it = new Intent(Xoa.this, Sua.class);
            startActivity(it);
            return true;
        } else if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.Xoa) {
            Toast.makeText(Xoa.this, "Đang ở trang Xóa.", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menuchucnang, menu);
        return true;
    }

}
