Voici le fichier README pour votre laboratoire, rédigé selon le format de l'exemple fourni :

---

# LAB 5 – Convertisseur Température & Distance (Fragments + Onglets) 🌡️📏

## Aperçu de l'application

Une application Android composée de deux onglets permettant de convertir des unités de mesure :
- **Onglet Thermique** : conversion entre Celsius (°C) et Fahrenheit (°F)
- **Onglet Métrique** : conversion entre Kilomètres (km) et Miles

L'application intègre également un menu de confirmation avant la fermeture via la touche Retour.

| Écran initial Thermique | Conversion C → F | Conversion F → C |
|------------------------|------------------|------------------|
| <img src="screens/pic1.png" width="200"> | <img src="screens/pic2.png" width="200"> | <img src="screens/pic3.png" width="200"> |

| Écran initial Métrique | Conversion km → miles | Conversion miles → km |
|------------------------|----------------------|----------------------|
| <img src="screens/pic4.png" width="200"> | <img src="screens/pic5.png" width="200"> | <img src="screens/pic6.png" width="200"> |

## Fonctionnalités

- **Deux onglets navigables** : Thermique (températures) et Métrique (distances)
- **Conversion Celsius ↔ Fahrenheit** : avec formule mathématique précise
- **Conversion Kilomètres ↔ Miles** : avec facteur de conversion (1 km = 0.621371 miles)
- **Sélection du sens de conversion** : via RadioButtons
- **Validation des entrées** : message d'erreur si champ vide
- **Confirmation avant fermeture** : boîte de dialogue lors de l'appui sur Retour

## Structure du projet

```
lab5_dev/
├── app/src/main/
│   ├── java/com.example.lab5_dev/
│   │   ├── MainActivity.java
│   │   ├── PageAdapter.java
│   │   ├── CelsiusFragment.java
│   │   └── KilometreFragment.java
│   └── res/
│       └── layout/
│           ├── activity_main.xml
│           ├── fragment_celsius.xml
│           └── fragment_kilometre.xml
```

## Dépendances requises

**build.gradle (Module: app)**
```gradle
dependencies {
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.viewpager2:viewpager2:1.0.0'
}
```

## Code source complet

### 1. Layout principal – `res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:orientation="vertical"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <com.google.android.material.tabs.TabLayout
        android:id="@+id/tabLayoutPrincipal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:tabIndicatorFullWidth="false"
        app:tabMode="fixed"
        app:tabGravity="fill"/>

    <androidx.viewpager2.widget.ViewPager2
        android:id="@+id/viewPagerPrincipal"
        android:layout_width="match_parent"
        android:layout_height="match_parent"/>

</LinearLayout>
```

### 2. Fragment Thermique – `res/layout/fragment_celsius.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:padding="24dp"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center_horizontal">

    <TextView
        android:text="Conversion Thermique"
        android:textStyle="bold"
        android:textSize="20sp"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="24dp"/>

    <RadioGroup
        android:id="@+id/radioGroupThermique"
        android:orientation="horizontal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center">

        <RadioButton
            android:id="@+id/radioCversF"
            android:text="Celsius → Fahrenheit"
            android:checked="true"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"/>

        <RadioButton
            android:id="@+id/radioFversC"
            android:text="Fahrenheit → Celsius"
            android:layout_marginStart="16dp"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"/>
    </RadioGroup>

    <EditText
        android:id="@+id/champValeurThermique"
        android:hint="Entrez une valeur numérique"
        android:inputType="numberDecimal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="24dp"/>

    <Button
        android:id="@+id/boutonConvertirThermique"
        android:text="Convertir"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"/>

    <TextView
        android:id="@+id/resultatThermique"
        android:text="Résultat : ---"
        android:textSize="16sp"
        android:layout_marginTop="20dp"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"/>

</LinearLayout>
```

### 3. Fragment Métrique – `res/layout/fragment_kilometre.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:padding="24dp"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center_horizontal">

    <TextView
        android:text="Conversion Métrique"
        android:textStyle="bold"
        android:textSize="20sp"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="24dp"/>

    <RadioGroup
        android:id="@+id/radioGroupMetrique"
        android:orientation="horizontal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center">

        <RadioButton
            android:id="@+id/radioKmversMiles"
            android:text="Kilomètres → Miles"
            android:checked="true"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"/>

        <RadioButton
            android:id="@+id/radioMilesversKm"
            android:text="Miles → Kilomètres"
            android:layout_marginStart="16dp"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"/>
    </RadioGroup>

    <EditText
        android:id="@+id/champValeurMetrique"
        android:hint="Entrez une valeur numérique"
        android:inputType="numberDecimal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="24dp"/>

    <Button
        android:id="@+id/boutonConvertirMetrique"
        android:text="Convertir"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"/>

    <TextView
        android:id="@+id/resultatMetrique"
        android:text="Résultat : ---"
        android:textSize="16sp"
        android:layout_marginTop="20dp"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"/>

</LinearLayout>
```

### 4. Activité principale – `MainActivity.java`

```java
package com.example.lab5_dev;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private TabLayout ongletPrincipal;
    private ViewPager2 carrouselPrincipal;
    private PageAdapter adaptateurPages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ongletPrincipal = findViewById(R.id.tabLayoutPrincipal);
        carrouselPrincipal = findViewById(R.id.viewPagerPrincipal);

        adaptateurPages = new PageAdapter(this);
        carrouselPrincipal.setAdapter(adaptateurPages);

        new TabLayoutMediator(ongletPrincipal, carrouselPrincipal,
                (tab, index) -> {
                    if (index == 0) {
                        tab.setText("Thermique");
                    } else {
                        tab.setText("Métrique");
                    }
                }
        ).attach();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setTitle("Fermeture")
                .setMessage("Souhaitez-vous vraiment fermer l'application ?")
                .setPositiveButton("Oui", (dialogue, lequel) -> finish())
                .setNegativeButton("Non", null)
                .show();
    }
}
```

### 5. Adaptateur de fragments – `PageAdapter.java`

```java
package com.example.lab5_dev;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class PageAdapter extends FragmentStateAdapter {

    public PageAdapter(@NonNull FragmentActivity activiteParent) {
        super(activiteParent);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new CelsiusFragment();
        } else {
            return new KilometreFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
```

### 6. Fragment Celsius – `CelsiusFragment.java`

```java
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
```

### 7. Fragment Kilomètre – `KilometreFragment.java`

```java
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
```

## Comment exécuter l'application

1. **Créer un projet** Android Studio avec "Empty Views Activity"
2. **Nom du projet** : `lab5_dev`
3. **Langage** : Java
4. **API minimum** : 24 (Android 7.0)
5. **Ajouter les dépendances** dans `build.gradle` (Module: app)
6. **Remplacer** les fichiers XML dans `res/layout/`
7. **Remplacer** les fichiers Java dans `java/com/example/lab5_dev/`
8. **Compiler** et exécuter sur émulateur ou appareil physique

## Fonctionnement

| Action | Résultat |
|--------|----------|
| Clic sur l'onglet "Thermique" | Affiche l'interface de conversion des températures |
| Clic sur l'onglet "Métrique" | Affiche l'interface de conversion des distances |
| Sélection "Celsius → Fahrenheit" + saisie "25" + clic "Convertir" | Affiche "Résultat : 77.00 °F" |
| Sélection "Fahrenheit → Celsius" + saisie "77" + clic "Convertir" | Affiche "Résultat : 25.00 °C" |
| Sélection "Km → Miles" + saisie "10" + clic "Convertir" | Affiche "Résultat : 6.21 miles" |
| Sélection "Miles → Km" + saisie "6.21" + clic "Convertir" | Affiche "Résultat : 10.00 kilomètres" |
| Champ vide + clic "Convertir" | Affiche un Toast : "Veuillez entrer une valeur numérique" |
| Appui sur touche Retour | Boîte de dialogue "Souhaitez-vous vraiment fermer l'application ?" |

## Formules de conversion utilisées

| Conversion | Formule |
|------------|---------|
| Celsius → Fahrenheit | `(valeur × 1.8) + 32` |
| Fahrenheit → Celsius | `(valeur - 32) / 1.8` |
| Kilomètres → Miles | `valeur × 0.621371` |
| Miles → Kilomètres | `valeur / 0.621371` |

## Points techniques abordés

- **TabLayout + ViewPager2** : navigation par onglets
- **FragmentStateAdapter** : gestion des fragments dans ViewPager2
- **TabLayoutMediator** : synchronisation des titres d'onglets
- **Fragment** : création de fragments indépendants
- **RadioGroup / RadioButton** : sélection exclusive du sens de conversion
- **AlertDialog** : boîte de dialogue de confirmation
- **onBackPressed()** : interception de la touche Retour
- **TextUtils.isEmpty()** : validation des champs de saisie
- **String.format()** : affichage avec 2 décimales
- **Toast** : messages temporaires d'erreur

---

**Auteur** : ELHEZZAM RANIA  
**Réalisé avec** : Android Studio sur MacOS Apple Silicon M2 (ARM-64 Native)
