package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.List;

/** Tab 2: RecyclerView + custom adapter + SQLite, with context and popup menus. */
public class CoursesFragment extends Fragment implements CourseAdapter.CourseListener {

    private DatabaseHelper db;
    private CourseAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_courses, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = new DatabaseHelper(requireContext());
        tvEmpty = view.findViewById(R.id.tvEmpty);

        RecyclerView rv = view.findViewById(R.id.rvCourses);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new CourseAdapter(this);
        rv.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> showCourseDialog(null));

        if (requireActivity() instanceof DashboardActivity) {
            ((DashboardActivity) requireActivity()).registerCoursesFragment(this);
        }
        loadCourses();
    }

    @Override
    public void onDestroyView() {
        if (getActivity() instanceof DashboardActivity) {
            ((DashboardActivity) getActivity()).registerCoursesFragment(null);
        }
        super.onDestroyView();
    }

    /** Reads all courses from SQLite and gives them to the adapter. */
    public void loadCourses() {
        List<Course> list = db.getAllCourses();
        adapter.setCourses(list);
        tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
    }

    /** Add (existing == null) or Edit (existing != null) dialog. */
    public void showCourseDialog(@Nullable Course existing) {
        View view = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_course, null);
        TextInputLayout tilName = view.findViewById(R.id.tilCourseName);
        TextInputLayout tilTeacher = view.findViewById(R.id.tilTeacher);
        TextInputLayout tilCredits = view.findViewById(R.id.tilCredits);
        TextInputEditText etName = view.findViewById(R.id.etCourseName);
        TextInputEditText etTeacher = view.findViewById(R.id.etTeacher);
        TextInputEditText etCredits = view.findViewById(R.id.etCredits);

        if (existing != null) {
            etName.setText(existing.getName());
            etTeacher.setText(existing.getTeacher());
            etCredits.setText(String.valueOf(existing.getCredits()));
        }

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle(existing == null ? "Add Course" : "Edit Course")
                .setView(view)
                .setPositiveButton("Save", null)   // set below so the dialog stays open on errors
                .setNegativeButton("Cancel", null)
                .create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            tilName.setError(null);
            tilTeacher.setError(null);
            tilCredits.setError(null);

            String name = etName.getText() == null ? "" : etName.getText().toString().trim();
            String teacher = etTeacher.getText() == null ? "" : etTeacher.getText().toString().trim();
            String creditsText = etCredits.getText() == null ? "" : etCredits.getText().toString().trim();

            boolean valid = true;
            if (TextUtils.isEmpty(name)) {
                tilName.setError("Course name is required");
                valid = false;
            }
            if (TextUtils.isEmpty(teacher)) {
                tilTeacher.setError("Instructor name is required");
                valid = false;
            }
            int credits = 0;
            try {
                credits = Integer.parseInt(creditsText);
                if (credits < 1 || credits > 6) {
                    tilCredits.setError("Enter a value from 1 to 6");
                    valid = false;
                }
            } catch (NumberFormatException e) {
                tilCredits.setError("Enter a number from 1 to 6");
                valid = false;
            }
            if (!valid) return;

            if (existing == null) {
                db.addCourse(new Course(0, name, teacher, credits));
                Toast.makeText(requireContext(), "Course added", Toast.LENGTH_SHORT).show();
            } else {
                existing.setName(name);
                existing.setTeacher(teacher);
                existing.setCredits(credits);
                db.updateCourse(existing);
                Toast.makeText(requireContext(), "Course updated", Toast.LENGTH_SHORT).show();
            }
            loadCourses();
            dialog.dismiss();
        });
    }

    // ---------- CourseAdapter.CourseListener ----------

    @Override
    public void onCourseClick(Course course) {
        Toast.makeText(requireContext(), course.getName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onEdit(Course course) {
        showCourseDialog(course);
    }

    @Override
    public void onDelete(Course course) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Course")
                .setMessage("Delete \"" + course.getName() + "\"?")
                .setPositiveButton("Delete", (d, which) -> {
                    db.deleteCourse(course.getId());
                    loadCourses();
                    Toast.makeText(requireContext(), "Course deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onDetails(Course course) {
        new AlertDialog.Builder(requireContext())
                .setTitle(course.getName())
                .setMessage("Instructor: " + course.getTeacher()
                        + "\nCredit Hours: " + course.getCredits())
                .setPositiveButton("OK", null)
                .show();
    }

    @Override
    public void onShare(Course course) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, "Course: " + course.getName()
                + "\nInstructor: " + course.getTeacher()
                + "\nCredit Hours: " + course.getCredits());
        startActivity(Intent.createChooser(intent, "Share course"));
    }
}
