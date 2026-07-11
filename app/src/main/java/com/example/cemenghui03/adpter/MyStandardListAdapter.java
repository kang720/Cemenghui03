package com.example.cemenghui03.adpter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.cemenghui03.R;
import com.example.cemenghui03.entity.Item1;

import java.util.List;

public class MyStandardListAdapter extends BaseListAdapter<Item1> {

    public MyStandardListAdapter(Context context, List<Item1> item1List) {
        super(context, item1List);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView=layoutInflater.inflate(R.layout.standard_make_item,parent,false);
        TextView title=convertView.findViewById(R.id.title);
        TextView date=convertView.findViewById(R.id.date);
        Item1 item1=data.get(position);
        title.setText(item1.getTitle());
        date.setText(item1.getDate());
        return convertView;
    }
}
