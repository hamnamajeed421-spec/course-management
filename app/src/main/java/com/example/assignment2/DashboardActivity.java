package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * Main screen: Toolbar + Options Menu, Tabs (TabLayout + ViewPager2) and Navigation Drawer.
 */
public class DashboardActivity extends AppCompatActivity {

    private static final String[] TAB_TITLES = {"Dashboard", "Courses", "Schedule"};
    private static final int[] NAV_IDS = {R.id.nav_home, R.id.nav_courses, R.id.nav_schedule};

    private DrawerLayout drawerLayout;
    private NavigationView navView;
    private ViewPager2 viewPager;
    private SessionManager session;
    private CoursesFragment coursesFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        session = new SessionManager(this);

        drawerLayout = findViewById(R.id.drawerLayout);
        navView = findViewById(R.id.navView);
        viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);

        // Keep the toolbar below the status bar
        View content = findViewById(R.id.contentLayout);
        ViewCompat.setOnApplyWindowInsetsListener(content, (v, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return windowInsets;
        });

        // ----- Toolbar (hosts the OPTIONS MENU) -----
        setSupportActionBar(toolbar);

        // ----- NAVIGATION DRAWER -----
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.nav_open, R.string.nav_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        View header = navView.getHeaderView(0);
        ((TextView) header.findViewById(R.id.navName)).setText(session.getName());
        ((TextView) header.findViewById(R.id.navEmail)).setText(session.getEmail());

        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                selectTab(0);
            } else if (id == R.id.nav_courses) {
                selectTab(1);
            } else if (id == R.id.nav_schedule) {
                selectTab(2);
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_about) {
                showAbout();
            } else if (id == R.id.nav_logout) {
                logout();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // ----- TABS -----
        viewPager.setAdapter(new DashboardPagerAdapter(this));
        viewPager.setOffscreenPageLimit(2);
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(TAB_TITLES[position])).attach();

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle(TAB_TITLES[position]);
                }
                navView.setCheckedItem(NAV_IDS[position]);
            }
        });
        getSupportActionBar().setTitle(TAB_TITLES[0]);

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    public void selectTab(int position) {
        viewPager.setCurrentItem(position, true);
    }

    public void registerCoursesFragment(CoursesFragment fragment) {
        this.coursesFragment = fragment;
    }

    // ----- OPTIONS MENU -----
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add) {
            selectTab(1);
            if (coursesFragment != null) {
                coursesFragment.showCourseDialog(null);
            } else {
                Toast.makeText(this, "Please try again", Toast.LENGTH_SHORT).show();
            }
            return true;
        } else if (id == R.id.action_refresh) {
            if (coursesFragment != null) {
                coursesFragment.loadCourses();
            }
            Toast.makeText(this, "Data refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        } else if (id == R.id.action_about) {
            showAbout();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showAbout() {
        new AlertDialog.Builder(this)
                .setTitle("About")
                .setMessage("Assignment 3 - Android Application Development\n\n"
                        + "Features: Adapters, SQLite, Options/Context/Popup menus, Tabs and Navigation Drawer.")
                .setPositiveButton("OK", null)
                .show();
    }

    private void logout() {
        session.setLoggedIn(false);
        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
