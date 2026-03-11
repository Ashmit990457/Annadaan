package com.example.annadaan.network;

import android.content.Context;

import com.example.annadaan.utils.SessionManager;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Retrofit Client Instance
 * Singleton pattern for API client management
 */
public class RetrofitClient {

    private static RetrofitClient instance;
    private static final String BASE_URL = "http://10.0.2.2:3000/"; // For emulator
    // For real device, use: "http://YOUR_IP:3000/"

    private Retrofit retrofit;
    private ApiService apiService;
    private Context context;

    private RetrofitClient(Context context) {
        this.context = context.getApplicationContext();
        initRetrofit();
    }

    public static synchronized RetrofitClient getInstance(Context context) {
        if (instance == null) {
            instance = new RetrofitClient(context);
        }
        return instance;
    }

    private void initRetrofit() {
        // Logging interceptor for debugging
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        // Auth interceptor to add JWT token
        Interceptor authInterceptor = new Interceptor() {
            @Override
            public Response intercept(Chain chain) throws IOException {
                Request original = chain.request();
                Request.Builder requestBuilder = original.newBuilder();

                // Add JWT token if available
                SessionManager sessionManager = SessionManager.getInstance(context);
                String token = sessionManager.getToken();
                if (token != null && !token.isEmpty()) {
                    requestBuilder.header("Authorization", "Bearer " + token);
                }

                // Add common headers
                requestBuilder.header("Content-Type", "application/json");
                requestBuilder.header("Accept", "application/json");

                Request request = requestBuilder.build();
                return chain.proceed(request);
            }
        };

        // OkHttp client configuration
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(authInterceptor)
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();

        // Retrofit instance
        retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);
    }

    public ApiService getApiService() {
        return apiService;
    }

    public void setBaseUrl(String baseUrl) {
        retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(retrofit.callFactory() instanceof OkHttpClient ?
                        (OkHttpClient) retrofit.callFactory() : new OkHttpClient())
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);
    }
}

