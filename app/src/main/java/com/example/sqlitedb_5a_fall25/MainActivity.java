package com.example.sqlitedb_5a_fall25;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView tvREsult;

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

        tvREsult = findViewById(R.id.tvResult);

        StudentDB db = new StudentDB(this);
        db.open();
        // db.createStudent("Raza", 12112);
        // db.updateStudent(2, "Kaleem", 11111);
       // db.deleteStudent(2);
        ArrayList<Student> data = db.readAllStudent();
        StringBuilder builder = new StringBuilder();
        for(Student s: data)
        {
            builder.append(s.toString()).append("\n");
        }
        tvREsult.setText(builder.toString());
        db.close();

    }
}