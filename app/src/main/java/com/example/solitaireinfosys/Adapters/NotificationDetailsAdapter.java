package com.example.solitaireinfosys.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.solitaireinfosys.Models.notificationDetailsModel;
import com.example.solitaireinfosys.R;

import java.util.ArrayList;
import java.util.zip.Inflater;

public class NotificationDetailsAdapter extends RecyclerView.Adapter<NotificationDetailsAdapter.ViewHolder>
  {

      ArrayList<notificationDetailsModel> notifications = new ArrayList<>();
      public NotificationDetailsAdapter(ArrayList<notificationDetailsModel> notificationModel){
          this.notifications = notificationModel;
      }

      @NonNull
      @Override
      public NotificationDetailsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
          View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_details_card,parent,false);
          ViewHolder holder = new ViewHolder(view);
          return holder;
      }

      @Override
      public void onBindViewHolder(@NonNull NotificationDetailsAdapter.ViewHolder holder, int position) {
          holder.trainerName.setText(notifications.get(position).getTrainer());
          holder.messageTitle.setText(notifications.get(position).getMessageTitle());
          holder.date.setText(notifications.get(position).getDate());
         // holder.msgType.setText(notifications.get(position).getMsgType());
        //  holder.module.setText(notifications.get(position).getModule());
      }

      @Override
      public int getItemCount() {
          return notifications.size();
      }

      public class ViewHolder extends RecyclerView.ViewHolder {
          TextView trainerName, messageTitle, date, msgType, module;
          public ViewHolder(@NonNull View itemView) {
              super(itemView);
              trainerName = itemView.findViewById(R.id.trainerName);
              messageTitle = itemView.findViewById(R.id.messageTitle);
              date = itemView.findViewById(R.id.date);
             // msgType = itemView.findViewById(R.id.msgType);
            //  module = itemView.findViewById(R.id.module);
          }
      }
  }
