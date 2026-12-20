package com.example.androidversions;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.androidversions.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding;
    boolean sortedAlphabetically = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<AndroidVersion> androidVersionList = new ArrayList<>();
        androidVersionList.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0 - 2.1"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2 - 2.2.3"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_ice_cream_sandwich, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4 - 4.4.4"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0 - 5.1.1"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0 - 7.1.2"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0 - 8.1"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_pie, "Pie", "9"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_10, "Android 10 (Q)", "10"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_11, "Android 11 (R)", "11"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_12, "Android 12 (S)", "12"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_13, "Android 13 (Tiramisu)", "13"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_14, "Android 14 (Upside Down Cake)", "14"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_15, "Android 15 (Vanilla Ice Cream)", "15"));
        androidVersionList.add(new AndroidVersion(R.drawable.ic_android_16, "Android 16 (Baklava)", "16"));

        AndroidVersionAdapter adapter = new AndroidVersionAdapter(this, androidVersionList);
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));

        mainBinding.sortButton.setOnClickListener(v -> {
            if (!sortedAlphabetically) {
                androidVersionList.sort(Comparator.comparing(AndroidVersion::getCodeName));
                Toast.makeText(this, "Sorted A-Z", Toast.LENGTH_SHORT).show();
            } else {
                androidVersionList.sort((a, b) -> Double.compare(
                        Double.parseDouble(b.getVersion().split(" ")[0]),
                        Double.parseDouble(a.getVersion().split(" ")[0])));
                Toast.makeText(this, "Sorted by version", Toast.LENGTH_SHORT).show();
            }
            sortedAlphabetically = !sortedAlphabetically;
            adapter.notifyDataSetChanged();
            mainBinding.recyclerView.smoothScrollToPosition(0);
        });
    }
}
