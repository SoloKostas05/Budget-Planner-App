package com.example.familybudgetapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.familybudgetapp.Database.AppDatabase;

import java.util.List;
/**
 * Ο FamilyItem είναι ένας Adapter για το RecyclerView που διαχειρίζεται την εμφάνιση
 * των προσκλήσεων (Invites) από οικογένειες.
 * Επιτρέπει στον χρήστη να αποδεχτεί ή να απορρίψει μια πρόσκληση μέσω του UI.
 */
public class FamilyItem extends RecyclerView.Adapter<FamilyItem.FamilyViewHolder> {

    private List<Invite> requestList;
    public FamilyItem(List<Invite> requestList){
        this.requestList = requestList;
    }

    public FamilyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_family_item,parent,false);
        return new FamilyViewHolder(view,requestList);
    }
    /**
     * Συνδέει τα δεδομένα μιας πρόσκλησης με τα στοιχεία της διεπαφής (ViewHolder).
     * Ορίζει τους ClickListeners για την αποδοχή ή απόρριψη της πρόσκλησης.
     * @param holder Ο ViewHolder που περιέχει τα γραφικά στοιχεία.
     * @param position Η θέση του στοιχείου στη λίστα.
     */
    public void onBindViewHolder(@NonNull FamilyItem.FamilyViewHolder holder, int position) {
        if (requestList.get(position).getSender() != null) holder.familyName.setText(requestList.get(position).getSender().getFamilyName() + "'s Family");

        holder.btnCross.setOnClickListener(v ->{
            int pos = holder.getAdapterPosition();
            DataRepository.getUser().rejectInvite(requestList.get(pos).getFamily(), holder.itemView.getContext());
            notifyItemRemoved(pos);

        });

        holder.btnTick.setOnClickListener(v ->{
            int pos = holder.getAdapterPosition();
            Member member = DataRepository.getUser();
            member.acceptInvite(requestList.get(pos), holder.itemView.getContext());
            notifyItemRemoved(pos);
        });

    }

    public int getItemCount() {
        return requestList.size();
    }

    public static class FamilyViewHolder extends RecyclerView.ViewHolder {
        TextView familyName;
        ImageView btnTick;
        ImageView btnCross;


        public FamilyViewHolder(@NonNull View itemView, List<Invite> commitList) {
            super(itemView);
            familyName = itemView.findViewById(R.id.memberName);
            btnCross = itemView.findViewById(R.id.btnCross);
            btnTick = itemView.findViewById(R.id.btnTick);


        }
    }
}