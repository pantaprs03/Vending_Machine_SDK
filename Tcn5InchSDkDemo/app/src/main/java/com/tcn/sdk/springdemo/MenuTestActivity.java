package com.tcn.sdk.springdemo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;

import com.blankj.utilcode.util.KeyboardUtils;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.tcn.springboard.control.ConstantsDrive5inch;
import com.tcn.springboard.control.MessageFromDrive;
import com.tcn.springboard.control.MessageFromUI0203Crc;
import com.tcn.springboard.control.PayMethod;
import com.tcn.springboard.control.TcnDriveCmdType;
import com.tcn.springboard.control.TcnDrivesConstant;
import com.tcn.springboard.control.TcnShareUseData;
import com.tcn.springboard.control.TcnVendEventID;
import com.tcn.springboard.control.TcnVendEventResultID;
import com.tcn.springboard.control.TcnVendIF;
import com.tcn.springboard.control.VendEventInfo;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

public class MenuTestActivity extends TcnMainActivity {
	private static final String TAG = "MenuSettingsStandJsActivity";
	private LineChart lineChart;

	@Override
	protected void onCreate(@Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.background_menu_settings_layout_standjs_board2);
		lineChart = findViewById(R.id.lineChart);
		// 初始化数据
		ArrayList<Entry> entries = new ArrayList<>();
		entries.add(new Entry(0, 30));
		entries.add(new Entry(1, 80));
		entries.add(new Entry(2, 60));
		entries.add(new Entry(3, 50));
		entries.add(new Entry(4, 70));
		entries.add(new Entry(5, 65));
		entries.add(new Entry(6, 15));
		entries.add(new Entry(7, 5));
		entries.add(new Entry(8, 45));
		entries.add(new Entry(9, 30));
		entries.add(new Entry(10, 80));
		entries.add(new Entry(11, 60));
		entries.add(new Entry(12, 50));
		entries.add(new Entry(13, 70));
		entries.add(new Entry(14, 65));
		entries.add(new Entry(15, 15));
		entries.add(new Entry(16, 5));
		entries.add(new Entry(17, 45));

		entries.add(new Entry(18, 30));
		entries.add(new Entry(19, 80));
		entries.add(new Entry(20, 60));
		entries.add(new Entry(21, 50));
		entries.add(new Entry(22, 70));
		entries.add(new Entry(23, 65));
		entries.add(new Entry(24, 15));
		entries.add(new Entry(25, 5));
		entries.add(new Entry(26, 45));
		entries.add(new Entry(27, 30));
		entries.add(new Entry(28, 80));
		entries.add(new Entry(29, 60));
		entries.add(new Entry(30, 50));
		entries.add(new Entry(31, 70));
		entries.add(new Entry(32, 65));
		entries.add(new Entry(33, 15));
		entries.add(new Entry(34, 5));
		entries.add(new Entry(35, 45));

		LineDataSet dataSet = new LineDataSet(entries, "Label"); // 添加标签
		dataSet.setColor(Color.RED);
		dataSet.setValueTextColor(Color.BLACK);
		dataSet.setValueTextSize(12f);

		ArrayList<ILineDataSet> dataSets = new ArrayList<>();
		dataSets.add(dataSet);

		LineData lineData = new LineData(dataSets);
		lineChart.setData(lineData);

		// 配置图表
		Description description = new Description();
		description.setText("示例折线图");
		lineChart.setDescription(description);

		XAxis xAxis = lineChart.getXAxis();
		xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
		xAxis.setTextColor(Color.BLACK);
		xAxis.setTextSize(12f);

		lineChart.getAxisLeft().setTextColor(Color.BLACK);
		lineChart.getAxisLeft().setTextSize(12f);

		lineChart.getAxisRight().setEnabled(false); // 禁用右侧Y轴

		lineChart.invalidate(); // 刷新图表
	}

	@Override
	protected void onResume() {
		super.onResume();

	}

	@Override
	protected void onPause() {
		super.onPause();

	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
		TcnVendIF.getInstance().LoggerDebug(TAG, "onDestroy()");

	}
}
