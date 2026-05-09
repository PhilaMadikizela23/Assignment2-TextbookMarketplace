package com.example.edumarket;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edumarket.activities.AddBookActivity;
import com.example.edumarket.activities.BookAdapter;
import com.example.edumarket.activities.MyListingsActivity;
import com.example.edumarket.activities.SearchActivity;
import com.example.edumarket.models.Book;
import com.example.edumarket.utils.BookRepository;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bottomNavigation = findViewById(R.id.bottomNavigation);
        setupBottomNavigation();

        ImageView btnSettings = findViewById(R.id.btnSettings);
        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(this, com.example.edumarket.activities.SettingsActivity.class));
        });

        loadBooks();
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_add) {
                startActivity(new Intent(this, AddBookActivity.class));
                return false;
            } else if (id == R.id.nav_listings) {
                startActivity(new Intent(this, MyListingsActivity.class));
                return false;
            } else if (id == R.id.nav_search) {
                startActivity(new Intent(this, SearchActivity.class));
                return false;
            }
            return false;
        });
    }

    private void loadBooks() {
        List<Book> books = BookRepository.getInstance().getBooks();
        if (adapter == null) {
            adapter = new BookAdapter(books);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateData(books);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        bottomNavigation.setSelectedItemId(R.id.nav_home);
        loadBooks();
    }
}