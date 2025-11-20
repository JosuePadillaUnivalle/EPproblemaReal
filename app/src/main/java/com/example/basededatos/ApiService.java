package com.example.basededatos;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.DELETE;
import retrofit2.http.Path;
import java.util.List;

public interface ApiService {
    

    
    // Endpoints de Empresas
    @GET("empresas")
    Call<List<Empresa>> obtenerEmpresas();
    
    @POST("empresas")
    Call<Empresa> crearEmpresa(@Body Empresa empresa);
    

}

