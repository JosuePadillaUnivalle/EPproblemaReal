package com.example.basededatos;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private DBSalar dbHelper;
    private SQLiteDatabase db;
    private EmpresaDAO empresaDAO;
    private EmpresaAdapter empresaAdapter;

    private TextInputEditText etNombre, etDescripcion, etTelefono, etUbicacion;
    private MaterialButton btnGuardar, btnActualizarLista;
    private RecyclerView recyclerView;
    private TextView tvEmptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar base de datos
        dbHelper = new DBSalar(this);
        db = dbHelper.getWritableDatabase();
        empresaDAO = new EmpresaDAO(db);

        // Inicializar vistas
        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        etTelefono = findViewById(R.id.etTelefono);
        etUbicacion = findViewById(R.id.etUbicacion);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnActualizarLista = findViewById(R.id.btnActualizarLista);
        recyclerView = findViewById(R.id.recyclerView);
        tvEmptyState = findViewById(R.id.tvEmptyState);

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Configurar listeners
        btnGuardar.setOnClickListener(v -> guardarEmpresa());
        btnActualizarLista.setOnClickListener(v -> cargarEmpresas());

        // Cargar datos iniciales
        cargarEmpresas();
    }

    private void guardarEmpresa() {
        String nombre = etNombre.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String ubicacion = etUbicacion.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombre.setError("El nombre es obligatorio");
            return;
        }

        long id = empresaDAO.insertarEmpresa(nombre, descripcion, telefono, ubicacion);

        if (id != -1) {
            Toast.makeText(this, "Empresa guardada con éxito", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarEmpresas();
        } else {
            Toast.makeText(this, "Error al guardar la empresa", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarEmpresas() {
        Cursor cursor = empresaDAO.obtenerTodasEmpresas();
        
        if (cursor != null && cursor.getCount() > 0) {
            if (empresaAdapter == null) {
                empresaAdapter = new EmpresaAdapter(cursor);
                recyclerView.setAdapter(empresaAdapter);
            } else {
                empresaAdapter.swapCursor(cursor);
            }
            tvEmptyState.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        } else {
            tvEmptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        }
    }

    private void limpiarCampos() {
        etNombre.setText("");
        etDescripcion.setText("");
        etTelefono.setText("");
        etUbicacion.setText("");
        etNombre.requestFocus();
    }

    @Override
    protected void onDestroy() {
        db.close();
        super.onDestroy();
    }
}
