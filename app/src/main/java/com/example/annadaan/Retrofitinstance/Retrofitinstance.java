package com.example.annadaan.Retrofitinstance;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Retrofitinstance {

private static Retrofit retrofit;
final static String url="http://10.0.2.2/AnnadaanApis/";

public static Retrofit getInstance(){
    if (retrofit == null) {

        Gson gson = new GsonBuilder().create();

        retrofit = new Retrofit.Builder()
                .baseUrl(url)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();
    }
    return retrofit;


}

}
