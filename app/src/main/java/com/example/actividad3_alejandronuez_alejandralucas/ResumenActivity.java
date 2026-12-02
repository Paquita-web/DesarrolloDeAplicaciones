package com.example.actividad3_alejandronuez_alejandralucas;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResumenActivity extends AppCompatActivity {

    private TextView tvNombre;
    private TextView tvCorreo;
    private TextView tvTelefono;
    private TextView tvNotificaciones;
    private TextView tvInformacion;
    private TextView tvTaller;
    private TextView tvModalidad;
    private TextView tvPlazas;
    private TextView tvMaterial;
    private TextView tvCertificado;
    private TextView tvFecha;
    private TextView tvHora;
    private Button btnVolver;
    private Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        tvNombre = findViewById(R.id.tvNombre);
        tvCorreo = findViewById(R.id.tvCorreo);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvNotificaciones = findViewById(R.id.tvNotificaciones);
        tvInformacion = findViewById(R.id.tvInformacion);
        tvTaller = findViewById(R.id.tvTaller);
        tvModalidad = findViewById(R.id.tvModalidad);
        tvPlazas = findViewById(R.id.tvPlazas);
        tvMaterial = findViewById(R.id.tvMaterial);
        tvCertificado = findViewById(R.id.tvCertificado);
        tvFecha = findViewById(R.id.tvFecha);
        tvHora = findViewById(R.id.tvHora);
        btnVolver = findViewById(R.id.btnVolver);
        btnEnviar = findViewById(R.id.btnEnviar);

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ResumenActivity.this, "Reserva enviada correctamente", Toast.LENGTH_SHORT).show();
            }
        });

        // Cargar datos al iniciar
        cargarResumen();
    }

    // Mostrar el resumen de los datos guardados
    private void cargarResumen() {
        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);

        tvNombre.setText("Nombre: " + prefs.getString("nombre", ""));
        tvCorreo.setText("Correo: " + prefs.getString("correo", ""));
        tvTelefono.setText("Teléfono: " + prefs.getString("telefono", ""));
        tvNotificaciones.setText("Notificaciones: " + (prefs.getBoolean("notificaciones", false) ? "Activadas" : "Desactivadas"));
        tvInformacion.setText("Información de talleres: " + (prefs.getBoolean("informacion", false) ? "Sí" : "No"));

        tvTaller.setText("Taller: " + prefs.getString("taller", ""));
        tvModalidad.setText("Modalidad: " + prefs.getString("modalidad", ""));
        tvPlazas.setText("Plazas: " + prefs.getInt("plazas", 0));
        tvMaterial.setText("Material: " + (prefs.getBoolean("material", false) ? "Sí" : "No"));
        tvCertificado.setText("Certificado: " + (prefs.getBoolean("certificado", false) ? "Sí" : "No"));
        tvFecha.setText("Fecha: " + prefs.getString("fecha", ""));
        tvHora.setText("Hora: " + prefs.getString("hora", ""));
    }
}