package com.example.talkroom;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.talkroom.databinding.ChooseBinding;

public class IdFragment extends Fragment implements View.OnClickListener {
   ChooseBinding binding;
   Idchoose idchoose;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ChooseBinding.inflate(inflater, container, false);
        binding.btSix.setOnClickListener(this);
        binding.btFive.setOnClickListener(this);
        binding.btFour.setOnClickListener(this);
        binding.btSec.setOnClickListener(this);
        binding.btFir.setOnClickListener(this);
        binding.btThr.setOnClickListener(this);
        return  binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        idchoose = (Idchoose) context;
    }

    @Override
    public void onClick(View view) {
        if(view.getId()==binding.btFir.getId()){
          idchoose.idchoose(R.drawable.id1);
        }else if(view.getId()==binding.btSec.getId()){
            idchoose.idchoose(R.drawable.id2);
        }else if(view.getId()==binding.btThr.getId()){
            idchoose.idchoose(R.drawable.id5);
        }
        else if(view.getId()==binding.btFour.getId()){
            idchoose.idchoose(R.drawable.id4);
        }else if(view.getId()==binding.btFive.getId()){
            idchoose.idchoose(R.drawable.idpicture);
        }else if(view.getId()==binding.btSix.getId()){
            idchoose.idchoose(R.drawable.id3);
        }
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction begun = manager.beginTransaction();
        begun.hide(this);
        begun.commit();

    }
}
