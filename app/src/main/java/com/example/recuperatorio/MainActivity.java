package com.example.recuperatorio;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.recuperatorio.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        viewModel.getResultado().observe(this, resultado -> binding.tvResultado.setText(resultado));
        viewModel.getHabilitarDolar().observe(this, habilitar -> binding.etDolares.setEnabled(habilitar));
        viewModel.getHabilitarEuro().observe(this, habilitar -> binding.etEuros.setEnabled(habilitar));
        viewModel.getRadioSeleccionado().observe(this, radioId -> binding.radioGroup.check(radioId));

        binding.radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            viewModel.monedaSeleccionada(checkedId);
        });

        binding.btCambiar.setOnClickListener(v -> {
            String dolar = binding.etDolares.getText().toString();
            String euro = binding.etEuros.getText().toString();
            viewModel.convertir(dolar, euro);
        });

        viewModel.monedaSeleccionada(binding.radioGroup.getCheckedRadioButtonId());
    }

}