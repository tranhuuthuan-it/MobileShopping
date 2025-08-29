package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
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


public class Sua extends AppCompatActivity {

    private EditText courseNameEdt, courseTracksEdt, courseDurationEdt, courseDescriptionEdt;
    private Button addCourseBtn, listCourseBtn, deleteCourseBtn,updateButton;
    private ListView courseLv;
    private DBHandler dbHandler;
    private List<Course> courseList;
    private Course selectedCourseForUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sua);
        displayActionBar();
        listCourseBtn = findViewById(R.id.idBtnListCourse);
        updateButton = findViewById(R.id.updateButton);
        dbHandler = new DBHandler(Sua.this);
        listCourseBtn = findViewById(R.id.idBtnListCourse);
        courseNameEdt = findViewById(R.id.idEdtCourseName);
        courseTracksEdt = findViewById(R.id.idEdtCourseTracks);
        courseDurationEdt = findViewById(R.id.idEdtCourseDuration);
        courseDescriptionEdt = findViewById(R.id.idEdtCourseDescription);
        courseLv = findViewById(R.id.listCourse3);

        courseLv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Course selectedCourse = courseList.get(position);
                courseNameEdt.setText(selectedCourse.getCourseName());
                courseTracksEdt.setText(selectedCourse.getCourseTracks());
                courseDurationEdt.setText(selectedCourse.getCourseDuration());
                courseDescriptionEdt.setText(selectedCourse.getCourseDescription());

                // Lấy ID của khóa học được chọn
                int courseId = selectedCourse.getId();

                // Hiển thị thông tin của khóa học lên EditTexts hoặc bất kỳ nơi nào bạn muốn
                showSelectedCourseData(selectedCourse);

                // Lưu trữ thông tin khóa học được chọn để sử dụng khi nhấn nút Cập nhật
                selectedCourseForUpdate = selectedCourse;
            }
        });

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
// Kiểm tra xem có khóa học nào được chọn không
                if (selectedCourseForUpdate != null) {
                    // Lấy thông tin mới từ EditTexts
                    String courseName = courseNameEdt.getText().toString();
                    String courseTracks = courseTracksEdt.getText().toString();
                    String courseDuration = courseDurationEdt.getText().toString();
                    String courseDescription = courseDescriptionEdt.getText().toString();

                    // Cập nhật thông tin khóa học trong cơ sở dữ liệu
                    dbHandler.updateCourse(
                            selectedCourseForUpdate.getId(),
                            courseName,
                            courseTracks,
                            courseDuration,
                            courseDescription
                    );

                    // Thông báo cập nhật thành công
                    Toast.makeText(Sua.this, "Đã Cập nhật !.", Toast.LENGTH_SHORT).show();

                    // Xóa nội dung EditTexts
                    clearEditTexts();

                    // Tải lại danh sách khóa học
                    loadData();
                } else {
                    Toast.makeText(Sua.this, "Vui lòng chọn Tên sản Phẩm để cập nhật.", Toast.LENGTH_SHORT).show();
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
    private void showSelectedCourseData(Course selectedCourse) {
        if (selectedCourse != null) {
            courseNameEdt.setText(selectedCourse.getCourseName());
            courseTracksEdt.setText(selectedCourse.getCourseTracks());
            courseDurationEdt.setText(selectedCourse.getCourseDuration());
            courseDescriptionEdt.setText(selectedCourse.getCourseDescription());
        }
    }


    // Các phương thức và biến khác


    private void clearEditTexts() {
        courseNameEdt.setText("");
        courseTracksEdt.setText("");
        courseDurationEdt.setText("");
        courseDescriptionEdt.setText("");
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
            MyAdapter2 adp = new MyAdapter2(Sua.this, courseList);
            courseLv.setAdapter(adp);
        } else {
            Toast.makeText(Sua.this, "Danh sách trống !.", Toast.LENGTH_SHORT).show();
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
            Intent it = new Intent(Sua.this, Them.class);
            startActivity(it);
            return true;
        } else if (id == R.id.Xoa) {
            Intent it = new Intent(Sua.this, Xoa.class);
            startActivity(it);
            return true;
        } else if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.Sua) {
            Toast.makeText(this, "Đang ở trang Sửa.", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menuchucnang, menu);
        return true;
    }

}
