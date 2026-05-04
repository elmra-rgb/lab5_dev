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

public class CelsiusFragment extends Fragment {

    private RadioGroup groupeRadioThermique;
    private RadioButton radioCversF;
    private RadioButton radioFversC;
    private EditText champSaisieThermique;
    private Button boutonConversionThermique;
    private TextView etiquetteResultatThermique;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflateur,
                             @Nullable ViewGroup conteneur,
                             @Nullable Bundle savedInstanceState) {

        View vuePrincipale = inflateur.inflate(R.layout.fragment_celsius, conteneur, false);

        groupeRadioThermique = vuePrincipale.findViewById(R.id.radioGroupThermique);
        radioCversF = vuePrincipale.findViewById(R.id.radioCversF);
        radioFversC = vuePrincipale.findViewById(R.id.radioFversC);
        champSaisieThermique = vuePrincipale.findViewById(R.id.champValeurThermique);
        boutonConversionThermique = vuePrincipale.findViewById(R.id.boutonConvertirThermique);
        etiquetteResultatThermique = vuePrincipale.findViewById(R.id.resultatThermique);

        boutonConversionThermique.setOnClickListener(v -> {
            String texteSaisi = champSaisieThermique.getText().toString();

            if (TextUtils.isEmpty(texteSaisi)) {
                Toast.makeText(getContext(), "Veuillez entrer une valeur numérique", Toast.LENGTH_SHORT).show();
                return;
            }

            double valeurOriginale = Double.parseDouble(texteSaisi);
            double valeurConvertie;

            if (radioCversF.isChecked()) {
                valeurConvertie = (valeurOriginale * 1.8) + 32;
                etiquetteResultatThermique.setText(String.format("Résultat : %.2f °F", valeurConvertie));
            } else {
                valeurConvertie = (valeurOriginale - 32) / 1.8;
                etiquetteResultatThermique.setText(String.format("Résultat : %.2f °C", valeurConvertie));
            }
        });

        return vuePrincipale;
    }
}