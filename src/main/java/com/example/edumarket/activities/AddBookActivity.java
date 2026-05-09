package com.example.edumarket.activities;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.edumarket.R;
import com.example.edumarket.models.Book;
import com.example.edumarket.utils.BookRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

public class AddBookActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etSeller, etSellerEmail, etPrice, etCopies, etBank;
    private ImageView imgBookIcon;
    private SwitchMaterial switchDigital;
    private Button btnUploadFile;
    private TextView tvFileName;
    private MaterialButton btnSave;

    private String imageUriString = null;
    private String fileUriString = null;
    private String bookIdToEdit = null;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        imageUriString = uri.toString();
                        imgBookIcon.setImageURI(uri);
                    }
                }
            }
    );

    private final ActivityResultLauncher<Intent> filePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        fileUriString = uri.toString();
                        tvFileName.setText(getString(R.string.file_selected_label, uri.getLastPathSegment()));
                        tvFileName.setVisibility(View.VISIBLE);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        initViews();
        setupToolbar();

        bookIdToEdit = getIntent().getStringExtra("book_id");
        if (bookIdToEdit != null) {
            prepareEditMode();
        }
    }

    private void initViews() {
        etTitle = findViewById(R.id.etTitle);
        etSeller = findViewById(R.id.etSeller);
        etSellerEmail = findViewById(R.id.etSellerEmail);
        etPrice = findViewById(R.id.etPrice);
        etCopies = findViewById(R.id.etCopies);
        etBank = findViewById(R.id.etBank);
        imgBookIcon = findViewById(R.id.imgBookIcon);
        switchDigital = findViewById(R.id.switchDigital);
        btnUploadFile = findViewById(R.id.btnUploadFile);
        tvFileName = findViewById(R.id.tvFileName);
        btnSave = findViewById(R.id.btnSave);

        imgBookIcon.setOnClickListener(v -> pickImage());
        switchDigital.setOnCheckedChangeListener((buttonView, isChecked) -> {
            btnUploadFile.setVisibility(isChecked ? View.VISIBLE : View.GONE);
            tvFileName.setVisibility(isChecked && fileUriString != null ? View.VISIBLE : View.GONE);
        });
        btnUploadFile.setOnClickListener(v -> pickFile());
        btnSave.setOnClickListener(v -> saveBook());
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void prepareEditMode() {
        Book book = BookRepository.getInstance().getBookById(bookIdToEdit);
        if (book != null) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(R.string.edit_textbook);
            }
            etTitle.setText(book.getTitle());
            etSeller.setText(book.getSeller());
            etSellerEmail.setText(book.getSellerEmail());
            etPrice.setText(String.format(java.util.Locale.getDefault(), "%.2f", book.getPrice()));
            etCopies.setText(String.valueOf(book.getCopies()));
            etBank.setText(book.getBank());
            
            if (book.getImageUri() != null) {
                imageUriString = book.getImageUri();
                imgBookIcon.setImageURI(Uri.parse(imageUriString));
            }
            
            switchDigital.setChecked(book.isDigital());
            if (book.isDigital()) {
                fileUriString = book.getFileUri();
                if (fileUriString != null) {
                    tvFileName.setText(R.string.file_attached);
                    tvFileName.setVisibility(View.VISIBLE);
                }
            }
            btnSave.setText(R.string.update_textbook);
        }
    }

    private void pickImage() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        imagePickerLauncher.launch(intent);
    }

    private void pickFile() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        String[] mimeTypes = {"application/pdf", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/msword"};
        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        filePickerLauncher.launch(intent);
    }

    private void saveBook() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String seller = etSeller.getText() != null ? etSeller.getText().toString().trim() : "";
        String email = etSellerEmail.getText() != null ? etSellerEmail.getText().toString().trim() : "";
        String priceStr = etPrice.getText() != null ? etPrice.getText().toString().trim() : "";
        String copiesStr = etCopies.getText() != null ? etCopies.getText().toString().trim() : "";
        String bank = etBank.getText() != null ? etBank.getText().toString().trim() : "";

        if (title.isEmpty() || seller.isEmpty() || email.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, R.string.fill_required_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            price = 0.0;
        }
        
        int copies;
        try {
            copies = copiesStr.isEmpty() ? 1 : Integer.parseInt(copiesStr);
        } catch (NumberFormatException e) {
            copies = 1;
        }

        Book book;
        if (bookIdToEdit != null) {
            book = BookRepository.getInstance().getBookById(bookIdToEdit);
            if (book != null) {
                book.setTitle(title);
                book.setSeller(seller);
                book.setSellerEmail(email);
                book.setPrice(price);
                book.setCopies(copies);
                book.setBank(bank);
                book.setImageUri(imageUriString);
                book.setDigital(switchDigital.isChecked());
                book.setFileUri(fileUriString);
                BookRepository.getInstance().updateBook(book);
                Toast.makeText(this, R.string.book_updated, Toast.LENGTH_SHORT).show();
            }
        } else {
            book = new Book(title, seller, email, price, copies, bank, imageUriString, fileUriString, switchDigital.isChecked());
            BookRepository.getInstance().addBook(book);
            Toast.makeText(this, R.string.book_added, Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}