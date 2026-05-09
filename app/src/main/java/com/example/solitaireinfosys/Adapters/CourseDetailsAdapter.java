package com.example.solitaireinfosys.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.example.solitaireinfosys.CourseDetailsActivity;
import com.example.solitaireinfosys.Models.CourseDetailsModel;
import com.example.solitaireinfosys.R;

import java.util.ArrayList;

public class CourseDetailsAdapter extends RecyclerView.Adapter<CourseDetailsAdapter.ViewHolder> {

    ArrayList<CourseDetailsModel> courses = new ArrayList<>();
    Context context;
    public CourseDetailsAdapter(ArrayList<CourseDetailsModel> courseModel,Context context){
        this.courses = courseModel;
        this.context = context;
    }

    @NonNull
    @Override
    public CourseDetailsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.course_details_card,parent,false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull CourseDetailsAdapter.ViewHolder holder, int position) {
        holder.trainer.setText(courses.get(position).getTrainer());
        holder.module.setText(courses.get(position).getModule());
        holder.duration.setText(courses.get(position).getDuration());
        holder.viewMore.setOnClickListener(view -> {
            CourseDetailsModel model = courses.get(position);
            Intent intent = new Intent(context, CourseDetailsActivity.class);

            intent.putExtra("title", model.getModule());
            intent.putExtra("trainer", model.getTrainer());
            intent.putExtra("duration", model.getDuration());
            intent.putExtra("description", model.getModule());

            context.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView trainer, module, duration;
        AppCompatButton viewMore;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            trainer = itemView.findViewById(R.id.trainer);
            viewMore = itemView.findViewById(R.id.viewMore);
            module = itemView.findViewById(R.id.module);
            duration = itemView.findViewById(R.id.duration);
        }
    }
}
