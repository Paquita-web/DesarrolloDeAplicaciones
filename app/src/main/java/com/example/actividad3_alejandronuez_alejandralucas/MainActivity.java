package com.example.actividad3_alejandronuez_alejandralucas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etCorreo;
    private EditText etTelefono;
    private Switch swNotificaciones;
    private CheckBox cbInformacion;
    private Button btnContinuar;
    private Button btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbInformacion = findViewById(R.id.cbInformacion);
        btnContinuar = findViewById(R.id.btnContinuar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarCampos();
            }
        });

        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validarYContinuar();
            }
        });

        // Cargar datos al iniciar
        cargarDatos();
    }

    // Cargar datos guardados
    private void cargarDatos() {
        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);
        etNombre.setText(prefs.getString("nombre", ""));
        etCorreo.setText(prefs.getString("correo", ""));
        etTelefono.setText(prefs.getString("telefono", ""));
        swNotificaciones.setChecked(prefs.getBoolean("notificaciones", false));
        cbInformacion.setChecked(prefs.getBoolean("informacion", false));
    }

    // Limpiar campos y SharedPreferences
    private void limpiarCampos() {
        etNombre.setText("");
        etCorreo.setText("");
        etTelefono.setText("");
        swNotificaciones.setChecked(false);
        cbInformacion.setChecked(false);

        etNombre.setError(null);
        etCorreo.setError(null);
        etTelefono.setError(null);

        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove("nombre");
        editor.remove("correo");
        editor.remove("telefono");
        editor.remove("notificaciones");
        editor.remove("informacion");
        editor.apply();
    }

    // Validar formulario y guardar
    private void validarYContinuar() {
        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        boolean esValido = true;

        if (nombre.isEmpty()) {
            etNombre.setError("El nombre es obligatorio");
            esValido = false;
        }

        if (correo.isEmpty()) {
            etCorreo.setError("El correo es obligatorio");
            esValido = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("El correo debe tener un formato válido");
            esValido = false;
        }

        if (telefono.isEmpty()) {
            etTelefono.setError("El teléfono es obligatorio");
            esValido = false;
        }

        if (!esValido) {
            Toast.makeText(this, "Por favor, corrija los errores en el formulario", Toast.LENGTH_SHORT).show();
            return;
        }

        // Guardar datos personales
        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("nombre", nombre);
        editor.putString("correo", correo);
        editor.putString("telefono", telefono);
        editor.putBoolean("notificaciones", swNotificaciones.isChecked());
        editor.putBoolean("informacion", cbInformacion.isChecked());
        editor.apply();

        // Abrir pantalla de reserva
        Intent intent = new Intent(MainActivity.this, ReservaActivity.class);
        startActivity(intent);
    }
}