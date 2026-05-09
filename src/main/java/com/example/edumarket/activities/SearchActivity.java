package com.example.edumarket.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edumarket.R;
import com.example.edumarket.models.Book;
import com.example.edumarket.utils.BookRepository;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private TextInputEditText etSearch;
    private RecyclerView rvSearchResults;
    private LinearLayout llNoResults;
    private BookAdapter adapter;
    private List<Book> allBooks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        initViews();
        setupToolbar();
        setupRecyclerView();

        allBooks = BookRepository.getInstance().getBooks();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterBooks(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void initViews() {
        etSearch = findViewById(R.id.etSearch);
        rvSearchResults = findViewById(R.id.rvSearchResults);
        llNoResults = findViewById(R.id.llNoResults);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupRecyclerView() {
        rvSearchResults.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookAdapter(new ArrayList<>());
        rvSearchResults.setAdapter(adapter);
    }

    private void filterBooks(String query) {
        List<Book> filteredList = new ArrayList<>();
        String lowerQuery = query.toLowerCase().trim();

        if (lowerQuery.isEmpty()) {
            adapter.updateData(new ArrayList<>());
            llNoResults.setVisibility(View.GONE);
            return;
        }

        for (Book book : allBooks) {
            if (book.getTitle().toLowerCase().contains(lowerQuery) ||
                book.getSeller().toLowerCase().contains(lowerQuery)) {
                filteredList.add(book);
            }
        }

        adapter.updateData(filteredList);

        if (filteredList.isEmpty()) {
            llNoResults.setVisibility(View.VISIBLE);
        } else {
            llNoResults.setVisibility(View.GONE);
        }
    }
}