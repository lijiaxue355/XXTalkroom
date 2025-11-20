package com.example.talkroom;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import java.text.FieldPosition;

public class fragmentnewname extends Fragment {
    Idchoose idchoose;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View inflate = inflater.inflate(R.layout.fragmentgainame, container, false);
        Button button = (Button) inflate.findViewById(R.id.et_bt_sure);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText rt = (EditText) inflate.findViewById(R.id.et_newname);
                if(rt.getText().toString()!=null && !rt.getText().toString().equals("")){
                    Log.d("ddd","ff");
                    idchoose.name(rt.getText().toString());
                }
                FragmentManager manager =getActivity().getSupportFragmentManager();
                FragmentTransaction begun = manager.beginTransaction();
                begun.hide(fragmentnewname.this);
                begun.commit();
            }
        });
         return inflate;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        idchoose = (Idchoose)context;
    }
}
