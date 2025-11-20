package com.example.basededatos;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBSalar extends SQLiteOpenHelper {

    //Constructor de la clase
    public DBSalar(@Nullable Context context) {

//Invocar al constructor de la clase padre
        super(context, "Salar.db", null, 4);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {



        //  Tabla Empresas
        db.execSQL("CREATE TABLE Empresas (" +
                "idEmpresa INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "descripcion TEXT," +
                "telefono TEXT," +
                "ubicacion TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Eliminar tablas antiguas

        db.execSQL("DROP TABLE IF EXISTS Empresas");
        onCreate(db);
    }
}