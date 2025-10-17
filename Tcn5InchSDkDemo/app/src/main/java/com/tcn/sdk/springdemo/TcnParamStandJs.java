package com.tcn.sdk.springdemo;

import android.content.Context;

public class TcnParamStandJs {
	private static Context mContext = null;
	public static String[] STAND_ITEM_QUERY = null;
	public static String[] STAND_ITEM_PARAM_QUERY = null;
	public static String[] STAND_ITEM_PARAM_SET = null;
	public static String[] STAND_ITEM_ACTION = null;


	public static void init(MenuSettingsStandJsActivity context) {
		mContext = context;

		STAND_ITEM_QUERY = new String[]{
				mContext.getString(R.string.inch_query_string1),mContext.getString(R.string.inch_query_string2),mContext.getString(R.string.inch_query_string3),
				mContext.getString(R.string.inch_query_string4),mContext.getString(R.string.inch_query_string5),mContext.getString(R.string.inch_query_string6),
				mContext.getString(R.string.inch_query_string7),mContext.getString(R.string.inch_query_string8),mContext.getString(R.string.inch_query_string9),
				mContext.getString(R.string.inch_query_string10),mContext.getString(R.string.inch_query_string11)
		};

		STAND_ITEM_PARAM_QUERY = new String[]{
				mContext.getString(R.string.inch_query_param_string1),mContext.getString(R.string.inch_query_param_string2),mContext.getString(R.string.inch_query_param_string3),
				mContext.getString(R.string.inch_query_param_string4),mContext.getString(R.string.inch_query_param_string5),
				mContext.getString(R.string.inch_query_param_string6),mContext.getString(R.string.inch_query_param_string7),mContext.getString(R.string.inch_query_param_string8),
				mContext.getString(R.string.inch_query_param_string9),mContext.getString(R.string.inch_query_param_string10),mContext.getString(R.string.inch_query_param_string11),
				mContext.getString(R.string.inch_query_param_string12),
				mContext.getString(R.string.inch_query_param_string13),mContext.getString(R.string.inch_query_param_string14),mContext.getString(R.string.inch_query_param_string15),
				mContext.getString(R.string.inch_query_param_string16),mContext.getString(R.string.inch_query_param_string17),
				mContext.getString(R.string.inch_query_param_string18),mContext.getString(R.string.inch_query_param_string19),
				mContext.getString(R.string.inch_query_param_string20),mContext.getString(R.string.inch_query_param_string21),
		};

		STAND_ITEM_PARAM_SET = new String[]{
				mContext.getString(R.string.inch_query_param_string1),mContext.getString(R.string.inch_query_param_string2),mContext.getString(R.string.inch_query_param_string3),
				mContext.getString(R.string.inch_query_param_string4),mContext.getString(R.string.inch_query_param_string5),
				mContext.getString(R.string.inch_query_param_string6),mContext.getString(R.string.inch_query_param_string7),mContext.getString(R.string.inch_query_param_string8),
				mContext.getString(R.string.inch_query_param_string9),mContext.getString(R.string.inch_query_param_string10),mContext.getString(R.string.inch_query_param_string11),
				mContext.getString(R.string.inch_query_param_string12),
				mContext.getString(R.string.inch_query_param_string13),mContext.getString(R.string.inch_query_param_string14),mContext.getString(R.string.inch_query_param_string15),
				mContext.getString(R.string.inch_query_param_string16),mContext.getString(R.string.inch_query_param_string17),
				mContext.getString(R.string.inch_query_param_string18),mContext.getString(R.string.inch_query_param_string19),
				mContext.getString(R.string.inch_query_param_string20),mContext.getString(R.string.inch_query_param_string21),
		};

		STAND_ITEM_ACTION = new String[]{
				mContext.getString(R.string.inch_action_string1), mContext.getString(R.string.inch_action_string2), mContext.getString(R.string.inch_action_string3),
				mContext.getString(R.string.inch_action_string4), mContext.getString(R.string.inch_action_string5),mContext.getString(R.string.inch_set_param_string52), mContext.getString(R.string.inch_action_string6),
				mContext.getString(R.string.inch_action_string7), mContext.getString(R.string.inch_action_string8), mContext.getString(R.string.inch_action_string9),
				mContext.getString(R.string.inch_action_string10), mContext.getString(R.string.inch_action_string11), mContext.getString(R.string.inch_action_string12),
				mContext.getString(R.string.inch_action_string13)
		};
	}
}
