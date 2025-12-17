package com.eladnani_elmehdi.myapplication;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Note> notes;

    public NoteAdapter(Context context, ArrayList<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.item_note, parent, false);
        }

        Note note = notes.get(position);

        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvDate = convertView.findViewById(R.id.tvDate);
        TextView tvPriorite = convertView.findViewById(R.id.tvPriorite);

        tvNom.setText(note.getNom());
        tvDate.setText(note.getDate());
        tvPriorite.setText(note.getPriorite());

        // Couleur selon la priorité
        int couleur;
        switch (note.getPriorite()) {
            case "Haute":
                couleur = Color.parseColor("#FF6B6B");
                break;
            case "Moyenne":
                couleur = Color.parseColor("#FFA500");
                break;
            default:
                couleur = Color.parseColor("#4CAF50");
                break;
        }
        convertView.setBackgroundColor(couleur);

        return convertView;
    }
}