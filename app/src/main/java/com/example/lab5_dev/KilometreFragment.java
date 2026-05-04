package com.example.lab5_dev;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class KilometreFragment extends Fragment {

    private RadioGroup groupeRadioMetrique;
    private RadioButton radioKmversMiles;
    private RadioButton radioMilesversKm;
    private EditText champSaisieMetrique;
    private Button boutonConversionMetrique;
    private TextView etiquetteResultatMetrique;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflateur,
                             @Nullable ViewGroup conteneur,
                             @Nullable Bundle savedInstanceState) {

        View vuePrincipale = inflateur.inflate(R.layout.fragment_kilometre, conteneur, false);

        groupeRadioMetrique = vuePrincipale.findViewById(R.id.radioGroupMetrique);
        radioKmversMiles = vuePrincipale.findViewById(R.id.radioKmversMiles);
        radioMilesversKm = vuePrincipale.findViewById(R.id.radioMilesversKm);
        champSaisieMetrique = vuePrincipale.findViewById(R.id.champValeurMetrique);
        boutonConversionMetrique = vuePrincipale.findViewById(R.id.boutonConvertirMetrique);
        etiquetteResultatMetrique = vuePrincipale.findViewById(R.id.resultatMetrique);

        boutonConversionMetrique.setOnClickListener(v -> {
            String texteSaisi = champSaisieMetrique.getText().toString();

            if (TextUtils.isEmpty(texteSaisi)) {
                Toast.makeText(getContext(), "Veuillez entrer une valeur numérique", Toast.LENGTH_SHORT).show();
                return;
            }

            double valeurOriginale = Double.parseDouble(texteSaisi);
            double valeurConvertie;

            if (radioKmversMiles.isChecked()) {
                valeurConvertie = valeurOriginale * 0.621371;
                etiquetteResultatMetrique.setText(String.format("Résultat : %.2f miles", valeurConvertie));
            } else {
                valeurConvertie = valeurOriginale / 0.621371;
                etiquetteResultatMetrique.setText(String.format("Résultat : %.2f kilomètres", valeurConvertie));
            }
        });

        return vuePrincipale;
    }
}