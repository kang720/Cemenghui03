package com.example.cemenghui03.adpter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.cemenghui03.R;
import com.example.cemenghui03.entity.Item4;

import java.util.List;

public class MyDongTaiAdapter extends BaseListAdapter<Item4> {

    public MyDongTaiAdapter(List<Item4> item4List, Context context) {
        super(context, item4List);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView=layoutInflater.inflate(R.layout.dongtai_item,parent,false);
        Item4 item4 = data.get(position);
        ImageView img = convertView.findViewById(R.id.dongtai_img);
        TextView name = convertView.findViewById(R.id.dongtai_name);
        img.setImageResource(item4.getImg());
        name.setText(item4.getName());
        return convertView;
    }
}
