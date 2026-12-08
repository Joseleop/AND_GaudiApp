package es.studium.gaudiapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    private static final int[] SECCIONES_PRINCIPALES = {
            R.id.nav_vida, R.id.nav_sagrada_familia, R.id.nav_otras_obras, R.id.nav_legado
    };

    private NavController navController;
    private AppBarConfiguration configuracionBarra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        configurarBarraSuperior();
        navController = obtenerControladorNavegacion();
        configurarMenuLateral();
        configurarMenuInferior();
    }

    private void configurarBarraSuperior() {
        Toolbar barraSuperior = findViewById(R.id.barra_superior);
        setSupportActionBar(barraSuperior);
    }

    private NavController obtenerControladorNavegacion() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.contenedor_secciones);
        assert navHostFragment != null;
        return navHostFragment.getNavController();
    }

    private void configurarMenuLateral() {
        NavigationView menuLateral = findViewById(R.id.menu_lateral);
        if (menuLateral == null) {
            return;
        }
        DrawerLayout cajonMenuLateral = findViewById(R.id.cajon_menu_lateral);
        configuracionBarra = new AppBarConfiguration.Builder(SECCIONES_PRINCIPALES)
                .setOpenableLayout(cajonMenuLateral)
                .build();
        NavigationUI.setupActionBarWithNavController(this, navController, configuracionBarra);
        NavigationUI.setupWithNavController(menuLateral, navController);
    }

    private void configurarMenuInferior() {
        BottomNavigationView menuInferior = findViewById(R.id.menu_inferior);
        if (menuInferior == null) {
            return;
        }
        configuracionBarra = new AppBarConfiguration.Builder(SECCIONES_PRINCIPALES).build();
        NavigationUI.setupActionBarWithNavController(this, navController, configuracionBarra);
        NavigationUI.setupWithNavController(menuInferior, navController);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.overflow, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int idOpcion = item.getItemId();
        if (idOpcion == R.id.opcion_alta) {
            mostrarMensaje(R.string.mensaje_alta);
        } else if (idOpcion == R.id.opcion_baja) {
            mostrarMensaje(R.string.mensaje_baja);
        } else if (idOpcion == R.id.opcion_modificacion) {
            mostrarMensaje(R.string.mensaje_modificacion);
        }
        return super.onOptionsItemSelected(item);
    }

    private void mostrarMensaje(int mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }


    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, configuracionBarra)
                || super.onSupportNavigateUp();
    }
}
