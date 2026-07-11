package com.example.cemenghui03.adpter;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;

import java.util.List;

/**
 * Generic {@link BaseAdapter} that holds the backing data list, the {@link Context}
 * and a {@link LayoutInflater}, and implements the boilerplate
 * {@link #getCount()}, {@link #getItem(int)} and {@link #getItemId(int)} methods.
 * Subclasses only need to implement {@code getView}.
 *
 * @param <T> type of the items backing the adapter
 */
public abstract class BaseListAdapter<T> extends BaseAdapter {
    protected final Context context;
    protected final List<T> data;
    protected final LayoutInflater layoutInflater;

    public BaseListAdapter(Context context, List<T> data) {
        this.context = context;
        this.data = data;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int position) {
        return data.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public void freshUI() {
        notifyDataSetChanged();
    }
}
