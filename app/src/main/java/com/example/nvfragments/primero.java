package com.example.nvfragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class primero extends Fragment implements View.OnClickListener {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_primero, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button botoncito = view.findViewById(R.id.btnatras);
        botoncito.setOnClickListener(this);

        Button boton = view.findViewById(R.id.btnadelante2);
        boton.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String cadenitas = ((Button)v).getText().toString();
        if (cadenitas.equals("atras")){
            Navigation.findNavController(v).navigate(R.id.principal);
        } else
            if (cadenitas.equals("adelante")){
                Navigation.findNavController(v).navigate(R.id.segundo);
            }
    }
}