package com.example.edumarket.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edumarket.R;
import com.example.edumarket.models.Book;
import com.example.edumarket.utils.BookRepository;

import java.util.List;

public class MyListingsActivity extends AppCompatActivity implements BookAdapter.OnBookActionListener {

    private RecyclerView recyclerView;
    private BookAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_listings);

        setupToolbar();
        setupRecyclerView();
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
        recyclerView = findViewById(R.id.rvMyListings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        List<Book> books = BookRepository.getInstance().getBooks();
        adapter = new BookAdapter(books, true, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onEdit(Book book) {
        Intent intent = new Intent(this, AddBookActivity.class);
        intent.putExtra("book_id", book.getId());
        startActivity(intent);
    }

    @Override
    public void onDelete(Book book) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_book_title)
                .setMessage(R.string.delete_confirmation)
                .setPositiveButton(R.string.delete_action, (dialog, which) -> {
                    BookRepository.getInstance().deleteBook(book.getId());
                    adapter.updateData(BookRepository.getInstance().getBooks());
                    Toast.makeText(this, R.string.book_deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel_action, null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.updateData(BookRepository.getInstance().getBooks());
        }
    }
}