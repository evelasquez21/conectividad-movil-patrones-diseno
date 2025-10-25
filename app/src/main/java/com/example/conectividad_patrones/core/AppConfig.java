package com.example.conectividad_patrones.core;

public class AppConfig {
    // aseguramos que los cambios sean visibles entre hilos
    private static volatile AppConfig instance;

    // variables de configuración
    private String currency = "GTQ";
    // El impuesto del IVA
    private double taxPercentage = 0.12;

    private AppConfig(){
        if (instance != null){
            throw new RuntimeException("Ya se ha instanciado la clase");
        }
    }

    public static AppConfig getInstance() {
        // Double-Check Locking (DCL)
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    // Inicio getters y Setters

    public static void setInstance(AppConfig instance) {
        AppConfig.instance = instance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getTaxPercentage() {
        return taxPercentage;
    }

    public void setTaxPercentage(double taxPercentage) {
        this.taxPercentage = taxPercentage;
    }
}
