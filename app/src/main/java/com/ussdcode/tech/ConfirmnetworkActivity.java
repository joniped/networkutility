package com.ussdcode.tech;

import android.animation.*;
import android.app.*;
import android.content.*;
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
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.appbar.AppBarLayout;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.regex.*;
import org.json.*;

public class ConfirmnetworkActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String fontName = "";
	private String typeace = "";
	
	private ArrayList<String> list_str = new ArrayList<>();
	
	private LinearLayout linear2;
	private LinearLayout linear1;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear3;
	private TextView textview2;
	private Spinner spinner1;
	
	private Intent intent = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.confirmnetwork);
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
		linear2 = findViewById(R.id.linear2);
		linear1 = findViewById(R.id.linear1);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		linear3 = findViewById(R.id.linear3);
		textview2 = findViewById(R.id.textview2);
		spinner1 = findViewById(R.id.spinner1);
		
		spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (_position == 0) textview2.setText("Airtel Nigeria");
				if (_position == 1) textview2.setText("Smile");
				if (_position == 2) textview2.setText("VisaFone");
				if (_position == 3) textview2.setText("VisaFone");
				if (_position == 4) textview2.setText("Multilinks");
				if (_position == 5) textview2.setText("StarComms");
				if (_position == 6) textview2.setText("StarComms");
				if (_position == 7) textview2.setText("Mtn Nigeria ");
				if (_position == 8) textview2.setText("VisaFone");
				if (_position == 9) textview2.setText("Glo Nigeria");
				if (_position == 10) textview2.setText("Mtn Nigeria");
				if (_position == 11) textview2.setText("Zoom Mobilev(reltel)");
				if (_position == 12) textview2.setText("Airtel Nigeria");
				if (_position == 13) textview2.setText("Multilinks");
				if (_position == 14) textview2.setText("Airtel Nigeria");
				if (_position == 15) textview2.setText("Mtn Nigeria");
				if (_position == 16) textview2.setText("Ntel");
				if (_position == 17) textview2.setText("Glo Nigeria");
				if (_position == 18) textview2.setText("Mtn Nigeria ");
				if (_position == 19) textview2.setText("Glo Nigeria");
				if (_position == 20) textview2.setText("Airtel Nigeria ");
				if (_position == 21) textview2.setText("9mobile");
				if (_position == 22) textview2.setText("Mtn Nigeria");
				if (_position == 23) textview2.setText("Glo Nigeria");
				if (_position == 24) textview2.setText("Airtel Nigeria");
				if (_position == 25) textview2.setText("Mtn Nigeria");
				if (_position == 26) textview2.setText("Mtn Nigeria");
				if (_position == 27) textview2.setText("Glo Nigeria");
				if (_position == 28) textview2.setText("Mtn Nigeria ");
				if (_position == 29) textview2.setText("9Mobile ");
				if (_position == 30) textview2.setText("StarComms");
				if (_position == 31) textview2.setText("Airtel Nigeria");
				if (_position == 32) textview2.setText("Mtn Nigeria");
				if (_position == 33) textview2.setText("Glo Nigeria");
				if (_position == 34) textview2.setText("Mtn Nigeria");
				if (_position == 35) textview2.setText("Airtel Nigeria");
				if (_position == 36) textview2.setText("9Mobile Nigeria");
				if (_position == 37) textview2.setText("9Mobile Nigeria");
			}
			
			@Override
			public void onNothingSelected(AdapterView<?> _param1) {
				
			}
		});
	}
	
	private void initializeLogic() {
		linear3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c) { this.setStroke(a, b); this.setColor(c); return this; } }.getIns((int)1, 0xFF000000, Color.TRANSPARENT));
		_Ui_design();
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
	
	
	public void _Ui_design() {
		list_str.add("0701");
		list_str.add("0702");
		list_str.add("07025");
		list_str.add("07026");
		list_str.add("07027");
		list_str.add("07028");
		list_str.add("07029");
		list_str.add("0703");
		list_str.add("0704");
		list_str.add("0705");
		list_str.add("0706");
		list_str.add("0707");
		list_str.add("0708");
		list_str.add("0709");
		list_str.add("0802");
		list_str.add("0803");
		list_str.add("0804");
		list_str.add("0805");
		list_str.add("0806");
		list_str.add("0807");
		list_str.add("0808");
		list_str.add("0809");
		list_str.add("0810");
		list_str.add("0811");
		list_str.add("0812");
		list_str.add("0813");
		list_str.add("0814");
		list_str.add("0815");
		list_str.add("0817");
		list_str.add("0818");
		list_str.add("0819");
		list_str.add("0902");
		list_str.add("0903");
		list_str.add("0904");
		list_str.add("0905");
		list_str.add("0906");
		list_str.add("0907");
		list_str.add("0908");
		list_str.add("0909");
		spinner1.setAdapter(new ArrayAdapter<String>(getBaseContext(), android.R.layout.simple_spinner_dropdown_item, list_str));
		spinner1.setSelection((int)(0));
		((ArrayAdapter)spinner1.getAdapter()).notifyDataSetChanged();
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