package com.tcn.sdk.springdemo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputType;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;

import com.blankj.utilcode.util.KeyboardUtils;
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
import com.tcn.springboard.control.Coil_info;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public class MenuSettingsStandJsActivity extends TcnMainActivity implements View.OnClickListener {
	private static final String TAG = "MenuSettingsStandJsActivity";

	private Button  set_stand_solt_btn, set_pidai_solt_btn, chai_fen_solt_btn,
			hebing_solt_btn, set_all_solt_stand_btn, set_all_solt_pidai_btn, set_all_solt_dan_btn, set_all_solt_fuwei_btn, testmodel_duandian_btn,
			wd_model_btn, arrangement_of_cargo_lanes_btn;

	private static final int CMD_SET_SLOTNO_SPRING     = 32;
	private static final int CMD_SET_SLOTNO_BELTS     = 33;
	private static final int CMD_SET_SLOTNO_ALL_SPRING     = 34;
	private static final int CMD_SET_SLOTNO_ALL_BELT     = 35;
	private static final int CMD_SET_SLOTNO_SINGLE     = 36;
	private static final int CMD_SET_SLOTNO_DOUBLE     = 37;
	private LinearLayout cargo_lane_jitter_times_layout;
	private static final int CMD_SET_SLOTNO_ALL_SINGLE     = 38;
	private static final int CMD_SET_PARAMETERS    = 53;
	private LinearLayout wd_model_layout;
	private TextView  wd_model_board, cargo_lane_jitter_times_edit,stopped_after_power_off;
	private EditText set_stand_solt_edit,set_stand_solt_edit_end, set_pidai_solt_edit,set_pidai_solt_edit_end,chai_fen_solt_edit, hebing_solt_edit, set_temp_edit,
			arrangement_of_cargo_lanes_edit;
	private OutDialog m_OutDialog = null;
	private int clickId = -1;
	private TextView bchestnut_textview5, bchestnut_textview3, bchestnut_textview4, bchestnut_textview9, bchestnut_textview10, bchestnut_textview23
			, bchestnut_textview22, bchestnut_textview16, bchestnut_textview17, bchestnut_textview19, bchestnut_textview21;
	private int textSize = 20;
	private int singleitem=0;
	private LoadingDialog m_LoadingDialog = null;
	private Titlebar m_Titlebar = null;
	private ButtonSwitch menu_ys_light_check = null;
	private ButtonEditSelectD menu_ys_query_drive_fault = null;
	private ButtonEditSelectD menu_ys_clear_drive_fault = null;
	private ButtonEditSelectD menu_ys_action = null;
	private ButtonEditSelectD menu_ys_query_drive_info = null;

	private ButtonEditSelectD menu_ys_query_param = null;
	private ButtonEditSelectD menu_ys_set_param_select = null;

	private TextView tv_read_cmd,tv_read_string;
	private ButtonEditSelectD menu_spr_ship_slot = null;
	private ButtonEditSelectD menu_spr_ship_slot_test = null;
//	private Button main_serport = null;

	private LinearLayout  layout2;
	private LinearLayout layout;
	private ScrollView scrollView;
	@Override
	protected void onCreate(@Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.background_menu_settings_layout_standjs_board);
		TcnVendIF.getInstance().LoggerDebug(TAG, "onCreate()");
		TcnParamStandJs.init(this);
		initView();
		initData();
	}

	private void initData() {
		set_temp_edit = findViewById(R.id.set_temp_edit);
		set_stand_solt_btn = findViewById(R.id.set_stand_solt_btn);
		set_pidai_solt_btn = findViewById(R.id.set_pidai_solt_btn);
		chai_fen_solt_btn = findViewById(R.id.chai_fen_solt_btn);
		hebing_solt_btn = findViewById(R.id.hebing_solt_btn);
		set_all_solt_stand_btn = findViewById(R.id.set_all_solt_stand_btn);
		set_all_solt_pidai_btn = findViewById(R.id.set_all_solt_pidai_btn);
		set_all_solt_dan_btn = findViewById(R.id.set_all_solt_dan_btn);
		set_all_solt_fuwei_btn = findViewById(R.id.set_all_solt_fuwei_btn);
		set_all_solt_fuwei_btn.setVisibility(View.GONE);
		testmodel_duandian_btn = findViewById(R.id.testmodel_duandian_btn);
		wd_model_btn = findViewById(R.id.wd_model_btn);
		wd_model_board = findViewById(R.id.wd_model_board);
		set_stand_solt_edit = findViewById(R.id.set_stand_solt_edit);
		set_stand_solt_edit_end = findViewById(R.id.set_stand_solt_edit_end);
		set_pidai_solt_edit = findViewById(R.id.set_pidai_solt_edit);
		set_pidai_solt_edit_end = findViewById(R.id.set_pidai_solt_edit_end);
		chai_fen_solt_edit = findViewById(R.id.chai_fen_solt_edit);
		hebing_solt_edit = findViewById(R.id.hebing_solt_edit);
		wd_model_layout = findViewById(R.id.wd_model_layout);
		cargo_lane_jitter_times_layout = findViewById(R.id.cargo_lane_jitter_times_layout);

		cargo_lane_jitter_times_edit = findViewById(R.id.cargo_lane_jitter_times_edit);
		if (cargo_lane_jitter_times_edit != null) {
			cargo_lane_jitter_times_edit.setOnClickListener(this);
		}

		arrangement_of_cargo_lanes_edit = findViewById(R.id.arrangement_of_cargo_lanes_edit);
		arrangement_of_cargo_lanes_btn = findViewById(R.id.arrangement_of_cargo_lanes_btn);

		bchestnut_textview5 = findViewById(R.id.bchestnut_textview5);
		bchestnut_textview3 = findViewById(R.id.bchestnut_textview3);
		bchestnut_textview4 = findViewById(R.id.bchestnut_textview4);

		bchestnut_textview9 = findViewById(R.id.bchestnut_textview9);
		bchestnut_textview10 = findViewById(R.id.bchestnut_textview10);
		bchestnut_textview23 = findViewById(R.id.bchestnut_textview23);
		bchestnut_textview22 = findViewById(R.id.bchestnut_textview22);
		bchestnut_textview16 = findViewById(R.id.bchestnut_textview16);
		bchestnut_textview17 = findViewById(R.id.bchestnut_textview17);

		bchestnut_textview19 = findViewById(R.id.bchestnut_textview19);
		bchestnut_textview21 = findViewById(R.id.bchestnut_textview21);
		bchestnut_textview21.setVisibility(View.GONE);

		stopped_after_power_off = findViewById(R.id.stopped_after_power_off);


		if (set_stand_solt_btn != null){
			set_stand_solt_btn.setOnClickListener(this);
		}

		if (set_pidai_solt_btn != null){
			set_pidai_solt_btn.setOnClickListener(this);
		}

		if (chai_fen_solt_btn != null){
			chai_fen_solt_btn.setOnClickListener(this);
		}

		if (hebing_solt_btn != null){
			hebing_solt_btn.setOnClickListener(this);
		}

		if (set_all_solt_stand_btn != null){
			set_all_solt_stand_btn.setOnClickListener(this);
		}

		if (set_all_solt_pidai_btn != null){
			set_all_solt_pidai_btn.setOnClickListener(this);
		}

		if (set_all_solt_dan_btn != null){
			set_all_solt_dan_btn.setOnClickListener(this);
		}

		if (set_all_solt_fuwei_btn != null){
			set_all_solt_fuwei_btn.setOnClickListener(this);
		}

		if (testmodel_duandian_btn != null){
			testmodel_duandian_btn.setOnClickListener(this);
		}

		if (wd_model_layout != null){
			wd_model_layout.setOnClickListener(this);
		}

		if (wd_model_board != null){
			wd_model_board.setOnClickListener(this);
		}

		if (wd_model_btn != null){
			wd_model_btn.setOnClickListener(this);
		}

		if (arrangement_of_cargo_lanes_btn != null){
			arrangement_of_cargo_lanes_btn.setOnClickListener(this);
		}

		setViewStringSkin();
	}

	private void setViewStringSkin() {
		set_stand_solt_btn.setText(getString(R.string.background_backgroound_ensure));
		set_pidai_solt_btn.setText(getString(R.string.background_backgroound_ensure));
		chai_fen_solt_btn.setText(getString(R.string.background_backgroound_ensure));
		hebing_solt_btn.setText(getString(R.string.background_backgroound_ensure));
		set_all_solt_stand_btn.setText(getString(R.string.background_backgroound_ensure));
		set_all_solt_pidai_btn.setText(getString(R.string.background_backgroound_ensure));
		set_all_solt_dan_btn.setText(getString(R.string.background_backgroound_ensure));
		set_all_solt_fuwei_btn.setText(getString(R.string.background_backgroound_ensure));
		testmodel_duandian_btn.setText(getString(R.string.background_backgroound_ensure));
		arrangement_of_cargo_lanes_btn.setText(getString(R.string.background_backgroound_ensure));
		bchestnut_textview5.setText(getString(R.string.background_skin_setting));
		bchestnut_textview3.setText(getString(R.string.background_spring_set_slot_spring));
		bchestnut_textview4.setText(getString(R.string.background_spring_set_slot_belts));
		bchestnut_textview9.setText(getString(R.string.background_spring_set_single_slot));
		bchestnut_textview10.setText(getString(R.string.background_spring_set_double_slot));
		bchestnut_textview23.setText(getString(R.string.arrangement_of_cargo_lanes));
		bchestnut_textview22.setText(getString(R.string.cargo_lane_jitter_times));
		bchestnut_textview16.setText(getString(R.string.background_spring_set_slot_spring_all));
		bchestnut_textview17.setText(getString(R.string.background_spring_set_slot_belts_all));
		bchestnut_textview19.setText(getString(R.string.background_spring_set_single_slot_all));
		bchestnut_textview21.setText(getString(R.string.cargo_lanes_reset));
		stopped_after_power_off.setText(getString(R.string.stopped_after_power_off));
		wd_model_btn.setText(getString(R.string.background_backgroound_ensure));
		set_stand_solt_edit.setHint(getString(R.string.background_slot_info_modify_slot_start_no));
		set_stand_solt_edit_end.setHint(getString(R.string.background_slot_info_modify_slot_end_no));
		set_pidai_solt_edit.setHint(getString(R.string.background_slot_info_modify_slot_start_no));
		set_pidai_solt_edit_end.setHint(getString(R.string.background_slot_info_modify_slot_end_no));
		chai_fen_solt_edit.setHint(getString(R.string.please_enter_solt));
		hebing_solt_edit.setHint(getString(R.string.please_enter_solt));
		arrangement_of_cargo_lanes_edit.setHint(getString(R.string.please_enter_solt));
		set_temp_edit.setHint(getString(R.string.please_enter_temperature));
		bchestnut_textview23.setVisibility(View.INVISIBLE);
		arrangement_of_cargo_lanes_edit.setVisibility(View.INVISIBLE);
		arrangement_of_cargo_lanes_btn.setVisibility(View.INVISIBLE);
		bchestnut_textview22.setVisibility(View.INVISIBLE);
		cargo_lane_jitter_times_layout.setVisibility(View.INVISIBLE);
	}

	@Override
	protected void onResume() {
		super.onResume();
		TcnVendIF.getInstance().LoggerDebug(TAG, "onResume()");
		TcnVendIF.getInstance().registerListener(m_vendListener);
		EventBus.getDefault().register(this);
	}

	@Override
	protected void onPause() {
		super.onPause();
		TcnVendIF.getInstance().LoggerDebug(TAG, "onPause()");
		TcnVendIF.getInstance().unregisterListener(m_vendListener);
		EventBus.getDefault().unregister(this);
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
		TcnVendIF.getInstance().LoggerDebug(TAG, "onDestroy()");
		m_vendListener = null;
		if (menu_spr_ship_slot != null) {
			menu_spr_ship_slot.removeButtonListener();
			menu_spr_ship_slot = null;
		}
		if (menu_spr_ship_slot_test != null) {
			menu_spr_ship_slot_test.removeButtonListener();
			menu_spr_ship_slot_test = null;
		}
//		if (main_serport != null) {
//			main_serport.setOnClickListener(null);
//			main_serport = null;
//		}
		if (m_Titlebar != null) {
			m_Titlebar.removeButtonListener();
			m_Titlebar = null;
		}
		if (menu_ys_light_check != null) {
			menu_ys_light_check.removeButtonListener();
			menu_ys_light_check = null;
		}

		if (menu_ys_query_drive_fault != null) {
			menu_ys_query_drive_fault.removeButtonListener();
			menu_ys_query_drive_fault = null;
		}
		if (menu_ys_clear_drive_fault != null) {
			menu_ys_clear_drive_fault.removeButtonListener();
			menu_ys_clear_drive_fault = null;
		}

		if (menu_ys_query_drive_info != null) {
			menu_ys_query_drive_info.removeButtonListener();
			menu_ys_query_drive_info = null;
		}

		if (menu_ys_action != null) {
			menu_ys_action.removeButtonListener();
			menu_ys_action = null;
		}

		if (menu_ys_query_param != null) {
			menu_ys_query_param.removeButtonListener();
			menu_ys_query_param = null;
		}

		if (menu_ys_set_param_select != null) {
			menu_ys_set_param_select.removeButtonListener();
			menu_ys_set_param_select = null;
		}
		if (m_OutDialog != null) {
			m_OutDialog.deInit();
			m_OutDialog = null;
		}

		m_TitleBarListener = null;

	}

	private void initView() {
//		main_serport = (Button) findViewById(R.id.main_serport);
//		main_serport.setOnClickListener(m_ButtonClickListener);
		layout = (LinearLayout) findViewById(R.id.layout);
		scrollView = (ScrollView) findViewById(R.id.scrollView);
		layout2 = (LinearLayout) findViewById(R.id.layout2);
//		layout2.setOnClickListener(new View.OnClickListener() {
//			@Override
//			public void onClick(View v) {
////				KeyboardUtils.hideSoftInput(layout2);
//
//				Intent intent = new Intent(MenuSettingsStandJsActivity.this, MenuTestActivity.class);
//				startActivity(intent);
//			}
//		});

		menu_spr_ship_slot = (ButtonEditSelectD) findViewById(R.id.menu_spr_ship_slot);
		if (menu_spr_ship_slot != null) {
			menu_spr_ship_slot.setButtonType(ButtonEditSelectD.BUTTON_TYPE_EDIT_QUERY);
			menu_spr_ship_slot.setButtonName(R.string.test_demo_01);//commodity dispensing test
			menu_spr_ship_slot.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_spr_ship_slot.setButtonQueryText(R.string.test_demo_02);//Ship
			menu_spr_ship_slot.setButtonQueryTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_spr_ship_slot.setButtonQueryTextColor("#ffffff");
			menu_spr_ship_slot.setButtonDisplayTextColor("#4e5d72");
			menu_spr_ship_slot.setInputTypeInput(InputType.TYPE_CLASS_NUMBER);
			menu_spr_ship_slot.setButtonListener(m_ButtonEditClickListener);

		}

		menu_spr_ship_slot_test = (ButtonEditSelectD) findViewById(R.id.menu_spr_ship_slot_test);
		if (menu_spr_ship_slot_test != null) {
			menu_spr_ship_slot_test.setButtonType(ButtonEditSelectD.BUTTON_TYPE_EDIT_QUERY);
			menu_spr_ship_slot_test.setButtonName(R.string.test_demo_03);//Test slot
			menu_spr_ship_slot_test.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_spr_ship_slot_test.setButtonQueryText(R.string.test_demo_04);//test
			menu_spr_ship_slot_test.setButtonQueryTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_spr_ship_slot_test.setButtonQueryTextColor("#ffffff");
			menu_spr_ship_slot_test.setButtonDisplayTextColor("#4e5d72");
			menu_spr_ship_slot_test.setInputTypeInput(InputType.TYPE_CLASS_NUMBER);
			menu_spr_ship_slot_test.setButtonListener(m_ButtonEditClickListener);

		}
		m_Titlebar = (Titlebar) findViewById(R.id.menu_setttings_titlebar);
		if (m_Titlebar != null) {
			m_Titlebar.setButtonType(Titlebar.BUTTON_TYPE_BACK);
			m_Titlebar.setButtonName(R.string.background_menu_settings);
			m_Titlebar.setTitleBarListener(m_TitleBarListener);
		}

		menu_ys_light_check = (ButtonSwitch) findViewById(R.id.menu_ys_light_check);
		if (menu_ys_light_check != null) {
			menu_ys_light_check.setButtonName(R.string.background_menu_drop_sensor_whole);
			menu_ys_light_check.setButtonListener(m_SwitchButtonListener);
			menu_ys_light_check.setTextSize(TcnVendIF.getInstance().getFitScreenSize(22));
			menu_ys_light_check.setSwitchState(TcnShareUseData.getInstance().isDropSensorCheck());
			String dataType = TcnShareUseData.getInstance().getTcnDataType();
			menu_ys_light_check.setVisibility(View.VISIBLE);
		}

		menu_ys_query_drive_fault = (ButtonEditSelectD) findViewById(R.id.menu_ys_query_drive_fault);
		if (menu_ys_query_drive_fault != null) {
//			menu_ys_query_drive_fault.setButtonType(ButtonEditSelectD.BUTTON_TYPE_QUERY);
			menu_ys_query_drive_fault.setButtonType(ButtonEditSelectD.BUTTON_TYPE_SELECT_SECOND_QUERY);

			menu_ys_query_drive_fault.setButtonName(getString(R.string.background_drive_query_fault));
			menu_ys_query_drive_fault.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_ys_query_drive_fault.setButtonQueryText(getString(R.string.background_drive_query));
			menu_ys_query_drive_fault.setButtonQueryTextColor("#ffffff");
			menu_ys_query_drive_fault.setButtonDisplayTextColor("#4e5d72");
			menu_ys_query_drive_fault.setButtonListener(m_ButtonEditClickListener);
		}


		menu_ys_clear_drive_fault = (ButtonEditSelectD) findViewById(R.id.menu_ys_clear_drive_fault);
		if (menu_ys_clear_drive_fault != null) {
			menu_ys_clear_drive_fault.setButtonType(ButtonEditSelectD.BUTTON_TYPE_QUERY);

			menu_ys_clear_drive_fault.setButtonName(getString(R.string.background_drive_clean_fault));
			menu_ys_clear_drive_fault.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_ys_clear_drive_fault.setButtonQueryText(R.string.background_drive_clean);
			menu_ys_clear_drive_fault.setButtonQueryTextColor("#ffffff");
			menu_ys_clear_drive_fault.setButtonDisplayTextColor("#4e5d72");
			menu_ys_clear_drive_fault.setButtonListener(m_ButtonEditClickListener);
			menu_ys_clear_drive_fault.setVisibility(View.GONE);
		}

		menu_ys_query_drive_info = (ButtonEditSelectD) findViewById(R.id.menu_ys_query_drive_info);
		if (menu_ys_query_drive_info != null) {
			menu_ys_query_drive_info.setButtonType(ButtonEditSelectD.BUTTON_TYPE_QUERY);

			menu_ys_query_drive_info.setButtonName(R.string.test_demo_05);
			menu_ys_query_drive_info.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_ys_query_drive_info.setButtonQueryText(R.string.background_drive_query);
			menu_ys_query_drive_info.setButtonQueryTextColor("#ffffff");
			menu_ys_query_drive_info.setButtonDisplayTextColor("#4e5d72");
			menu_ys_query_drive_info.setButtonListener(m_ButtonEditClickListener);
		}


		menu_ys_action = (ButtonEditSelectD) findViewById(R.id.menu_ys_action);
		if (menu_ys_action != null) {
			menu_ys_action.setButtonType(ButtonEditSelectD.BUTTON_TYPE_SELECT_SECOND_INPUT_QUERY);
			menu_ys_action.setButtonName(getString(R.string.background_lifT_action));
			menu_ys_action.setButtonQueryText(getString(R.string.background_lift_do_start));
			menu_ys_action.setButtonQueryTextColor("#ffffff");
			menu_ys_action.setButtonDisplayTextColor("#4e5d72");
			menu_ys_action.setButtonQueryTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_action.setInputTypeInput(InputType.TYPE_CLASS_NUMBER);
			menu_ys_action.setButtonListener(m_ButtonEditClickListener);
		}

		menu_ys_query_param = (ButtonEditSelectD) findViewById(R.id.menu_ys_query_param);
		if (menu_ys_query_param != null) {
			menu_ys_query_param.setButtonType(ButtonEditSelectD.BUTTON_TYPE_SELECT_SECOND_QUERY);

			menu_ys_query_param.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_ys_query_param.setButtonName(getString(R.string.background_lift_query_params));
			menu_ys_query_param.setButtonQueryText(getString(R.string.background_drive_query));
			menu_ys_query_param.setButtonQueryTextColor("#ffffff");
			menu_ys_query_param.setButtonDisplayTextColor("#4e5d72");
			menu_ys_query_param.setButtonQueryTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_query_param.setButtonEditTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_query_param.setButtonEditTextSizeSecond(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_query_param.setInputTypeInput(InputType.TYPE_CLASS_NUMBER);
			menu_ys_query_param.setButtonListener(m_ButtonEditClickListener);
		}

		menu_ys_set_param_select = (ButtonEditSelectD) findViewById(R.id.menu_ys_set_param_select);
		if (menu_ys_set_param_select != null) {
			menu_ys_set_param_select.setButtonType(ButtonEditSelectD.BUTTON_TYPE_SELECT_SECOND_INPUT_QUERY);

			menu_ys_set_param_select.setButtonNameTextSize(TcnVendIF.getInstance().getFitScreenSize(20));
			menu_ys_set_param_select.setButtonName(getString(R.string.background_lift_set_params));
			menu_ys_set_param_select.setButtonQueryText(getString(R.string.background_drive_set));
			menu_ys_set_param_select.setButtonQueryTextColor("#ffffff");
			menu_ys_set_param_select.setButtonDisplayTextColor("#4e5d72");
			menu_ys_set_param_select.setButtonQueryTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_set_param_select.setButtonEditTextSize(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_set_param_select.setButtonEditTextSizeSecond(TcnVendIF.getInstance().getFitScreenSize(16));
			menu_ys_set_param_select.setInputTypeInput(InputType.TYPE_CLASS_NUMBER);
			menu_ys_set_param_select.setButtonListener(m_ButtonEditClickListener);
		}

		tv_read_cmd = findViewById(R.id.tv_read_cmd);
		tv_read_string = findViewById(R.id.tv_read_string);
		wd_model_board = findViewById(R.id.wd_model_board);
		wd_model_btn = findViewById(R.id.wd_model_btn);
		set_temp_edit = findViewById(R.id.set_temp_edit);
		wd_model_btn.setOnClickListener(this);
		wd_model_board.setOnClickListener(this);
	}

	private void setDialogShow() {
		if (m_OutDialog == null) {
			m_OutDialog = new OutDialog(MenuSettingsStandJsActivity.this, "", getString(R.string.background_drive_setting));
			m_OutDialog.setShowTime(10000);
		}

		if (m_OutDialog != null) {
			m_OutDialog.setShowTime(3);
			m_OutDialog.setTitle(getString(R.string.background_tip_wait_amoment));
			m_OutDialog.show();
		}
	}

	private void showSelectDialog(final int type, String title, final EditText v, String selectData, final String[] str) {
		if (null == str) {
			return;
		}
		int checkedItem = -1;
		if ((selectData != null) && (selectData.length() > 0)) {
			for (int i = 0; i < str.length; i++) {
				if (str[i].equals(selectData)) {
					checkedItem = i;
					break;
				}
			}
		}

		singleitem=0;
		AlertDialog.Builder builder = new AlertDialog.Builder(this);
		builder.setTitle(title);
		builder.setSingleChoiceItems(str, checkedItem, new DialogInterface.OnClickListener()
		{
			@Override
			public void onClick(DialogInterface dialog, int which)
			{
				singleitem=which;
			}
		});
		builder.setPositiveButton(getString(R.string.background_backgroound_ensure), new DialogInterface.OnClickListener()
		{
			@Override
			public void onClick(DialogInterface dialog, int which)
			{
				v.setText(str[singleitem]);
			}
		});
		builder.setNegativeButton(getString(R.string.background_backgroound_cancel), new DialogInterface.OnClickListener()
		{
			@Override
			public void onClick(DialogInterface dialog, int which)
			{

			}
		});
		builder.show();
	}

	private MenuSetTitleBarListener m_TitleBarListener = new MenuSetTitleBarListener();

	@Override
	public void onClick(View v) {
		if (v.getId() == R.id.set_stand_solt_btn) {
//            if (TextUtils.isEmpty(set_stand_solt_edit.getText().toString())) {
//                TcnUtilityUI.getToast(this,  getString(R.string.please_enter_solt));
//            } else {
//                if (set_stand_solt_edit != null) {
//                    showSetConfirm(CMD_SET_SLOTNO_SPRING,"1", set_stand_solt_edit.getText().toString(),"");
//                }
//            }
			if (set_stand_solt_edit == null || set_stand_solt_edit_end == null) return;
			if (TextUtils.isEmpty(set_stand_solt_edit.getText())) {
				TcnUtilityUI.getToast(this, getString(R.string.please_enter_solt));
				return;
			}
			String edStart = String.valueOf(set_stand_solt_edit.getText());
			String edEnd = String.valueOf(set_stand_solt_edit_end.getText());
			showSetConfirm(CMD_SET_SLOTNO_SPRING, "1", edStart, edEnd);

		} else if (v.getId() == R.id.set_pidai_solt_btn) {
//            if (TextUtils.isEmpty(set_pidai_solt_edit.getText().toString())) {
//                TcnUtilityUI.getToast(this,  getString(R.string.please_enter_solt));
//            } else {
//                if (set_pidai_solt_edit != null) {
//                    showSetConfirm(CMD_SET_SLOTNO_BELTS, "1",set_pidai_solt_edit.getText().toString(),"");
//                }
//            }
			if (set_pidai_solt_edit == null || set_pidai_solt_edit_end == null) return;
			if (TextUtils.isEmpty(set_pidai_solt_edit.getText())) {
				TcnUtilityUI.getToast(this, getString(R.string.please_enter_solt));
				return;
			}
			String edStart = String.valueOf(set_pidai_solt_edit.getText());
			String edEnd = String.valueOf(set_pidai_solt_edit_end.getText());
			showSetConfirm(CMD_SET_SLOTNO_BELTS, "1", edStart, edEnd);

		} else if (v.getId() == R.id.chai_fen_solt_btn){
			if (TextUtils.isEmpty(chai_fen_solt_edit.getText().toString())) {
				TcnUtilityUI.getToast(this,  getString(R.string.please_enter_solt));
			} else {
				if (chai_fen_solt_edit != null) {
					clickId = R.id.chai_fen_solt_btn;
					showSetConfirm(CMD_SET_SLOTNO_SINGLE, "1",chai_fen_solt_edit.getText().toString(),"");
				}
			}
		} else if (v.getId() == R.id.hebing_solt_btn){
			if (TextUtils.isEmpty(hebing_solt_edit.getText().toString())) {
				TcnUtilityUI.getToast(this,  getString(R.string.please_enter_solt));
			} else {
				if (hebing_solt_edit != null) {
					clickId = R.id.hebing_solt_btn;
					showSetConfirm(CMD_SET_SLOTNO_DOUBLE, "1",hebing_solt_edit.getText().toString(),"");
				}
			}

		} else if (v.getId() == R.id.cargo_lane_jitter_times_edit){
//			String[] springJitterTimes = {"25%", "50%", "75%", "100%"};
//			BasePickerDialog basePickerDialog = new BasePickerDialog(this, false);
//			basePickerDialog.setData(getString(R.string.cargo_lane_jitter_times), "", "", springJitterTimes);
//			basePickerDialog.setSelected(TcnShareUseData.getInstance().getOtherData("5inchSpringDD", ""));
//			basePickerDialog.setSelectResultlistener(new BasePickerDialog.SelectResultListener() {
//				@Override
//				public void onSelectListener(String result) {
//					if (cargo_lane_jitter_times_edit != null) {
//						if (result.equals("NONE")){
//							result = "75%";
//							cargo_lane_jitter_times_edit.setText(result);
//						} else {
//							cargo_lane_jitter_times_edit.setText(result);
//						}
//						TcnShareUseData.getInstance().setOtherData("5inchSpringDD", result);
//					}
//
//					JsonObject jsonObjectParam = null;
//					jsonObjectParam = new JsonObject();
//
//					if (result.equals("25%")){
//						jsonObjectParam.addProperty("SLSHAKE", 1);
//					} else if (result.equals("50%")){
//						jsonObjectParam.addProperty("SLSHAKE", 2);
//					} else if (result.equals("75%")){
//						jsonObjectParam.addProperty("SLSHAKE", 3);
//					} else if (result.equals("100%")){
//						jsonObjectParam.addProperty("SLSHAKE", 4);
//					}
//
//					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
//							null, null, null, null, null, jsonObjectParam));
//				}
//			});
//			basePickerDialog.show();
		}  else if (v.getId() == R.id.arrangement_of_cargo_lanes_btn){
			if (TextUtils.isEmpty(arrangement_of_cargo_lanes_edit.getText().toString())) {
				TcnUtilityUI.getToast(this,  getString(R.string.please_enter));
			} else {
				if (arrangement_of_cargo_lanes_edit != null) {
					TcnUtilityUI.getToast(this, getString(R.string.background_light_set_success));
					if (TcnVendIF.getInstance().isDigital(arrangement_of_cargo_lanes_edit.getText().toString())) {
						JsonObject jsonObjectParam = null;
						jsonObjectParam = new JsonObject();
						jsonObjectParam.addProperty("SLARRAY", arrangement_of_cargo_lanes_edit.getText().toString());
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					}
				}
			}

		} else if (v.getId() == R.id.set_all_solt_stand_btn) {
			showSetConfirm(CMD_SET_SLOTNO_ALL_SPRING,"1","","");

		} else if (v.getId() == R.id.set_all_solt_pidai_btn) {
			showSetConfirm(CMD_SET_SLOTNO_ALL_BELT,"1","","");

		} else if (v.getId() == R.id.set_all_solt_dan_btn) {
			clickId = R.id.set_all_solt_dan_btn;
			showSetConfirm(CMD_SET_SLOTNO_ALL_SINGLE,"1","","");

//        } else if (v.getId() == R.id.set_all_solt_fuwei_btn) {
//            TcnBoardIF.getInstance().reqReset(UIComBack.getInstance().getGroupSpringId(""));
//            if (m_OutDialog == null) {
//                m_OutDialog = new OutDialog(this, "", getString(R.string.background_drive_setting));
//                m_OutDialog.setShowTime(10000);
//            }
//            if (m_OutDialog != null) {
//                m_OutDialog.setShowTime(60*10);
//                m_OutDialog.show();
//            }

//        } else if (v.getId() == R.id.set_all_solt_fuwei_btn) {
////            showSetConfirm(CMD_SET_TEST_MODE,"","","");
//            List<Coil_info> coilList= TcnBoardIF.getInstance().getAliveCoilAll();
//            TcnBoardIF.getInstance().reqWriteDataShipTest(coilList.get(0).getCoil_id(),coilList.get(coilList.size()-1).getCoil_id());

		} else if ((v.getId() == R.id.wd_model_layout) || (v.getId() == R.id.wd_model_board)){  //0制冷、1加热、2自动、3关闭
			final String[] WD_MODLE = {getString(R.string.refrigeration), getString(R.string.heating), getString(R.string.background_nomal), getString(R.string.automatic)};
			new SelectDialog(this, WD_MODLE, wd_model_board.getText().toString(), getString(R.string.cooling_heating), new SelectDialog.OnItemClickListener() {
				@Override
				public void onItemClickListener(int position, List<SaleEntity> data) {
					if (wd_model_board != null) {
						wd_model_board.setText(data.get(position).getTitle());
					}
				}
			}).show();

		} else if (v.getId() == R.id.wd_model_btn){//0制冷、1加热、2自动、3关闭
			if (wd_model_board.getText().toString().equals(getString(R.string.refrigeration))){
				if (TextUtils.isEmpty(set_temp_edit.getText().toString())){
					TcnUtilityUI.getToast(this, getString(R.string.please_enter_temperature));
				} else {
					//设置温控模式
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("TMODE", 0);
					jsonObjectParam.addProperty("TARGET", Integer.valueOf(set_temp_edit.getText().toString()));
//                    jsonObjectParam.addProperty("FROST", 19);
//                    jsonObjectParam.addProperty("TWORK", 45);
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));
					TcnUtilityUI.getToast(this, getString(R.string.background_light_set_success));
				}
			} else if (wd_model_board.getText().toString().equals(getString(R.string.heating))){
				if (TextUtils.isEmpty(set_temp_edit.getText().toString())){
					TcnUtilityUI.getToast(this, getString(R.string.please_enter_temperature));
				} else {
					//设置温控模式
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("TMODE", 1);
					jsonObjectParam.addProperty("TARGET", Integer.valueOf(set_temp_edit.getText().toString()));
//                    jsonObjectParam.addProperty("FROST", 30);
//                    jsonObjectParam.addProperty("TWORK", 85);
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));
					TcnUtilityUI.getToast(this, getString(R.string.background_light_set_success));
				}
			} else if (wd_model_board.getText().toString().equals(getString(R.string.background_nomal))){
				//设置温控模式
				if(TextUtils.isEmpty(set_temp_edit.getText().toString())){
					TcnUtilityUI.getToast(this, getString(R.string.please_enter_temperature));
				}else {
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("TMODE", 3);
					jsonObjectParam.addProperty("TARGET", 25);
//                jsonObjectParam.addProperty("FROST", 26);
//                jsonObjectParam.addProperty("TWORK", 77);
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));
					TcnUtilityUI.getToast(this, getString(R.string.background_light_set_success));
				}

			} else if (wd_model_board.getText().toString().equals(getString(R.string.automatic))){
				if (TextUtils.isEmpty(set_temp_edit.getText().toString())){
					TcnUtilityUI.getToast(this, getString(R.string.please_enter_temperature));
				} else {
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("TMODE", 2);
					jsonObjectParam.addProperty("TARGET", Integer.valueOf(set_temp_edit.getText().toString()));
//                    jsonObjectParam.addProperty("FROST", 63);
//                    jsonObjectParam.addProperty("TWORK", 56);
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));
					TcnUtilityUI.getToast(this, getString(R.string.background_light_set_success));
				}
			}

		}
	}


	private void showSetConfirm(final int cmdType, final String grp, final String data1, final String data2) {
		AlertDialog.Builder builder = new AlertDialog.Builder(this);
		if (CMD_SET_SLOTNO_DOUBLE == cmdType) {
			builder.setTitle(getString(R.string.background_spring_double_ask));
		} else {
			builder.setTitle(getString(R.string.background_drive_modify_ask));
		}
		builder.setPositiveButton(getString(R.string.background_backgroound_ensure), new DialogInterface.OnClickListener()
		{
			@Override
			public void onClick(DialogInterface dialog, int which)
			{
				TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_light_set_success));
				int showTimeOut = 3;
				if (CMD_SET_SLOTNO_SPRING == cmdType) {
//                    if (TcnBoardIF.getInstance().isDigital(data1)) {
//                        JsonObject jsonObjectParam = null;
//                        jsonObjectParam = new JsonObject();
//                        jsonObjectParam.addProperty("SLSPRING", data1);
//                        EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
//                                null, null, null, null, null, jsonObjectParam));
//                    }
					setSlotType(data1, data2, CMD_SET_SLOTNO_SPRING);
				} else if (CMD_SET_SLOTNO_BELTS == cmdType) {
//                    if (TcnBoardIF.getInstance().isDigital(data1)) {
//                        JsonObject jsonObjectParam = null;
//                        jsonObjectParam = new JsonObject();
//                        jsonObjectParam.addProperty("SLBELT", data1);
//                        EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
//                                null, null, null, null, null, jsonObjectParam));
//                    }
					setSlotType(data1, data2, CMD_SET_SLOTNO_BELTS);

				} else if (CMD_SET_SLOTNO_ALL_SPRING == cmdType) {
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("SLSPRING", "ALL");
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));

				} else if (CMD_SET_SLOTNO_ALL_BELT == cmdType) {
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("SLBELT", "ALL");
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));

				} else if (CMD_SET_SLOTNO_SINGLE == cmdType) {
					if (TcnVendIF.getInstance().isDigital(data1)) {
						String data = data1 + "|" + (Integer.valueOf(data1)+1);
						JsonObject jsonObjectParam = null;
						jsonObjectParam = new JsonObject();
						jsonObjectParam.addProperty("SLCOMB", data);
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					}

				} else if (CMD_SET_SLOTNO_DOUBLE == cmdType) {
					if (TcnVendIF.getInstance().isDigital(data1)) {
						String data = data1 + "&" + (Integer.valueOf(data1)+1);
						JsonObject jsonObjectParam = null;
						jsonObjectParam = new JsonObject();
						jsonObjectParam.addProperty("SLCOMB", data);
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					}

				} else if (CMD_SET_SLOTNO_ALL_SINGLE == cmdType) {
					JsonObject jsonObjectParam = null;
					jsonObjectParam = new JsonObject();
					jsonObjectParam.addProperty("SLCOMB", "ALL|");
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
							null, null, null, null, null, jsonObjectParam));

//                } else if (CMD_SET_TEST_MODE == cmdType) {
////                    showTimeOut = 60*60;
////                    if (TcnBoardIF.getInstance().isMenuUseEventBus()) {
////
////                    } else {
//                        TcnBoardIF.getInstance().reqWriteDataShipTest(1, 60); //测试货道
////                    }
//

				} else if (CMD_SET_PARAMETERS == cmdType) {
					TcnVendIF.getInstance().LoggerDebug(TAG, "CMD_SET_PARAMETERS data1: "+data1+" data2: "+data2);
					if (TcnVendIF.getInstance().isNumeric(data2)) {
						TcnVendIF.getInstance().LoggerDebug(TAG, "CMD_SET_PARAMETERS 2 data2: "+data2);
						showTimeOut = 1;
//						TcnVendIF.getInstance().reqAlarmParamSetTime(Integer.parseInt(data2));
					}
				}
				else {

				}

				if (m_OutDialog == null) {
					m_OutDialog = new OutDialog(MenuSettingsStandJsActivity.this, "", getString(R.string.background_drive_setting));
					m_OutDialog.setShowTime(10000);
				}

				if (m_OutDialog != null) {
					m_OutDialog.setShowTime(showTimeOut);
					m_OutDialog.show();
				}

			}
		});

		builder.setNegativeButton(getString(R.string.background_backgroound_cancel), new DialogInterface.OnClickListener()
		{
			@Override
			public void onClick(DialogInterface dialog, int which)
			{

			}
		});
		builder.show();
	}

	private class MenuSetTitleBarListener implements Titlebar.TitleBarListener {

		@Override
		public void onClick(View v, int buttonId) {
			if (Titlebar.BUTTON_ID_BACK == buttonId) {
				MenuSettingsStandJsActivity.this.finish();
			}
		}
	}

	private SwitchButtonListener m_SwitchButtonListener = new SwitchButtonListener();
	private class SwitchButtonListener implements ButtonSwitch.ButtonListener {

		@Override
		public void onSwitched(View v, boolean isSwitchOn) {
			int iId = v.getId();
			if (R.id.menu_ys_light_check == iId) {
				TcnShareUseData.getInstance().setDropSensorCheck(isSwitchOn);
			} else {

			}
		}
	}
	private ButtonClickListener m_ButtonClickListener = new ButtonClickListener();
	private class ButtonClickListener implements View.OnClickListener {
		@Override
		public void onClick(View view) {
			int mId = view.getId();
			TcnVendIF.getInstance().LoggerDebug(TAG, "onClick()");
//			if (R.id.main_serport == mId) {
//				TcnVendIF.getInstance().LoggerDebug(TAG, "onClick() to SerialPortSetting");
//				Intent in = new Intent(MenuSettingsStandJsActivity.this, SerialPortSetting.class);
//				in.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//				startActivity(in);
//			}

		}
	}


	private ButtonEditClickListener m_ButtonEditClickListener= new ButtonEditClickListener();
	private class ButtonEditClickListener implements ButtonEditSelectD.ButtonListener {
		@Override
		public void onClick(View v, int buttonId) {
			if (null == v) {
				return;
			}
			if (TcnUtilityUI.isFastClick()) {
				return;
			}
			int id = v.getId();


			if (R.id.menu_spr_ship_slot == id) {
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					String strParam = menu_spr_ship_slot.getButtonEditInputText();
					if ((null == strParam) || (strParam.length() < 1)) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_drive_tips_input_slotno));
					} else {
						int slotNo = Integer.valueOf(strParam);//出货的货道号 dispensing slot number
						String shipMethod = PayMethod.PAYMETHED_WECHAT; //出货方法,微信支付出货，此处自己可以修改。 The shipping method is defined by the payment method, and the developer can replace WECHAT with the actual payment method.
						String amount = "0.1";    //支付的金额（元）,自己修改 This is a unit price, the developer can switch the unit price according to the country
						String tradeNo = "1811020095201811150126888";//支付订单号，每次出货，订单号不能一样，此处自己修改。 Transaction number, it cannot be the same number and should be different every time. you can modify it by yourself.
						TcnVendIF.getInstance().reqShip(slotNo,shipMethod,amount,tradeNo,50);
					}
				}
			} else if (R.id.menu_spr_ship_slot_test == id) {
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					String strParam = menu_spr_ship_slot_test.getButtonEditInputText();
					if ((null == strParam) || (strParam.length() < 1)) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_drive_tips_input_slotno));
					} else {
						Log.e("heng", "测试出货 strParam = " + strParam);
						TcnVendIF.getInstance().reqShipTest(Integer.parseInt(strParam));
					}
				}
			} else if (R.id.menu_ys_query_drive_fault == id) {
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					menu_ys_query_drive_fault.setButtonDisplayText("");
					String strParamSecond = menu_ys_query_drive_fault.getButtonEditTextSecond();
					if ((null == strParamSecond) || (strParamSecond.length() < 1)) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_lift_tips_select_floor_no));
					} else {
						if (strParamSecond.contains("~")) {
							int index = strParamSecond.indexOf("~");
							strParamSecond = strParamSecond.substring(0,index).trim();
						}
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS,0, TcnDriveCmdType.CMD_QUERY_STATUS,Integer.parseInt(strParamSecond),-1,-1,-1,false,
								null, null,null,null,null,null));
					}
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT == buttonId) {
//					showSelectDialog(-1,getString(R.string.background_drive_tips_select_cabinetno),menu_ys_query_drive_fault.getButtonEdit(), "",UIComBack.getInstance().getGroupListElevatorShow());
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT_SECOND == buttonId) {
					showSelectDialog(-1,getString(R.string.background_please_choose),menu_ys_query_drive_fault.getButtonEditSecond(), "",TcnParamStandJs.STAND_ITEM_QUERY);
				}
				else {

				}

			} else if (R.id.menu_ys_query_drive_info == id) {
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					menu_ys_query_drive_info.setButtonDisplayText("");
					EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS,0, TcnDriveCmdType.CMD_QUERY_MACHINE_INFO,-1,-1,-1,-1,false,
							null, null,null,null,null,null));

				}
			}
			else if (R.id.menu_ys_action == id) {
				// 动作执行
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					menu_ys_action.setButtonDisplayText("");
					String strParamSecond = menu_ys_action.getButtonEditTextSecond();
					if ((null == strParamSecond) || (strParamSecond.length() < 1)) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_lift_tips_select_floor_no));
					} else {
						JsonObject jsonObjectParam = null;
						if (strParamSecond.contains("~")) {
							int index = strParamSecond.indexOf("~");
                           /* int indexNext = strParamSecond.indexOf("~", index + 1);
                            String paramKey = strParamSecond.substring(0, index).trim();
                            String paramValue = strParamSecond.substring(index + 1, indexNext).trim();

                            TcnBoardIF.getInstance().LoggerDebug(TAG, "menu_ys_query_param paramKey: " + paramKey + " paramValue: " + paramValue);

                            jsonObjectParam = new JsonObject();
                            jsonObjectParam.addProperty(paramKey, paramValue); */

							String strDoType = strParamSecond.substring(0, index).trim();
							if (TcnVendIF.getInstance().isNumeric(strDoType)) {
								int doType = Integer.parseInt(strDoType);
								int paramValueint = -1;
								if (doType == 5 || doType == 200) {  //5寸屏请求年龄验证需要传入年龄
									String paramValue = menu_ys_action.getButtonEditInputText();
									try {
										paramValueint = Integer.parseInt(paramValue);
									} catch (Exception e) {
										TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_coffee_data_error));
									}
								}

								if (doType == 9){//售液机
									int indexNext = strParamSecond.indexOf("~", index + 1);
									int optType = Integer.parseInt(strParamSecond.substring(index + 1, indexNext).trim());
									String paramValue = menu_ys_action.getButtonEditInputText();
									try {
										if (strParamSecond.contains("{#}")){
											if (TextUtils.isEmpty(paramValue)){
												TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "请输入参数");
											} else {
												paramValueint = Integer.parseInt(paramValue);
												EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_ACTION_DO, doType, optType, paramValueint, -1, false,
														null, null, null, null, null, jsonObjectParam));
											}
										} else {
											EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_ACTION_DO, doType, optType, 0, -1, false,
													null, null, null, null, null, jsonObjectParam));
										}
									} catch (Exception e) {
										TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_coffee_data_error));
									}

								} else {
									EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_ACTION_DO, doType, paramValueint, 0, -1, false,
											null, null, null, null, null, jsonObjectParam));
								}
							} else if (strParamSecond.contains("TestSelectGoods~")) {
								String strSlotNo = menu_ys_action.getButtonEditInputText();
								if (TcnVendIF.getInstance().isDigital(strSlotNo)) {
									EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 2, Integer.parseInt(strSlotNo), -1, -1, false,
											null, null, null, null, null, jsonObjectParam));
								} else {
									EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 2, -1, -1, -1, false,
											null, null, null, null, null, jsonObjectParam));
								}

							} else if (strParamSecond.contains("TestShoppingCar~")) {
								EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 3, 25, -1, -1, false,
										null, null, null, null, null, jsonObjectParam));
							} else if (strParamSecond.contains("TestPickUpGoodsCode~")) {
								EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 4, -1, -1, -1, false,
										null, "12345678", null, null, null, jsonObjectParam));
							} else if (strParamSecond.contains("TestWaitPay~")) {
								EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 5, -1, -1, -1, false,
										null, null, null, null, null, jsonObjectParam));
							} else if (strParamSecond.contains("Title~")) {
								EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 6, -1, -1, -1, false,
										null, null, null, null, null, jsonObjectParam));
							} else if (strParamSecond.contains("Tips~")) {
								EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SHOW_PAGE, 7, -1, -1, -1, false,
										null, null, null, null, null, jsonObjectParam));
							} else if (strParamSecond.contains("Update~")) {
								EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_UPDATE_SOFT, -1, -1, -1, -1, false,
										null, null, null, null, null, null));
							}
							else {

							}

						}

					}
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT_SECOND == buttonId) {
					showSelectDialog(-1, getString(R.string.background_please_choose), menu_ys_action.getButtonEditSecond(), "", TcnParamStandJs.STAND_ITEM_ACTION);
				}
			} else if (R.id.menu_ys_query_param == id) {
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					menu_ys_query_param.setButtonDisplayText("");
					String strParamSecond = menu_ys_query_param.getButtonEditTextSecond();
					if ((null == strParamSecond) || (strParamSecond.length() < 1)) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_lift_tips_select_floor_no));
					} else {
						JsonObject jsonObjectParam = null;
						if (strParamSecond.contains("~")) {
							int index = strParamSecond.indexOf("~");
							int indexNext = strParamSecond.indexOf("~", index + 1);
							String paramKey = strParamSecond.substring(0, index).trim();
							String paramValue = strParamSecond.substring(index + 1, indexNext).trim();
							int paramValueInt = -1;
							try {
								paramValueInt = Integer.parseInt(paramValue);
							} catch (Exception e) {
								TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_coffee_data_error));
							}
							TcnVendIF.getInstance().LoggerDebug(TAG, "menu_ys_query_param paramKey: " + paramKey + " paramValue: " + paramValue);

							jsonObjectParam = new JsonObject();
							jsonObjectParam.addProperty(paramKey, paramValueInt);
						}
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_QUERY_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					}
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT == buttonId) {
//					showSelectDialog(-1,getString(R.string.background_drive_tips_select_cabinetno),menu_ys_query_param.getButtonEdit(), "",UIComBack.getInstance().getGroupListElevatorShow());
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT_SECOND == buttonId) {
					showSelectDialog(-1, getString(R.string.background_please_choose), menu_ys_query_param.getButtonEditSecond(), "", TcnParamStandJs.STAND_ITEM_PARAM_QUERY);
				} else {

				}
			} else if (R.id.menu_ys_set_param_select == id) {
				if (ButtonEditSelectD.BUTTON_ID_QUERY == buttonId) {
					menu_ys_set_param_select.setButtonDisplayText("");
					String strParamSecond = menu_ys_set_param_select.getButtonEditTextSecond();
					if ((null == strParamSecond) || (strParamSecond.length() < 1)) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_lift_tips_select_floor_no));
					} else {
						JsonObject jsonObjectParam = null;
						if (strParamSecond.contains("~")) {
							int index = strParamSecond.indexOf("~");
							int indexNext = strParamSecond.indexOf("~", index + 1);
							String paramKey = strParamSecond.substring(0, index).trim();
							String paramKey1 = null;
							String paramValue = menu_ys_set_param_select.getButtonEditInputText();
							int paramValueint = -1;
							try {
								paramValueint = Integer.parseInt(paramValue);
							} catch (Exception e) {
								TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.background_coffee_data_error));
							}

							jsonObjectParam = new JsonObject();
							if (indexNext > 0) {
								// 出现了两次
								paramKey1 = strParamSecond.substring(index + 1, indexNext).trim();
								if (paramKey.startsWith("CHLIQUID")) {
									JsonObject jsonObjectParam1 = new JsonObject();
									JsonArray jsonArray = new JsonArray();
									jsonObjectParam1.addProperty("INDEX", Integer.valueOf(paramKey1));
									jsonObjectParam1.addProperty("VALUE", Integer.valueOf(paramValue));
									jsonArray.add(jsonObjectParam1);
									jsonObjectParam.add("LIQUIDPARAM", jsonArray);

									if (Integer.valueOf(paramKey1) == 29){
//											TcnShareUseData.getInstance().setLiquidTime(Integer.valueOf(paramValue));
									}
								} else {
									JsonObject jsonObjectParam1 = new JsonObject();
									JsonArray jsonArray = new JsonArray();
									jsonObjectParam1.addProperty(paramKey1, paramValue);
									jsonArray.add(jsonObjectParam1);
									jsonObjectParam.add(paramKey, jsonArray);
								}

							} else {
								if (paramKey.startsWith("DRIVE")) {
									jsonObjectParam.addProperty(paramKey, paramValue);
								} else if (paramKey.startsWith("COMB")) {
									jsonObjectParam.addProperty("SLCOMB", paramValue);
								} else if (paramKey.startsWith("ARRAY")){
									jsonObjectParam.addProperty("SLARRAY", paramValue);
								} else if (paramKey.startsWith("SHAKE")){
									jsonObjectParam.addProperty("SLSHAKE", paramValue);
								} else if (paramKey.startsWith("SHAKE")){
									jsonObjectParam.addProperty("SLSHAKE", paramValue);
								} else {
									if (TcnUtilityUI.isDigital(paramValue)) {
										jsonObjectParam.addProperty(paramKey, paramValue);
									}
								}
							}

//							JsonObject jsonObjectParam1 = new JsonObject();
//							jsonObjectParam1.addProperty(paramKey1,paramValue1);
//							jsonObjectParam.addProperty(paramKey2,jsonObjectParam1.toString());
						}
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					}
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT == buttonId) {
//					showSelectDialog(-1,getString(R.string.background_drive_tips_select_cabinetno),menu_ys_query_param.getButtonEdit(), "",UIComBack.getInstance().getGroupListElevatorShow());
				} else if (ButtonEditSelectD.BUTTON_ID_SELECT_SECOND == buttonId) {
					showSelectDialog(-1, getString(R.string.background_please_choose), menu_ys_set_param_select.getButtonEditSecond(), "", TcnParamStandJs.STAND_ITEM_PARAM_SET);
				} else {

				}
			}
		}
	}

	@Subscribe(threadMode = ThreadMode.MAIN)
	public void onEventMainThread(MessageFromDrive event) {
		TcnVendIF.getInstance().LoggerDebug(TAG, "onEventMainThread() getMsgType: "+event.getMsgType()+" getIntData1: "+event.getIntData1()+" getIntData2: "+event.getIntData2()
				+" getStringData1: "+event.getStringData1()+" getStringData2: "+event.getStringData2()+" getJsonObject: "+event.getJsonObject());
		switch (event.getMsgType()) {
			case ConstantsDrive5inch.CMD_SEND_TO_UI_STRING:
				if (event.getIntData1() == 1) {
					// 具体的指令
					if (tv_read_cmd != null) {
						tv_read_cmd.setText(event.getStringData1());
					}
				} else if (event.getIntData1() == 2) {
					// 解析后的json
					if (tv_read_string != null) {
						if (event.getStringData1() != null) {
							tv_read_string.setText(event.getStringData1());
						}
					}
				}
				break;
			case ConstantsDrive5inch.CMD_QUERY_PARAMETERS:
				String sq = "";
				switch (event.getStringData1()) {
					case "CHTP":
						sq = event.getIntData1() + ";" + event.getIntData2() + ";" + event.getIntData3() + ";" + event.getIntData4();
						break;
					case "CHLEDP":
						sq = event.getIntData1() + ";" + event.getIntData2() ;
						break;
					case "CHGLP":
						sq = event.getIntData1() + ";" + event.getIntData2() ;
						break;
					case "CHMDBP":
						sq = event.getJsonObject().getAsString();
						break;
					case "CHSLP":
						sq = event.getIntData1() + ";" + event.getIntData2() + ";" + event.getIntData3() + ";" + event.getIntData4();
						break;

				}
				if (menu_ys_query_param != null) {
					menu_ys_query_param.setButtonDisplayText(sq);
				}
				break;
			case ConstantsDrive5inch.CMD_SET_PARAMETERS:
				if (event.getIntData1() == 0) {
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "设置成功");
				} else {
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "设置失败");
				}
				break;
			case ConstantsDrive5inch.CMD_SET_PERIPHERAL:
				break;
			case ConstantsDrive5inch.CMD_SET_ISSUED:
				break;
		}
	}

	private boolean isJsonObjectHasKey(JsonObject jsonObject, String key) {
		boolean bRet = false;
		if (null == jsonObject) {
			return bRet;
		}

		if (jsonObject.has(key)) {
			bRet = true;
		}

		return bRet;
	}

	private VendListener m_vendListener = new VendListener();
	private class VendListener implements TcnVendIF.VendEventListener {
		@SuppressLint("LongLogTag")
		@Override
		public void VendEvent(VendEventInfo cEventInfo) {
			TcnVendIF.getInstance().LoggerError(TAG, "VendListener cEventInfo :" + cEventInfo.toString());
			if (null == cEventInfo) {
				TcnVendIF.getInstance().LoggerError(TAG, "VendListener cEventInfo is null");
				return;
			}
			switch (cEventInfo.m_iEventID) {
				case TcnVendEventID.CMD_TEST_SLOT:
					if (cEventInfo.m_lParam3 == TcnVendEventResultID.SHIP_SHIPING) {
						if (m_OutDialog == null) {
							m_OutDialog = new OutDialog(MenuSettingsStandJsActivity.this, String.valueOf(cEventInfo.m_lParam1), getString(R.string.ui_base_notify_shipping));
						} else {
							m_OutDialog.setText(getString(R.string.ui_base_notify_shipping));
						}
						m_OutDialog.cleanData();
						m_OutDialog.setNumber(String.valueOf(cEventInfo.m_lParam1));
						m_OutDialog.show();
					} else if (cEventInfo.m_lParam3 == TcnVendEventResultID.SHIP_SUCCESS){
						//处理出货成功
						if (null != m_OutDialog) {
							m_OutDialog.cancel();
						}
						if (m_LoadingDialog == null) {
							m_LoadingDialog = new LoadingDialog(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_shipment_success), getString(R.string.ui_base_notify_receive_goods));
						} else {
							m_LoadingDialog.setLoadText(getString(R.string.ui_base_notify_shipment_success));
							m_LoadingDialog.setTitle(getString(R.string.ui_base_notify_receive_goods));
						}
						m_LoadingDialog.setShowTime(3);
						m_LoadingDialog.show();
					}else if (cEventInfo.m_lParam3 == TcnVendEventResultID.SHIP_FAIL){
						//处理出货失败
						if (null != m_OutDialog) {
							m_OutDialog.cancel();
						}
						if (null == m_LoadingDialog) {
							m_LoadingDialog = new LoadingDialog(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_shipment_fail), getString(R.string.ui_base_notify_contact_merchant));
						}
						m_LoadingDialog.setLoadText(getString(R.string.ui_base_notify_shipment_fail));
						m_LoadingDialog.setTitle(getString(R.string.ui_base_notify_contact_merchant));
						m_LoadingDialog.setShowTime(3);
						m_LoadingDialog.show();
					}
					break;
				case TcnVendEventID.CMD_SELF_CHECK:
//					menu_spr_self_check.setButtonDisplayText(cEventInfo.m_lParam4);
					break;

				case TcnVendEventID.COMMAND_SYSTEM_BUSY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4, 20).show();
					break;

				case TcnVendEventID.SERIAL_PORT_CONFIG_ERROR:
					Log.i(TAG, "SERIAL_PORT_CONFIG_ERROR");
					//TcnUtilityUI.getToast(m_MainActivity, getString(R.string.error_seriport));
					//打开串口错误，一般是串口配置出错 Error opening the serial port, usually the serial port configuration error
					break;
				case TcnVendEventID.SERIAL_PORT_SECURITY_ERROR:
					//打开串口错误，一般是串口配置出错 Error opening the serial port, usually the serial port configuration error
					break;
				case TcnVendEventID.SERIAL_PORT_UNKNOWN_ERROR:
					//打开串口错误，一般是串口配置出错 Error opening the serial port, usually the serial port configuration error
					break;
				case TcnVendEventID.COMMAND_SELECT_GOODS:  //选货成功  Select commodity successfully
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "选货成功"); //Select commodity successfully
					break;
				case TcnVendEventID.COMMAND_INVALID_SLOTNO:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_invalid_slot), 22).show();
					break;
				case TcnVendEventID.COMMAND_SOLD_OUT:
					if (cEventInfo.m_lParam1 > 0) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_aisle_name) + cEventInfo.m_lParam1 + getString(R.string.ui_base_notify_sold_out));
					} else {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_sold_out));
					}
					break;
				case TcnVendEventID.COMMAND_FAULT_SLOTNO:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.COMMAND_SHIPPING:    //正在出货 commodity is dispensing
					Log.e("heng", "出货中");
					if ((cEventInfo.m_lParam4 != null) && ((cEventInfo.m_lParam4).length() > 0)) {
						if (m_OutDialog == null) {
							m_OutDialog = new OutDialog(MenuSettingsStandJsActivity.this, String.valueOf(cEventInfo.m_lParam1),  getString(R.string.ui_base_notify_shipping));
						} else {
							m_OutDialog.setText( getString(R.string.ui_base_notify_shipping));
						}
						m_OutDialog.cleanData();
					} else {
						if (m_OutDialog == null) {
							m_OutDialog = new OutDialog(MenuSettingsStandJsActivity.this, String.valueOf(cEventInfo.m_lParam1), getString(R.string.ui_base_notify_shipping));
						} else {
							m_OutDialog.setText(MenuSettingsStandJsActivity.this.getString(R.string.ui_base_notify_shipping));
						}
					}
					m_OutDialog.setNumber(String.valueOf(cEventInfo.m_lParam1));
					m_OutDialog.show();
					break;

				case TcnVendEventID.COMMAND_SHIPMENT_SUCCESS:    //出货成功 commodity is dispensed successfully
					Log.e("heng", "出货成功");
					if (null != m_OutDialog) {
						m_OutDialog.cancel();
					}
					if (m_LoadingDialog == null) {
						m_LoadingDialog = new LoadingDialog(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_shipment_success), getString(R.string.ui_base_notify_receive_goods));
					} else {
						m_LoadingDialog.setLoadText(getString(R.string.ui_base_notify_shipment_success));
						m_LoadingDialog.setTitle(getString(R.string.ui_base_notify_receive_goods));
					}
					m_LoadingDialog.setShowTime(3);
					m_LoadingDialog.show();
					break;
				case TcnVendEventID.COMMAND_SHIPMENT_FAILURE:    //出货失败 commodity delivery failed
					Log.e("heng", "出货失败");
					if (null != m_OutDialog) {
						m_OutDialog.cancel();
					}
					if (null == m_LoadingDialog) {
						m_LoadingDialog = new LoadingDialog(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_shipment_fail), getString(R.string.ui_base_notify_contact_merchant));
					}
					m_LoadingDialog.setLoadText(getString(R.string.ui_base_notify_shipment_fail));
					m_LoadingDialog.setTitle(getString(R.string.ui_base_notify_contact_merchant));
					m_LoadingDialog.setShowTime(3);
					m_LoadingDialog.show();
					break;
				case TcnVendEventID.CMD_READ_DOOR_STATUS:  //门动作上报 Door action report
					if (TcnVendEventResultID.DO_CLOSE == cEventInfo.m_lParam1) {   //关门 close the door
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "关门", 20).show();
					} else if (TcnVendEventResultID.DO_OPEN == cEventInfo.m_lParam1) {   //开门 Open the door
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "开门", 20).show();
					}
					else {

					}
					break;
				case TcnVendEventID.TEMPERATURE_INFO:   //cEventInfo.m_lParam4  ：温度  temperature
//					if (m_main_temperature != null) {
//						m_main_temperature.setText(cEventInfo.m_lParam4);
//					}
					break;
				case TcnVendEventID.PROMPT_INFO:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_REQ_PERMISSION:     //授权访问文件夹 Authorize access to folders
					//请选择确定 Please select OK
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "请选择确定");
					ActivityCompat.requestPermissions(MenuSettingsStandJsActivity.this,TcnVendIF.getInstance().getPermission(cEventInfo.m_lParam4),126);
					break;
				case TcnVendEventID.MDB_RECIVE_PAPER_MONEY:
					String strBalance = TcnVendIF.getInstance().getBalance();  //余额 Balance
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4 + "元", 20).show(); //yuan
					break;
				case TcnVendEventID.MDB_RECIVE_COIN_MONEY:
					strBalance = TcnVendIF.getInstance().getBalance();  //余额  Balance
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4 + "元", 20).show();//yuan
					break;
				case TcnVendEventID.MDB_BALANCE_CHANGE:
					strBalance = TcnVendIF.getInstance().getBalance();  //余额  Balance
					break;
				case TcnVendEventID.MDB_PAYOUT_PAPERMONEY:
					if (cEventInfo.m_lParam1 == TcnVendEventResultID.MDB_PAYOUT_START) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_coin_back), 20).show();
					} else if (cEventInfo.m_lParam1 == TcnVendEventResultID.MDB_PAYOUT_END) {
						if ((cEventInfo.m_lParam4 != null) && ((cEventInfo.m_lParam4).length() > 0)) {
							TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
						} else {
							TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
						}

					} else {

					}

					break;
				case TcnVendEventID.MDB_PAYOUT_COINMONEY:
					if (cEventInfo.m_lParam1 == TcnVendEventResultID.MDB_PAYOUT_START) {
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, getString(R.string.ui_base_notify_coin_back));
					} else if (cEventInfo.m_lParam1 == TcnVendEventResultID.MDB_PAYOUT_END) {
						if ((cEventInfo.m_lParam4 != null) && ((cEventInfo.m_lParam4).length() > 0)) {
							TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
						} else {
							TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this,getString(R.string.ui_base_notify_coinback_success));
						}

					} else {

					}
					break;
				case TcnVendEventID.MDB_SHORT_CHANGE_PAPER:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.MDB_SHORT_CHANGE_COIN:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.MDB_SHORT_CHANGE:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_START_CARD_PAY:  //cEventInfo.m_lParam1:货道号  收到这个命令才表示可以刷卡           TcnVendIF.getInstance().reqCardPay的返回

					break;
				case TcnVendEventID.CMD_STOP_CARD_PAY:  //停止刷卡的返回            TcnVendIF.getInstance().reqStopCardPay 的返回

					break;
				case TcnVendEventID.CMD_CARD_PAY_FINISH:
					TcnVendIF.getInstance().LoggerInfoForce(TAG, "CMD_CARD_PAY_FINISH m_lParam1: "+cEventInfo.m_lParam1+" m_lParam2: "+cEventInfo.m_lParam2);
					if (cEventInfo.m_lParam1 == TcnVendEventResultID.SUCCESS) {         //刷卡扣费成功
						int slotNo = cEventInfo.m_lParam2;
						String amount = cEventInfo.m_lParam4;
						String tradeNo = TcnVendIF.getInstance().getTradeNoNew(slotNo);
						int vol = 30;
						TcnVendIF.getInstance().reqShip(cEventInfo.m_lParam2,PayMethod.PAYMETHED_MDB_CARD,amount,tradeNo,vol);      //此处调用出货命令
					} else {

					}
					break;
				case TcnVendEventID.CMD_CASH_PAYOUT_NORSP_CONTIN:       // //继续购买还是退币
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_STOPING_CARD_PAY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_REQING_CARD_PAY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_PAYOUTING_AND_LATTER_CARD_PAY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_WAITING_PAY_TIMEOUT_CARD_PAY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_WAITING_STOP_CARD_PAY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.CMD_REQ_CARD_CAN_PAY:
					TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, cEventInfo.m_lParam4);
					break;
				case TcnVendEventID.MDB_QUERY_PAPER_MONEY:   //查询到的纸币信息
					Gson gsonPaper = new Gson();
					List<MdbInfoBean> mdbInfoBeanPaperList = gsonPaper.fromJson(cEventInfo.m_lParam4, new TypeToken<List<MdbInfoBean>>() {}.getType());

					break;
				case TcnVendEventID.MDB_QUERY_COIN:   //   //查询到的硬币信息
					Gson gsonCoin = new Gson();
					List<MdbInfoBean> mdbInfoBeanCoinList = gsonCoin.fromJson(cEventInfo.m_lParam4, new TypeToken<List<MdbInfoBean>>() {}.getType());
					break;
				case TcnVendEventID.CMD_QUERY_SWIPE_STATUS:

					break;
				case TcnVendEventID.CMD_CARD_CONSUMED_SUCCESS:    //msg.arg1:货道号 刷卡消费成功 card pay success
					break;
				case TcnVendEventID.CMD_CARD_CONSUMED_FAIL:
					break;
				case TcnVendEventID.CMD_PAYOUT_AMOUNT:
					if (TcnVendEventResultID.MDB_PAYOUT_START == cEventInfo.m_lParam1) {        //开始退币

					} else if (TcnVendEventResultID.MDB_PAYOUT_END == cEventInfo.m_lParam1) {   //退币结束

					} else {

					}
					break;
				default:
					break;
			}
		}
	}

	/**
	 * 判断是否全部由数字组成
	 *
	 * @param data
	 * @return
	 */
	public boolean isDigital(String data) {
		if ((null == data) || (data.length() < 1)) {
			return false;
		}
		Pattern pattern = Pattern.compile("^[0-9]*$");
		return pattern.matcher(data).matches();
	}

	private AtomicInteger mSetSlotTypeCount = new AtomicInteger(1);
	private void setSlotType(String edStart, String edEnd, final int cmdType) {
		int start = -1, end = -1;
		if (TcnVendIF.getInstance().isDigital(edStart)) {
			start = Integer.parseInt(edStart);
			end = start;
		}
		if (TcnVendIF.getInstance().isDigital(edEnd)) {
			end = Integer.parseInt(edEnd);
		}
		if (start <= 0 || end <= 0 || start >= 255 || end >= 255) {
			TcnUtilityUI.getToast(this, getString(R.string.please_enter_sign));
			return;
		}
		final int max = Math.max(start, end);
		final int min = Math.min(start, end);
		mSetSlotTypeCount.set(max - min);
		ThreadPoolManager.getInstance().execute(new Runnable() {
			@SuppressLint("LongLogTag")
            @Override
			public void run() {
				//传下位机返回的货道信息
				for (int i = min; i <= max; i++) {
					Coil_info info = null;
					if (info == null) {
						mSetSlotTypeCount.decrementAndGet();
						TcnUtilityUI.getToast(MenuSettingsStandJsActivity.this, "setSlotType: 无货道信息: " + i);
						Log.d(TAG, "setSlotType: 无货道信息:" + i);
						continue;
					}
					Log.d(TAG, "setSlotType: 设置货道信息:" + i);
					if (cmdType == CMD_SET_SLOTNO_SPRING) {
						JsonObject jsonObjectParam = new JsonObject();
						jsonObjectParam.addProperty("SLSPRING", String.valueOf(info.getCoil_id()));
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					} else if (cmdType == CMD_SET_SLOTNO_BELTS) {
						JsonObject jsonObjectParam  = new JsonObject();
						jsonObjectParam.addProperty("SLBELT", String.valueOf(info.getCoil_id()));
						EventBus.getDefault().post(new MessageFromUI0203Crc(TcnDrivesConstant.BOARD_STAND_BOARD_JS, 0, TcnDriveCmdType.CMD_SET_PARAMETERS, -1, -1, -1, -1, false,
								null, null, null, null, null, jsonObjectParam));
					}
					SystemClock.sleep(300);
				}
			}
		});
	}
}
