package com.example.assignment2;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/** Custom RecyclerView adapter that shows the courses and provides context + popup menus. */
public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    public interface CourseListener {
        void onCourseClick(Course course);
        void onEdit(Course course);
        void onDelete(Course course);
        void onDetails(Course course);
        void onShare(Course course);
    }

    private final List<Course> courses = new ArrayList<>();
    private final CourseListener listener;

    public CourseAdapter(CourseListener listener) {
        this.listener = listener;
    }

    public void setCourses(List<Course> newCourses) {
        courses.clear();
        courses.addAll(newCourses);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        final Course course = courses.get(position);

        holder.tvName.setText(course.getName());
        holder.tvTeacher.setText("Instructor: " + course.getTeacher());
        holder.tvCredits.setText(course.getCredits() + " Credit Hours");

        // Normal click
        holder.itemView.setOnClickListener(v -> listener.onCourseClick(course));

        // POPUP MENU - three dots icon on every item
        holder.ivMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.menu_popup, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.popup_details) {
                    listener.onDetails(course);
                    return true;
                } else if (id == R.id.popup_share) {
                    listener.onShare(course);
                    return true;
                }
                return false;
            });
            popup.show();
        });

        // CONTEXT MENU - long press on an item
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {
            menu.setHeaderTitle(course.getName());
            menu.add(Menu.NONE, 1, 1, "Edit").setOnMenuItemClickListener(item -> {
                listener.onEdit(course);
                return true;
            });
            menu.add(Menu.NONE, 2, 2, "Delete").setOnMenuItemClickListener(item -> {
                listener.onDelete(course);
                return true;
            });
        });
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    static class CourseViewHolder extends RecyclerView.ViewHolder {
        final TextView tvName, tvTeacher, tvCredits;
        final ImageView ivMore;

        CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvCourseName);
            tvTeacher = itemView.findViewById(R.id.tvTeacher);
            tvCredits = itemView.findViewById(R.id.tvCredits);
            ivMore = itemView.findViewById(R.id.ivMore);
        }
    }
}
