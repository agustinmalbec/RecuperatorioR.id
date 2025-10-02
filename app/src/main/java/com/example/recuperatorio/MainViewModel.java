package com.example.recuperatorio;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class MainViewModel extends AndroidViewModel {

    private MutableLiveData<String> resultado;
    public LiveData<String> getResultado() {
        if (resultado == null){
            resultado = new MutableLiveData<>();
        }
        return resultado;
    }
    private MutableLiveData<Integer> radioSeleccionado;
    public LiveData<Integer> getRadioSeleccionado() {
        if (radioSeleccionado == null){
            radioSeleccionado = new MutableLiveData<>();
        }
        return radioSeleccionado;
    }
    private MutableLiveData<Boolean> habilitarDolar;
    public LiveData<Boolean> getHabilitarDolar() {
        if (habilitarDolar == null){
            habilitarDolar = new MutableLiveData<>();
        }
        return habilitarDolar;
    }
    private MutableLiveData<Boolean> habilitarEuro;
    public LiveData<Boolean> getHabilitarEuro() {
        if (habilitarEuro == null){
            habilitarEuro = new MutableLiveData<>();
        }
        return habilitarEuro;
    }

    public void monedaSeleccionada(int radioId) {
        radioSeleccionado.setValue(radioId);
        habilitarDolar.setValue(radioId == R.id.rbDolaresAeuros || radioId != R.id.rbEurosAdolares);
        habilitarEuro.setValue(radioId == R.id.rbEurosAdolares || radioId != R.id.rbDolaresAeuros);
    }

    public MainViewModel(@NonNull Application application) {
        super(application);
    }

    public void convertir(String dolar, String euro) {
        Integer seleccion = radioSeleccionado.getValue();

        String moneda = (seleccion == R.id.rbDolaresAeuros) ? dolar : euro;
        double conversion = (seleccion == R.id.rbDolaresAeuros) ? 0.85 : 1.17;
        String monedaDestino = (seleccion == R.id.rbDolaresAeuros) ? "euros" : "dólares";

        if (moneda == null || moneda.trim().isEmpty()) {
            resultado.setValue("Ingrese un valor en " + (monedaDestino.equals("euros") ? "dólares" : "euros"));
            return;
        }

        try {
            double monto = Double.parseDouble(moneda.trim());
            double convertido = monto * conversion;
            resultado.setValue(convertido + " " + monedaDestino);
        } catch (NumberFormatException e) {
            resultado.setValue("Valor en " + (monedaDestino.equals("euros") ? "dólares" : "euros") + " inválido");
        }
    }
}
