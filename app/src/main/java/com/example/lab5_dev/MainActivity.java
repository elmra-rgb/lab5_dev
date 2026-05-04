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