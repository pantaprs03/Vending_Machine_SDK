package com.tcn.sdk.springdemo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;


public class SelectDialog extends Dialog {
    Context mContext;
    String[] list2;
    String title;
    String mType;

    private TextView DialogTitleText;
    private ListView listView;
    private LinearLayout layout;

    OnItemClickListener mOnItemClickListener;

    public interface OnItemClickListener {
        void onItemClickListener(int position, List<SaleEntity> data);
    }

    public SelectDialog(@NonNull Context context, String[] list, String type, String title, OnItemClickListener onItemClickListener) {
        super(context);
        this.mContext = context;
        this.list2 = list;
        this.title = title;
        this.mType = type;
        this.mOnItemClickListener = onItemClickListener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_layout);

        DialogTitleText = findViewById(R.id.dialog_title_text);
        listView = findViewById(R.id.listview);
        layout = findViewById(R.id.dialog_title_layout);
        DialogTitleText.setText(title);

        List<SaleEntity> list = new ArrayList();

        for (String a : list2) {
            SaleEntity saleEntity = new SaleEntity();
            saleEntity.setTitle(a);

            if (!mType.equals("")) {
                if (a.equals(mType)) {
                    saleEntity.setChecked(true);
                } else {
                    saleEntity.setChecked(false);
                }
            } else {
                saleEntity.setChecked(false);
            }

            list.add(saleEntity);
        }



        final DialogAdapter adapter = new DialogAdapter(mContext, list);
        listView.setAdapter(adapter);

        adapter.setOnItemClickListener(new DialogAdapter.OnItemClickListener() {
            @Override
            public void onItemClickListener(int position, List<SaleEntity> saleEntity) {
                mOnItemClickListener.onItemClickListener(position, saleEntity);
                dismiss();
            }
        });
    }
}

