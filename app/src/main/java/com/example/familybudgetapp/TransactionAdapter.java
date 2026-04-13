package com.example.familybudgetapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
/**
 * Ο TransactionAdapter είναι υπεύθυνος για τη διαχείριση και την προβολή
 * μιας λίστας αντικειμένων Transaction μέσα σε ένα RecyclerView.
 * Μετατρέπει τα δεδομένα κάθε συναλλαγής σε γραφικά στοιχεία της διεπαφής χρήστη.
 */
public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {
    private List<Transaction> transactions;

    public TransactionAdapter(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }
    /**
     * Συνδέει τα δεδομένα μιας συγκεκριμένης συναλλαγής με τα πεδία κειμένου του ViewHolder.
     * Χρησιμοποιεί τη μέθοδο toString() της κλάσης Transaction για την απεικόνιση των δεδομένων.
     * @param holder Ο ViewHolder που περιέχει το TextView της συναλλαγής.
     * @param position Η θέση της συναλλαγής μέσα στη λίστα δεδομένων.
     */
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaction t = transactions.get(position);
        // Εδώ χρησιμοποιούμε τη μέθοδο toString() της κλάσης Transaction που ήδη έχεις
        holder.tvTransactionData.setText(t.toString());
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }
    /**
     * Εσωτερική κλάση που κρατά τις αναφορές για τα γραφικά στοιχεία
     * κάθε γραμμής (item) της λίστας συναλλαγών.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTransactionData;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTransactionData = itemView.findViewById(R.id.tvTransactionData);
        }
    }
}