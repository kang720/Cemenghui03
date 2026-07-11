package com.example.cemenghui03.adpter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.cemenghui03.R;
import com.example.cemenghui03.entity.MeetingBean;

import java.util.List;

public class MeetingItemAdapter extends BaseListAdapter<MeetingBean> {

    public MeetingItemAdapter(List<MeetingBean> meetingBeanList, Context context) {
        super(context, meetingBeanList);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView=layoutInflater.inflate(R.layout.meeting_item,parent,false);
        ImageView imageView=convertView.findViewById(R.id.meeting_img);
        TextView textView=convertView.findViewById(R.id.meeting_name);
        TextView textView1=convertView.findViewById(R.id.meeting_company);
        MeetingBean meetingBean=data.get(position);
        imageView.setImageResource(meetingBean.getImg());
        textView.setText(meetingBean.getName());
        textView1.setText(meetingBean.getCompany());
        return convertView;
    }
}
