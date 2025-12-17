package com.eladnani_elmehdi.myapplication;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
public class DetailsNoteActivity extends AppCompatActivity {
    private TextView tvNomDetail, tvDescDetail, tvDateDetail, tvPrioriteDetail;
    private Button btnRetour;
    private ImageView imageViewDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        tvNomDetail = findViewById(R.id.tvNomDetail);
        tvDescDetail = findViewById(R.id.tvDescDetail);
        tvDateDetail = findViewById(R.id.tvDateDetail);
        tvPrioriteDetail = findViewById(R.id.tvPrioriteDetail);
        btnRetour = findViewById(R.id.btnRetour);
        imageViewDetail = findViewById(R.id.imageViewDetail);

        // Récupérer la note passée par Intent
        Note note = (Note) getIntent().getSerializableExtra("note");

        if (note != null) {
            tvNomDetail.setText("Nom: " + note.getNom());
            tvDescDetail.setText("Description: " + note.getDescription());
            tvDateDetail.setText("Date: " + note.getDate());
            tvPrioriteDetail.setText("Priorité: " + note.getPriorite());

            // Afficher la photo si elle existe
            if (note.getPhotoPath() != null && !note.getPhotoPath().isEmpty()) {
                Bitmap bitmap = BitmapFactory.decodeFile(note.getPhotoPath());
                imageViewDetail.setImageBitmap(bitmap);
                imageViewDetail.setVisibility(View.VISIBLE);
            }
        }

        // Bouton Retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}