package com.example.actividad3_alejandronuez_alejandralucas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class ReservaActivity extends AppCompatActivity {

    private Spinner spTaller;
    private RadioGroup rgModalidad;
    private RadioButton rbPresencial;
    private RadioButton rbOnline;
    private CheckBox cbMaterial;
    private CheckBox cbCertificado;
    private EditText etPlazas;
    private DatePicker dpFecha;
    private TimePicker tpHora;
    private CheckBox cbCondiciones;
    private Button btnAnterior;
    private Button btnLimpiar;
    private Button btnRevisar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserva);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        spTaller = findViewById(R.id.spTaller);
        rgModalidad = findViewById(R.id.rgModalidad);
        rbPresencial = findViewById(R.id.rbPresencial);
        rbOnline = findViewById(R.id.rbOnline);
        cbMaterial = findViewById(R.id.cbMaterial);
        cbCertificado = findViewById(R.id.cbCertificado);
        etPlazas = findViewById(R.id.etPlazas);
        dpFecha = findViewById(R.id.dpFecha);
        tpHora = findViewById(R.id.tpHora);
        cbCondiciones = findViewById(R.id.cbCondiciones);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRevisar = findViewById(R.id.btnRevisar);

        tpHora.setIs24HourView(true);

        btnAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarCampos();
            }
        });

        btnRevisar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validarYRevisar();
            }
        });

        // Cargar datos al iniciar
        cargarDatos();
    }

    // Cargar datos guardados
    private void cargarDatos() {
        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);

        int tallerPos = prefs.getInt("taller_pos", 0);
        spTaller.setSelection(tallerPos);

        String modalidad = prefs.getString("modalidad", "");
        if (modalidad.equals("Presencial")) {
            rbPresencial.setChecked(true);
        } else if (modalidad.equals("Online")) {
            rbOnline.setChecked(true);
        } else {
            rgModalidad.clearCheck();
        }

        cbMaterial.setChecked(prefs.getBoolean("material", false));
        cbCertificado.setChecked(prefs.getBoolean("certificado", false));
        cbCondiciones.setChecked(prefs.getBoolean("condiciones", false));

        int plazas = prefs.getInt("plazas", -1);
        if (plazas > 0) {
            etPlazas.setText(String.valueOf(plazas));
        } else {
            etPlazas.setText("");
        }

        if (prefs.contains("anio")) {
            int anio = prefs.getInt("anio", Calendar.getInstance().get(Calendar.YEAR));
            int mes = prefs.getInt("mes", Calendar.getInstance().get(Calendar.MONTH));
            int dia = prefs.getInt("dia", Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
            dpFecha.updateDate(anio, mes, dia);
        }

        if (prefs.contains("hora_val")) {
            int h = prefs.getInt("hora_val", 12);
            int m = prefs.getInt("minuto_val", 0);
            tpHora.setHour(h);
            tpHora.setMinute(m);
        }
    }

    // Limpiar opciones de reserva
    private void limpiarCampos() {
        spTaller.setSelection(0);
        rgModalidad.clearCheck();
        cbMaterial.setChecked(false);
        cbCertificado.setChecked(false);
        cbCondiciones.setChecked(false);
        etPlazas.setText("");
        etPlazas.setError(null);

        Calendar cal = Calendar.getInstance();
        dpFecha.updateDate(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        tpHora.setHour(12);
        tpHora.setMinute(0);

        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove("taller");
        editor.remove("taller_pos");
        editor.remove("modalidad");
        editor.remove("material");
        editor.remove("certificado");
        editor.remove("plazas");
        editor.remove("fecha");
        editor.remove("dia");
        editor.remove("mes");
        editor.remove("anio");
        editor.remove("hora");
        editor.remove("hora_val");
        editor.remove("minuto_val");
        editor.remove("condiciones");
        editor.apply();
    }

    // Validar formulario de reserva y continuar
    private void validarYRevisar() {
        if (spTaller.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Debe seleccionar un taller", Toast.LENGTH_SHORT).show();
            return;
        }

        if (rgModalidad.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Debe seleccionar una modalidad", Toast.LENGTH_SHORT).show();
            return;
        }

        String strPlazas = etPlazas.getText().toString().trim();
        int plazasVal = 0;
        try {
            plazasVal = Integer.parseInt(strPlazas);
        } catch (NumberFormatException e) {
            plazasVal = 0;
        }

        if (plazasVal < 1 || plazasVal > 10) {
            etPlazas.setError("El número de plazas debe estar entre 1 y 10");
            Toast.makeText(this, "El número de plazas debe estar entre 1 y 10", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbCondiciones.isChecked()) {
            Toast.makeText(this, "Debe aceptar las condiciones de inscripción", Toast.LENGTH_SHORT).show();
            return;
        }

        int pos = spTaller.getSelectedItemPosition();
        String tallerNom = spTaller.getSelectedItem().toString();
        String modalidadNom = rbPresencial.isChecked() ? "Presencial" : "Online";

        int dia = dpFecha.getDayOfMonth();
        int mes = dpFecha.getMonth();
        int anio = dpFecha.getYear();

        String fechaStr = (dia < 10 ? "0" : "") + dia + "/" + ((mes + 1) < 10 ? "0" : "") + (mes + 1) + "/" + anio;

        int horaVal = tpHora.getHour();
        int minutoVal = tpHora.getMinute();
        String horaStr = (horaVal < 10 ? "0" : "") + horaVal + ":" + (minutoVal < 10 ? "0" : "") + minutoVal;

        // Guardar reserva
        SharedPreferences prefs = getSharedPreferences("ReservaPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("taller", tallerNom);
        editor.putInt("taller_pos", pos);
        editor.putString("modalidad", modalidadNom);
        editor.putBoolean("material", cbMaterial.isChecked());
        editor.putBoolean("certificado", cbCertificado.isChecked());
        editor.putInt("plazas", plazasVal);
        editor.putString("fecha", fechaStr);
        editor.putInt("dia", dia);
        editor.putInt("mes", mes);
        editor.putInt("anio", anio);
        editor.putString("hora", horaStr);
        editor.putInt("hora_val", horaVal);
        editor.putInt("minuto_val", minutoVal);
        editor.putBoolean("condiciones", cbCondiciones.isChecked());
        editor.apply();

        // Abrir pantalla de resumen
        Intent intent = new Intent(ReservaActivity.this, ResumenActivity.class);
        startActivity(intent);
    }
}