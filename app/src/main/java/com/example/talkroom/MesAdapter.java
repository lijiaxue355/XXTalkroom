package com.example.talkroom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MesAdapter extends RecyclerView.Adapter<MesAdapter.myholder> {
    private List<Msg>  list;
    public  MesAdapter(List<Msg> list1){
        list = list1;
    }

    @NonNull
    @Override
    public myholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
         View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recy_item, parent, false);
        return new myholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myholder holder, int position) {
           Msg msg = list.get(position);
           if(msg.getType()==Msg.TYPE_SENT){
               holder.ltright.setVisibility(View.VISIBLE);
               holder.ltleft.setVisibility(View.GONE);
               holder.rightcontent.setText(msg.getContent());
               holder.righttime.setText(msg.getTime());
               holder.rightname.setText(msg.getName());
               holder.rightid.setImageResource(msg.getId());

           }else{
               holder.ltright.setVisibility(View.GONE);
               holder.ltleft.setVisibility(View.VISIBLE);
               holder.leftcontent.setText(msg.getContent());
               holder.lefttime.setText(msg.getTime());
               holder.leftname.setText(msg.getName());
               holder.leftid.setImageResource(msg.getId());
           }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class  myholder extends RecyclerView.ViewHolder{
        TextView leftcontent;
        ConstraintLayout ltleft;
        ConstraintLayout ltright;
        TextView leftname;
        TextView lefttime;
        ImageView leftid;
        TextView rightcontent;
        TextView rightname;
        TextView righttime;
        ImageView rightid;
        public myholder(@NonNull View itemView) {
            super(itemView);
            leftcontent = (TextView)itemView.findViewById(R.id.tv_left);
            rightcontent = (TextView)itemView.findViewById(R.id.tv_right);
            ltleft = (ConstraintLayout) itemView.findViewById(R.id.new_layout_left);
            ltright = (ConstraintLayout) itemView.findViewById(R.id.new_layout_right);
            leftname = (TextView) itemView.findViewById(R.id.tv_nameleft);
            rightname = (TextView)itemView.findViewById(R.id.tv_nameright);
            lefttime = (TextView) itemView.findViewById(R.id.tv_timeleft);
            righttime = (TextView)itemView.findViewById(R.id.tv_timeright);
            leftid = (ImageView) itemView.findViewById(R.id.iv_left);
            rightid = (ImageView) itemView.findViewById(R.id.iv_right);
        }
    }











}
