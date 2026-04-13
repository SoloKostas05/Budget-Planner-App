package com.example.familybudgetapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.familybudgetapp.Database.AppDatabase;

import java.util.List;
/**
 * Ο MemberItem είναι ένας Adapter για το RecyclerView που διαχειρίζεται την εμφάνιση
 * των μελών της οικογένειας και την επεξεργασία του ποσοστού συμμετοχής τους.
 * Υλοποιεί τη σύνδεση μεταξύ των δεδομένων της λίστας και των γραφικών στοιχείων (UI).
 */
public class MemberItem extends RecyclerView.Adapter<MemberItem.MemberViewHolder> {
    private final List<Member> memberList;
    private List<Integer> memberCommitPersentage;

    public MemberItem(List<Member> memberList,List<Integer> memberCommitPersentage) {
        this.memberList = memberList;
        this.memberCommitPersentage = memberCommitPersentage;
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_member_item, parent, false);
        // Pass the memberCommitPersentage list to the ViewHolder
        return new MemberViewHolder(view, memberCommitPersentage);
    }
    /**
     * Συνδέει τα δεδομένα ενός μέλους (όνομα και ποσοστό) με τα πεδία κειμένου του ViewHolder.
     * @param holder Ο ViewHolder που περιέχει τα γραφικά στοιχεία του στοιχείου.
     * @param position Η θέση του μέλους στη λίστα.
     */
    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        holder.memberName.setText(memberList.get(position).getName());
        holder.memberCommit.setHint(String.valueOf(memberCommitPersentage.get(position)));//i made in the family class a getcommit method
    }

    @Override
    public int getItemCount() {
        if (memberList == null) {
            return 0;
        }
        return memberList.size();
    }
    /**
     * Εσωτερική κλάση που αναπαριστά τη γραφική απεικόνιση ενός μέλους στη λίστα.
     * Περιλαμβάνει τη λογική για την επεξεργασία του ποσοστού συμμετοχής μέσω Listener.
     */
    public static class MemberViewHolder extends RecyclerView.ViewHolder {
        TextView memberName;
        EditText memberCommit;

        public MemberViewHolder(@NonNull View itemView, List<Integer> commitList) {
            super(itemView);
            memberName = itemView.findViewById(R.id.memberName);
            memberCommit = itemView.findViewById(R.id.Commit);

            // Set the listener for the "Enter/Done" key
            memberCommit.setOnEditorActionListener((v, actionId, event) -> {
                // Check if the user pressed 'Done' or 'Enter'
                String input = memberCommit.getText().toString();
                if (!input.isEmpty()) {
                    try {
                        int newValue = Integer.parseInt(input);
                        if(newValue > 100){
                            Toast.makeText(v.getContext(), "Amount cannot exceed 100%", Toast.LENGTH_SHORT).show();
                        }else{
                            int position = getBindingAdapterPosition();

                            if (position != RecyclerView.NO_POSITION) {
                                // 1. Update the local list in the adapter
                                Family family = DataRepository.getUser().getFamily();
                                family.adjustParticipationRate(position, newValue, v.getContext());
                                // 2. Update the list in the database

                                memberCommit.clearFocus();
                            }
                        }
                    } catch (NumberFormatException e) {
                        memberCommit.setError("Invalid number");
                    }
                }
                return false; // Return false to let the system close the keyboard
            });
        }
    }
}