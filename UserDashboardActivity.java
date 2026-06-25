package com.example.chronovaapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;

import com.example.chronovaapp.adapters.AllArtworksAdapter;
import com.example.chronovaapp.adapters.CategoryAdapter;
import com.example.chronovaapp.adapters.FeaturedArtworkAdapter;
import com.example.chronovaapp.models.Artwork;
import com.example.chronovaapp.models.Category;

import java.util.ArrayList;
import java.util.List;

public class UserDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        // These methods connect your RecyclerViews to the adapters and the unique data
        setupFeaturedRecyclerView();
        setupCategoriesRecyclerView();
        setupAllArtworksRecyclerView();
    }

    private void setupFeaturedRecyclerView() {
        RecyclerView featuredRecyclerView = findViewById(R.id.recycler_view_featured);
        featuredRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        FeaturedArtworkAdapter adapter = new FeaturedArtworkAdapter(getFeaturedArtworks());
        featuredRecyclerView.setAdapter(adapter);
    }

    private void setupCategoriesRecyclerView() {
        RecyclerView categoriesRecyclerView = findViewById(R.id.recycler_view_categories);
        categoriesRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        CategoryAdapter adapter = new CategoryAdapter(getCategories());
        categoriesRecyclerView.setAdapter(adapter);
    }

    private void setupAllArtworksRecyclerView() {
        RecyclerView allArtworksRecyclerView = findViewById(R.id.recycler_view_all_artworks);
        allArtworksRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        allArtworksRecyclerView.setNestedScrollingEnabled(false);
        AllArtworksAdapter adapter = new AllArtworksAdapter(getAllArtworks());
        allArtworksRecyclerView.setAdapter(adapter);
    }

    // --- THIS IS THE CORRECTED DATA SECTION ---
    // Notice how each line has a different Title, Artist, Price, and R.drawable...

    private List<Artwork> getFeaturedArtworks() {
        List<Artwork> artworks = new ArrayList<>();
        // This list now uses the first 5 unique artworks
        artworks.add(new Artwork("Girl with a Pearl Earring", "Johannes Vermeer", "$950", R.drawable.artwork1));
        artworks.add(new Artwork("The Starry Night", "Vincent van Gogh", "$1200", R.drawable.artwork2));
        artworks.add(new Artwork("Mona Lisa", "Leonardo da Vinci", "$2500", R.drawable.artwork3));
        artworks.add(new Artwork("The Persistence of Memory", "Salvador Dalí", "$850", R.drawable.artwork4));
        artworks.add(new Artwork("The Scream", "Edvard Munch", "$1100", R.drawable.artwork5));
        return artworks;
    }

    private List<Category> getCategories() {
        List<Category> categories = new ArrayList<>();
        // This list of unique categories is correct
        categories.add(new Category("All"));
        categories.add(new Category("Paintings"));
        categories.add(new Category("Sculpture"));
        categories.add(new Category("Digital Art"));
        categories.add(new Category("Photography"));
        categories.add(new Category("Street Art"));
        categories.add(new Category("Abstract Art"));
        categories.add(new Category("Charcoal Art"));
        categories.add(new Category("Historical Art"));
        return categories;
    }

    private List<Artwork> getAllArtworks() {
        List<Artwork> artworks = new ArrayList<>();
        // This list is now populated with 10 unique artworks
        artworks.add(new Artwork("Girl with a Pearl Earring", "Johannes Vermeer", "$950", R.drawable.artwork1));
        artworks.add(new Artwork("The Starry Night", "Vincent van Gogh", "$1200", R.drawable.artwork2));
        artworks.add(new Artwork("Mona Lisa", "Leonardo da Vinci", "$2500", R.drawable.artwork3));
        artworks.add(new Artwork("The Persistence of Memory", "Salvador Dalí", "$850", R.drawable.artwork4));
        artworks.add(new Artwork("The Scream", "Edvard Munch", "$1100", R.drawable.artwork5));
        artworks.add(new Artwork("American Gothic", "Grant Wood", "$780", R.drawable.artwork6));
        artworks.add(new Artwork("The Night Watch", "Rembrandt van Rijn", "$1800", R.drawable.artwork7));
        artworks.add(new Artwork("Guernica", "Pablo Picasso", "$2200", R.drawable.artwork8));
        artworks.add(new Artwork("The Kiss", "Gustav Klimt", "$1500", R.drawable.artwork9));
        artworks.add(new Artwork("The Birth of Venus", "Sandro Botticelli", "$1900", R.drawable.artwork10));
        return artworks;
    }
}