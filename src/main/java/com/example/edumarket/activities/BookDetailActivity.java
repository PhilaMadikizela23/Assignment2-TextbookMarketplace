package com.example.edumarket.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.edumarket.R;
import com.example.edumarket.models.Book;
import com.example.edumarket.utils.BookRepository;
import com.google.android.material.button.MaterialButton;

public class BookDetailActivity extends AppCompatActivity {

    private ImageView ivBookImage;
    private TextView tvTitle, tvPrice, tvSeller, tvBank, tvCopies;
    private MaterialButton btnContactSeller, btnReadDigital;
    private Book book;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        String bookId = getIntent().getStringExtra("book_id");
        book = BookRepository.getInstance().getBookById(bookId);

        if (book == null) {
            Toast.makeText(this, R.string.book_not_found, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initViews();
        setupToolbar();
        displayBookDetails();
    }

    private void initViews() {
        ivBookImage = findViewById(R.id.ivBookImage);
        tvTitle = findViewById(R.id.tvTitle);
        tvPrice = findViewById(R.id.tvPrice);
        tvSeller = findViewById(R.id.tvSeller);
        tvBank = findViewById(R.id.tvBank);
        tvCopies = findViewById(R.id.tvCopies);
        btnContactSeller = findViewById(R.id.btnContactSeller);
        btnReadDigital = findViewById(R.id.btnReadDigital);

        btnContactSeller.setOnClickListener(v -> contactSeller());
        btnReadDigital.setOnClickListener(v -> openDigitalFile());
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void displayBookDetails() {
        tvTitle.setText(book.getTitle());
        tvPrice.setText(String.format(java.util.Locale.getDefault(), "R%.2f", book.getPrice()));
        tvSeller.setText(getString(R.string.sold_by, book.getSeller()));
        tvBank.setText(getString(R.string.bank_label, book.getBank()));
        tvCopies.setText(getString(R.string.available_copies, book.getCopies()));

        if (book.getImageUri() != null) {
            ivBookImage.setImageURI(Uri.parse(book.getImageUri()));
        }

        if (book.isDigital() && book.getFileUri() != null) {
            btnReadDigital.setVisibility(View.VISIBLE);
        }
    }

    private void contactSeller() {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{book.getSellerEmail()});
        intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.email_subject));
        intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.email_body, book.getSeller(), book.getTitle()));

        try {
            startActivity(Intent.createChooser(intent, "Send Email"));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(this, R.string.no_email_app, Toast.LENGTH_SHORT).show();
        }
    }

    private void openDigitalFile() {
        if (book.getFileUri() == null) return;
        
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setDataAndType(Uri.parse(book.getFileUri()), "*/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        
        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, R.string.cannot_open_file, Toast.LENGTH_SHORT).show();
        }
    }
}