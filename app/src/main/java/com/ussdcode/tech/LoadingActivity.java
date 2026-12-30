package com.ussdcode.tech;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.appbar.AppBarLayout;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class LoadingActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private DrawerLayout _drawer;
	private String fontName = "";
	private String typeace = "";
	
	private ScrollView vscroll2;
	private LinearLayout linear18;
	private LinearLayout linear38;
	private LinearLayout artmtn;
	private LinearLayout linear21;
	private LinearLayout linear24;
	private LinearLayout linear25;
	private LinearLayout linear26;
	private LinearLayout linear37;
	private ImageView imageview25;
	private TextView textview22;
	private LinearLayout mtn;
	private LinearLayout linear39;
	private LinearLayout airtel;
	private ImageView imageview9;
	private TextView textview7;
	private ImageView imageview11;
	private TextView textview8;
	private LinearLayout lglo;
	private LinearLayout linear40;
	private LinearLayout mobile;
	private ImageView imageview22;
	private TextView textview19;
	private ImageView imageview23;
	private TextView textview20;
	private LinearLayout bank;
	private ImageView imageview21;
	private TextView textview18;
	private LinearLayout general;
	private LinearLayout linear41;
	private LinearLayout swift;
	private ImageView imageview19;
	private TextView textview16;
	private ImageView imageview20;
	private TextView textview17;
	private LinearLayout confirm;
	private ImageView imageview24;
	private TextView textview21;
	private LinearLayout linear_adview;
	private LinearLayout _drawer_linea_drawer;
	private LinearLayout _drawer_appicon;
	private LinearLayout _drawer_li_mtn;
	private LinearLayout _drawer_li_airtel;
	private LinearLayout _drawer_li_glo;
	private LinearLayout _drawer_li_9mob;
	private LinearLayout _drawer_li_swiftcode;
	private LinearLayout _drawer_li_generalcode;
	private LinearLayout _drawer_li_bankcode;
	private LinearLayout _drawer_li_confirm;
	private LinearLayout _drawer_linear25;
	private ImageView _drawer_imageview17;
	private ImageView _drawer_imageview19;
	private TextView _drawer_textview1;
	private ImageView _drawer_imageview21;
	private TextView _drawer_textview2;
	private ImageView _drawer_imageview22;
	private TextView _drawer_textview3;
	private ImageView _drawer_imageview23;
	private TextView _drawer_textview4;
	private ImageView _drawer_imageview24;
	private TextView _drawer_textview5;
	private ImageView _drawer_imageview25;
	private TextView _drawer_textview6;
	private ImageView _drawer_imageview26;
	private TextView _drawer_textview7;
	private ImageView _drawer_imageview27;
	private TextView _drawer_textview8;
	private TextView _drawer_textview9;
	private TextView _drawer_textview10;
	
	private Intent intent = new Intent();
	private RequestNetwork no;
	private RequestNetwork.RequestListener _no_request_listener;
	private Intent i = new Intent();
	private AlertDialog.Builder dialog;
	private Intent intent_firebase = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.loading);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		_drawer = findViewById(R.id._drawer);
		ActionBarDrawerToggle _toggle = new ActionBarDrawerToggle(LoadingActivity.this, _drawer, _toolbar, R.string.app_name, R.string.app_name);
		_drawer.addDrawerListener(_toggle);
		_toggle.syncState();
		
		LinearLayout _nav_view = findViewById(R.id._nav_view);
		
		vscroll2 = findViewById(R.id.vscroll2);
		linear18 = findViewById(R.id.linear18);
		linear38 = findViewById(R.id.linear38);
		artmtn = findViewById(R.id.artmtn);
		linear21 = findViewById(R.id.linear21);
		linear24 = findViewById(R.id.linear24);
		linear25 = findViewById(R.id.linear25);
		linear26 = findViewById(R.id.linear26);
		linear37 = findViewById(R.id.linear37);
		imageview25 = findViewById(R.id.imageview25);
		textview22 = findViewById(R.id.textview22);
		mtn = findViewById(R.id.mtn);
		linear39 = findViewById(R.id.linear39);
		airtel = findViewById(R.id.airtel);
		imageview9 = findViewById(R.id.imageview9);
		textview7 = findViewById(R.id.textview7);
		imageview11 = findViewById(R.id.imageview11);
		textview8 = findViewById(R.id.textview8);
		lglo = findViewById(R.id.lglo);
		linear40 = findViewById(R.id.linear40);
		mobile = findViewById(R.id.mobile);
		imageview22 = findViewById(R.id.imageview22);
		textview19 = findViewById(R.id.textview19);
		imageview23 = findViewById(R.id.imageview23);
		textview20 = findViewById(R.id.textview20);
		bank = findViewById(R.id.bank);
		imageview21 = findViewById(R.id.imageview21);
		textview18 = findViewById(R.id.textview18);
		general = findViewById(R.id.general);
		linear41 = findViewById(R.id.linear41);
		swift = findViewById(R.id.swift);
		imageview19 = findViewById(R.id.imageview19);
		textview16 = findViewById(R.id.textview16);
		imageview20 = findViewById(R.id.imageview20);
		textview17 = findViewById(R.id.textview17);
		confirm = findViewById(R.id.confirm);
		imageview24 = findViewById(R.id.imageview24);
		textview21 = findViewById(R.id.textview21);
		linear_adview = findViewById(R.id.linear_adview);
		_drawer_linea_drawer = _nav_view.findViewById(R.id.linea_drawer);
		_drawer_appicon = _nav_view.findViewById(R.id.appicon);
		_drawer_li_mtn = _nav_view.findViewById(R.id.li_mtn);
		_drawer_li_airtel = _nav_view.findViewById(R.id.li_airtel);
		_drawer_li_glo = _nav_view.findViewById(R.id.li_glo);
		_drawer_li_9mob = _nav_view.findViewById(R.id.li_9mob);
		_drawer_li_swiftcode = _nav_view.findViewById(R.id.li_swiftcode);
		_drawer_li_generalcode = _nav_view.findViewById(R.id.li_generalcode);
		_drawer_li_bankcode = _nav_view.findViewById(R.id.li_bankcode);
		_drawer_li_confirm = _nav_view.findViewById(R.id.li_confirm);
		_drawer_linear25 = _nav_view.findViewById(R.id.linear25);
		_drawer_imageview17 = _nav_view.findViewById(R.id.imageview17);
		_drawer_imageview19 = _nav_view.findViewById(R.id.imageview19);
		_drawer_textview1 = _nav_view.findViewById(R.id.textview1);
		_drawer_imageview21 = _nav_view.findViewById(R.id.imageview21);
		_drawer_textview2 = _nav_view.findViewById(R.id.textview2);
		_drawer_imageview22 = _nav_view.findViewById(R.id.imageview22);
		_drawer_textview3 = _nav_view.findViewById(R.id.textview3);
		_drawer_imageview23 = _nav_view.findViewById(R.id.imageview23);
		_drawer_textview4 = _nav_view.findViewById(R.id.textview4);
		_drawer_imageview24 = _nav_view.findViewById(R.id.imageview24);
		_drawer_textview5 = _nav_view.findViewById(R.id.textview5);
		_drawer_imageview25 = _nav_view.findViewById(R.id.imageview25);
		_drawer_textview6 = _nav_view.findViewById(R.id.textview6);
		_drawer_imageview26 = _nav_view.findViewById(R.id.imageview26);
		_drawer_textview7 = _nav_view.findViewById(R.id.textview7);
		_drawer_imageview27 = _nav_view.findViewById(R.id.imageview27);
		_drawer_textview8 = _nav_view.findViewById(R.id.textview8);
		_drawer_textview9 = _nav_view.findViewById(R.id.textview9);
		_drawer_textview10 = _nav_view.findViewById(R.id.textview10);
		no = new RequestNetwork(this);
		dialog = new AlertDialog.Builder(this);
		
		imageview25.setOnClickListener(_v -> _drawer.openDrawer(GravityCompat.START));
		
		imageview9.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), MtnActivity.class);
			startActivity(intent);
		});
		
		imageview11.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), AirtelActivity.class);
			startActivity(intent);
		});
		
		imageview22.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), MobileActivity.class);
			startActivity(intent);
		});
		
		imageview23.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), GloActivity.class);
			startActivity(intent);
		});
		
		imageview21.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), BankcodeActivity.class);
			startActivity(intent);
		});
		
		imageview19.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), GeneralcodeActivity.class);
			startActivity(intent);
		});
		
		imageview20.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), SwiftcodeActivity.class);
			startActivity(intent);
		});
		
		imageview24.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), ConfirmnetworkActivity.class);
			startActivity(intent);
		});
		
		_no_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_drawer_li_mtn.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), MtnActivity.class);
			startActivity(i);
		});
		
		_drawer_li_airtel.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), AirtelActivity.class);
			startActivity(i);
		});
		
		_drawer_li_glo.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), GloActivity.class);
			startActivity(i);
		});
		
		_drawer_li_9mob.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), MobileActivity.class);
			startActivity(i);
		});
		
		_drawer_li_swiftcode.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), SwiftcodeActivity.class);
			startActivity(i);
		});
		
		_drawer_li_generalcode.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), GeneralcodeActivity.class);
			startActivity(i);
		});
		
		_drawer_li_bankcode.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), BankcodeActivity.class);
			startActivity(i);
		});
		
		_drawer_li_confirm.setOnClickListener(_v -> {
			i.setClass(getApplicationContext(), ConfirmnetworkActivity.class);
			startActivity(i);
		});
	}
	
	private void initializeLogic() {
		mtn.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		airtel.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		lglo.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		mobile.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		bank.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		general.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		swift.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		confirm.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF9E9E9E, 0xFFFFFFFF));
		_changeActivityFont("oko");
		no.startRequestNetwork(RequestNetworkController.GET, "https://google.com", "NetworkUtility ", _no_request_listener);
		getSupportActionBar().hide();
		vscroll2.setVerticalScrollBarEnabled(false);
		final LinearLayout _nav_view = (LinearLayout) findViewById(R.id._nav_view); _nav_view.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT));
	}
	
	@Override
	public void onBackPressed() {
		dialog.setMessage("Are You Sure You Want To Exit ");
		dialog.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				finishAffinity();
			}
		});
		dialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				
			}
		});
		dialog.setNeutralButton("Rate Us", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				i.setAction(Intent.ACTION_VIEW);
				i.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.ussdcode.tech"));
				startActivity(i);
			}
		});
		dialog.create().show();
	}
	public void _changeActivityFont(final String _fontname) {
		fontName = "fonts/".concat(_fontname.concat(".ttf"));
		overrideFonts(this,getWindow().getDecorView()); 
	} 
	private void overrideFonts(final android.content.Context context, final View v) {
		
		try {
			Typeface 
			typeace = Typeface.createFromAsset(getAssets(), fontName);;
			if ((v instanceof ViewGroup)) {
				ViewGroup vg = (ViewGroup) v;
				for (int i = 0;
				i < vg.getChildCount();
				i++) {
					View child = vg.getChildAt(i);
					overrideFonts(context, child);
				}
			} else {
				if ((v instanceof TextView)) {
					((TextView) v).setTypeface(typeace);
				} else {
					if ((v instanceof EditText )) {
						((EditText) v).setTypeface(typeace);
					} else {
						if ((v instanceof Button)) {
							((Button) v).setTypeface(typeace);
						}
					}
				}
			}
		}
		catch(Exception e)
		
		{
			SketchwareUtil.showMessage(getApplicationContext(), "Error Loading Font");
		};
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx)) _result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}