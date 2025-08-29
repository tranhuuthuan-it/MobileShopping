package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
public class Them extends AppCompatActivity {
    private EditText courseNameEdt, courseTracksEdt, courseDurationEdt,
            courseDescriptionEdt;
    private Button addCourseBtn, listCourseBtn;
    private ListView courseLv;
    private DBHandler dbHandler;
    private List<Course> courseList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_them);

        displayActionBar();
        courseNameEdt = findViewById(R.id.idEdtCourseName);
        courseTracksEdt = findViewById(R.id.idEdtCourseTracks);
        courseDurationEdt = findViewById(R.id.idEdtCourseDuration);
        courseDescriptionEdt = findViewById(R.id.idEdtCourseDescription);
        courseLv = findViewById(R.id.listCourse);
        addCourseBtn = findViewById(R.id.idBtnAddCourse);
        listCourseBtn = findViewById(R.id.idBtnListCourse);
        dbHandler = new DBHandler(Them.this);
        addCourseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String courseName = courseNameEdt.getText().toString();
                String courseTracks = courseTracksEdt.getText().toString();
                String courseDuration = courseDurationEdt.getText().toString();
                String courseDescription = courseDescriptionEdt.getText().toString();
                if (courseName.isEmpty() && courseTracks.isEmpty() &&
                        courseDuration.isEmpty() && courseDescription.isEmpty()) {
                    Toast.makeText(Them.this, "Please enter all the data..", Toast.LENGTH_SHORT).show();
                    return;
                }
                dbHandler.addNewCourse(courseName, courseDuration,courseDescription, courseTracks);
                Toast.makeText(Them.this, "Course has been added.",
                        Toast.LENGTH_SHORT).show();
                courseNameEdt.setText("");
                courseDurationEdt.setText("");
                courseTracksEdt.setText("");
                courseDescriptionEdt.setText("");
                courseNameEdt.requestFocus();
            }
        });
        listCourseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoadData();
            }
        });
    }
    private void LoadData() {
        courseList = new ArrayList<>();
        Cursor cur = dbHandler.listCourse("Select * From mycourses");
        while(cur.moveToNext())
        {
            courseList.add(new
                    Course(cur.getInt(0),cur.getString(1),cur.getString(4), cur.getString(2),
                    cur.getString(3)));
        }
        MyAdapter2 adp = new MyAdapter2(Them.this, courseList);
        courseLv.setAdapter(adp);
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
        if (id == R.id.Xoa) {
            Intent it = new Intent(this, Xoa.class);
            startActivity(it);
            return true;
        } else if (id == R.id.Sua) {
            Intent it = new Intent(this, Sua.class);
            startActivity(it);
            return true;
        } else if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.Them) {
            Intent it = new Intent(this, Them.class);
            startActivity(it);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        new MenuInflater(this).inflate(R.menu.menuchucnang,menu);
        return super.onCreateOptionsMenu(menu);
    }
}