package com.example.edumarket.activities;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.edumarket.R;
import com.example.edumarket.models.Book;

import java.util.List;
import java.util.Locale;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private List<Book> books;
    private final boolean isMyListings;
    private OnBookActionListener listener;

    public interface OnBookActionListener {
        void onEdit(Book book);
        void onDelete(Book book);
    }

    public BookAdapter(List<Book> books) {
        this.books = books;
        this.isMyListings = false;
    }

    public BookAdapter(List<Book> books, boolean isMyListings, OnBookActionListener listener) {
        this.books = books;
        this.isMyListings = isMyListings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = books.get(position);
        holder.tvTitle.setText(book.getTitle());
        String sellerText = holder.itemView.getContext().getString(R.string.sold_by, book.getSeller());
        holder.tvSeller.setText(sellerText);
        holder.tvPrice.setText(String.format(Locale.getDefault(), "R%.2f", book.getPrice()));

        if (book.getImageUri() != null) {
            holder.ivBookIcon.setImageURI(Uri.parse(book.getImageUri()));
        } else {
            holder.ivBookIcon.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        if (isMyListings) {
            holder.llActions.setVisibility(View.VISIBLE);
            holder.btnEdit.setOnClickListener(v -> {
                if (listener != null) listener.onEdit(book);
            });
            holder.btnDelete.setOnClickListener(v -> {
                if (listener != null) listener.onDelete(book);
            });
        } else {
            holder.llActions.setVisibility(View.GONE);
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), BookDetailActivity.class);
                intent.putExtra("book_id", book.getId());
                v.getContext().startActivity(intent);
            });
        }
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    public void updateData(List<Book> newBooks) {
        this.books = newBooks;
        notifyDataSetChanged();
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSeller, tvPrice;
        ImageView ivBookIcon;
        LinearLayout llActions;
        ImageButton btnEdit, btnDelete;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvSeller = itemView.findViewById(R.id.tvSeller);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            ivBookIcon = itemView.findViewById(R.id.ivBookIcon);
            llActions = itemView.findViewById(R.id.llActions);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}