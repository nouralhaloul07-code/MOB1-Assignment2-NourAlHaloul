package com.example.androidversions;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidversions.databinding.AndroidVersionItemBinding;

import java.util.ArrayList;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.AndroidVersionViewHolder> {
    Context context;
    ArrayList<AndroidVersion> androidVersionList;

    public AndroidVersionAdapter(Context context, ArrayList<AndroidVersion> androidVersionList) {
        this.context = context;
        this.androidVersionList = androidVersionList;
    }

    @NonNull
    @Override
    public AndroidVersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        AndroidVersionItemBinding itemBinding = AndroidVersionItemBinding.inflate(LayoutInflater.from(context), parent, false);
        return new AndroidVersionViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull AndroidVersionViewHolder holder, int position) {
        AndroidVersion androidVersion = androidVersionList.get(position);
        holder.itemBinding.logoImageView.setImageResource(androidVersion.getImageResId());
        holder.itemBinding.codeNameTextView.setText(androidVersion.getCodeName());
        holder.itemBinding.versionTextView.setText(androidVersion.getVersion());
        if (position % 2 == 0) {
            holder.itemBinding.getRoot().setCardBackgroundColor(Color.WHITE);
        } else {
            holder.itemBinding.getRoot().setCardBackgroundColor(Color.parseColor("#E8F5E9"));
        }
        holder.itemBinding.getRoot().setOnClickListener(v -> {
            AndroidVersion element = androidVersionList.get(position);
            Toast.makeText(context, "You selected: " + element.getCodeName() + " (" + element.getVersion() + ")", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return androidVersionList.size();
    }

    public static class AndroidVersionViewHolder extends RecyclerView.ViewHolder {
        private final AndroidVersionItemBinding itemBinding;

        public AndroidVersionViewHolder(AndroidVersionItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
