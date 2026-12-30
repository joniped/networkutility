package com.ussdcode.tech;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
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
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.appbar.AppBarLayout;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class GeneralcodeActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String fontName = "";
	private String typeace = "";
	private String Code = "";
	
	private LinearLayout linear1;
	private ScrollView vscroll1;
	private LinearLayout linear2;
	private LinearLayout a;
	private LinearLayout b;
	private LinearLayout c;
	private LinearLayout d;
	private LinearLayout e;
	private LinearLayout f;
	private LinearLayout g;
	private LinearLayout linear10;
	private TextView textview1;
	private TextView textview13;
	private ImageView imageview1;
	private LinearLayout linear11;
	private TextView textview2;
	private TextView textview12;
	private ImageView imageview2;
	private LinearLayout linear12;
	private TextView textview4;
	private TextView textview8;
	private ImageView imageview3;
	private LinearLayout linear13;
	private TextView textview3;
	private TextView textview9;
	private ImageView imageview4;
	private LinearLayout linear14;
	private TextView textview5;
	private TextView textview10;
	private ImageView imageview5;
	private LinearLayout linear15;
	private TextView textview6;
	private TextView textview11;
	private ImageView imageview6;
	private LinearLayout linear16;
	private TextView textview7;
	private TextView textview14;
	private ImageView imageview7;
	
	private Intent intent = new Intent();
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.generalcode);
		initialize(_savedInstanceState);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.CALL_PHONE}, 1000);} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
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
		linear1 = findViewById(R.id.linear1);
		vscroll1 = findViewById(R.id.vscroll1);
		linear2 = findViewById(R.id.linear2);
		a = findViewById(R.id.a);
		b = findViewById(R.id.b);
		c = findViewById(R.id.c);
		d = findViewById(R.id.d);
		e = findViewById(R.id.e);
		f = findViewById(R.id.f);
		g = findViewById(R.id.g);
		linear10 = findViewById(R.id.linear10);
		textview1 = findViewById(R.id.textview1);
		textview13 = findViewById(R.id.textview13);
		imageview1 = findViewById(R.id.imageview1);
		linear11 = findViewById(R.id.linear11);
		textview2 = findViewById(R.id.textview2);
		textview12 = findViewById(R.id.textview12);
		imageview2 = findViewById(R.id.imageview2);
		linear12 = findViewById(R.id.linear12);
		textview4 = findViewById(R.id.textview4);
		textview8 = findViewById(R.id.textview8);
		imageview3 = findViewById(R.id.imageview3);
		linear13 = findViewById(R.id.linear13);
		textview3 = findViewById(R.id.textview3);
		textview9 = findViewById(R.id.textview9);
		imageview4 = findViewById(R.id.imageview4);
		linear14 = findViewById(R.id.linear14);
		textview5 = findViewById(R.id.textview5);
		textview10 = findViewById(R.id.textview10);
		imageview5 = findViewById(R.id.imageview5);
		linear15 = findViewById(R.id.linear15);
		textview6 = findViewById(R.id.textview6);
		textview11 = findViewById(R.id.textview11);
		imageview6 = findViewById(R.id.imageview6);
		linear16 = findViewById(R.id.linear16);
		textview7 = findViewById(R.id.textview7);
		textview14 = findViewById(R.id.textview14);
		imageview7 = findViewById(R.id.imageview7);
		dialog = new AlertDialog.Builder(this);
		
		imageview1.setOnClickListener(_v -> _USSD_Dial("565*0"));
		
		imageview2.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "32327"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview3.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "112"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview4.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "33811"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview5.setOnClickListener(_v -> _USSD_Dial("6820"));
		
		imageview6.setOnClickListener(_v -> _USSD_Dial("242"));
		
		imageview7.setOnClickListener(_v -> _USSD_Dial("288"));
	}
	
	private void initializeLogic() {
		a.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		b.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		c.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		d.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		e.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		f.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		g.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		_changeActivityFont("oko");
		vscroll1.setVerticalScrollBarEnabled(false);
	}
	
	@Override
	public void onBackPressed() {
		finish();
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
	
	
	public void _USSD_Dial(final String _code) {
		Code = "*"+_code+ Uri.encode("#");
		intent.setAction(Intent.ACTION_DIAL);
		intent.setData(Uri.parse("tel:".concat(Code)));
		startActivity(intent);
	}
	
	
	public void _USSD_Call(final String _code) {
		Code = "*"+_code+ Uri.encode("#");
		intent.setAction(Intent.ACTION_CALL);
		intent.setData(Uri.parse("tel:".concat(Code)));
		startActivity(intent);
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