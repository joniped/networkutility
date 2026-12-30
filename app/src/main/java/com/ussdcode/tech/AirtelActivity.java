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

public class AirtelActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String fontName = "";
	private String typeace = "";
	private String Code = "";
	
	private ScrollView vscroll2;
	private LinearLayout linear4;
	private LinearLayout linear5;
	private LinearLayout a;
	private LinearLayout b;
	private LinearLayout c;
	private LinearLayout d;
	private LinearLayout e;
	private LinearLayout f;
	private LinearLayout g;
	private LinearLayout h;
	private LinearLayout i;
	private LinearLayout j;
	private LinearLayout k;
	private LinearLayout linear40;
	private LinearLayout l;
	private LinearLayout m;
	private LinearLayout n;
	private LinearLayout q;
	private LinearLayout r;
	private LinearLayout s;
	private ImageView imageview2;
	private LinearLayout linear15;
	private TextView textview5;
	private TextView textview3;
	private ImageView imageview3;
	private LinearLayout linear17;
	private TextView textview6;
	private TextView textview7;
	private ImageView imageview4;
	private LinearLayout linear19;
	private TextView textview8;
	private TextView textview9;
	private ImageView imageview5;
	private LinearLayout linear21;
	private TextView textview10;
	private TextView textview11;
	private ImageView imageview6;
	private LinearLayout linear23;
	private TextView textview12;
	private TextView textview13;
	private ImageView imageview7;
	private LinearLayout linear31;
	private TextView textview20;
	private TextView textview21;
	private ImageView imageview11;
	private LinearLayout linear35;
	private TextView textview24;
	private TextView textview25;
	private ImageView imageview13;
	private LinearLayout linear47;
	private TextView textview36;
	private TextView textview37;
	private ImageView imageview19;
	private LinearLayout linear29;
	private TextView textview18;
	private TextView textview19;
	private ImageView imageview10;
	private LinearLayout linear33;
	private TextView textview22;
	private TextView textview23;
	private ImageView imageview12;
	private LinearLayout linear25;
	private TextView textview14;
	private TextView textview15;
	private ImageView imageview8;
	private LinearLayout linear41;
	private TextView textview30;
	private TextView textview31;
	private ImageView imageview16;
	private LinearLayout linear27;
	private TextView textview16;
	private TextView textview17;
	private ImageView imageview9;
	private LinearLayout linear37;
	private TextView textview26;
	private TextView textview27;
	private ImageView imageview14;
	private LinearLayout linear49;
	private TextView textview38;
	private TextView textview39;
	private ImageView imageview20;
	private LinearLayout linear53;
	private TextView textview42;
	private TextView textview43;
	private ImageView imageview22;
	private LinearLayout linear51;
	private TextView textview40;
	private TextView textview41;
	private ImageView imageview21;
	private LinearLayout linear39;
	private TextView textview28;
	private TextView textview29;
	private ImageView imageview15;
	
	private Intent intent = new Intent();
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.airtel);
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
		vscroll2 = findViewById(R.id.vscroll2);
		linear4 = findViewById(R.id.linear4);
		linear5 = findViewById(R.id.linear5);
		a = findViewById(R.id.a);
		b = findViewById(R.id.b);
		c = findViewById(R.id.c);
		d = findViewById(R.id.d);
		e = findViewById(R.id.e);
		f = findViewById(R.id.f);
		g = findViewById(R.id.g);
		h = findViewById(R.id.h);
		i = findViewById(R.id.i);
		j = findViewById(R.id.j);
		k = findViewById(R.id.k);
		linear40 = findViewById(R.id.linear40);
		l = findViewById(R.id.l);
		m = findViewById(R.id.m);
		n = findViewById(R.id.n);
		q = findViewById(R.id.q);
		r = findViewById(R.id.r);
		s = findViewById(R.id.s);
		imageview2 = findViewById(R.id.imageview2);
		linear15 = findViewById(R.id.linear15);
		textview5 = findViewById(R.id.textview5);
		textview3 = findViewById(R.id.textview3);
		imageview3 = findViewById(R.id.imageview3);
		linear17 = findViewById(R.id.linear17);
		textview6 = findViewById(R.id.textview6);
		textview7 = findViewById(R.id.textview7);
		imageview4 = findViewById(R.id.imageview4);
		linear19 = findViewById(R.id.linear19);
		textview8 = findViewById(R.id.textview8);
		textview9 = findViewById(R.id.textview9);
		imageview5 = findViewById(R.id.imageview5);
		linear21 = findViewById(R.id.linear21);
		textview10 = findViewById(R.id.textview10);
		textview11 = findViewById(R.id.textview11);
		imageview6 = findViewById(R.id.imageview6);
		linear23 = findViewById(R.id.linear23);
		textview12 = findViewById(R.id.textview12);
		textview13 = findViewById(R.id.textview13);
		imageview7 = findViewById(R.id.imageview7);
		linear31 = findViewById(R.id.linear31);
		textview20 = findViewById(R.id.textview20);
		textview21 = findViewById(R.id.textview21);
		imageview11 = findViewById(R.id.imageview11);
		linear35 = findViewById(R.id.linear35);
		textview24 = findViewById(R.id.textview24);
		textview25 = findViewById(R.id.textview25);
		imageview13 = findViewById(R.id.imageview13);
		linear47 = findViewById(R.id.linear47);
		textview36 = findViewById(R.id.textview36);
		textview37 = findViewById(R.id.textview37);
		imageview19 = findViewById(R.id.imageview19);
		linear29 = findViewById(R.id.linear29);
		textview18 = findViewById(R.id.textview18);
		textview19 = findViewById(R.id.textview19);
		imageview10 = findViewById(R.id.imageview10);
		linear33 = findViewById(R.id.linear33);
		textview22 = findViewById(R.id.textview22);
		textview23 = findViewById(R.id.textview23);
		imageview12 = findViewById(R.id.imageview12);
		linear25 = findViewById(R.id.linear25);
		textview14 = findViewById(R.id.textview14);
		textview15 = findViewById(R.id.textview15);
		imageview8 = findViewById(R.id.imageview8);
		linear41 = findViewById(R.id.linear41);
		textview30 = findViewById(R.id.textview30);
		textview31 = findViewById(R.id.textview31);
		imageview16 = findViewById(R.id.imageview16);
		linear27 = findViewById(R.id.linear27);
		textview16 = findViewById(R.id.textview16);
		textview17 = findViewById(R.id.textview17);
		imageview9 = findViewById(R.id.imageview9);
		linear37 = findViewById(R.id.linear37);
		textview26 = findViewById(R.id.textview26);
		textview27 = findViewById(R.id.textview27);
		imageview14 = findViewById(R.id.imageview14);
		linear49 = findViewById(R.id.linear49);
		textview38 = findViewById(R.id.textview38);
		textview39 = findViewById(R.id.textview39);
		imageview20 = findViewById(R.id.imageview20);
		linear53 = findViewById(R.id.linear53);
		textview42 = findViewById(R.id.textview42);
		textview43 = findViewById(R.id.textview43);
		imageview22 = findViewById(R.id.imageview22);
		linear51 = findViewById(R.id.linear51);
		textview40 = findViewById(R.id.textview40);
		textview41 = findViewById(R.id.textview41);
		imageview21 = findViewById(R.id.imageview21);
		linear39 = findViewById(R.id.linear39);
		textview28 = findViewById(R.id.textview28);
		textview29 = findViewById(R.id.textview29);
		imageview15 = findViewById(R.id.imageview15);
		dialog = new AlertDialog.Builder(this);
		
		imageview3.setOnClickListener(_v -> _USSD_Call("310"));
		
		imageview4.setOnClickListener(_v -> _USSD_Call("323"));
		
		imageview5.setOnClickListener(_v -> _USSD_Call("323*4"));
		
		imageview6.setOnClickListener(_v -> _USSD_Call("123*3*4"));
		
		imageview11.setOnClickListener(_v -> _USSD_Call("111"));
		
		imageview13.setOnClickListener(_v -> _USSD_Call("121"));
		
		imageview19.setOnClickListener(_v -> _USSD_Dial("121*1232"));
		
		imageview10.setOnClickListener(_v -> _USSD_Call("444"));
		
		imageview12.setOnClickListener(_v -> _USSD_Dial("555*0000"));
		
		imageview8.setOnClickListener(_v -> _USSD_Call("303"));
		
		imageview16.setOnClickListener(_v -> _USSD_Call("901"));
		
		imageview9.setOnClickListener(_v -> _USSD_Call("140*080977764"));
		
		imageview14.setOnClickListener(_v -> _USSD_Call("791"));
		
		imageview20.setOnClickListener(_v -> _USSD_Call("312"));
		
		imageview22.setOnClickListener(_v -> _USSD_Call("412"));
		
		imageview21.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "  text 2U RECIPENTNUMBER AMOUNT PIN to 432"));
			SketchwareUtil.showMessage(getApplicationContext(), "copied");
		});
		
		imageview15.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "text  Pin OLD-PIN NEW-PIN to 432"));
			SketchwareUtil.showMessage(getApplicationContext(), "copied ");
		});
	}
	
	private void initializeLogic() {
		a.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		b.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		c.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		d.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		e.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		f.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		g.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		h.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		i.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		j.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		k.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		l.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		m.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		n.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		r.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		_changeActivityFont("oko");
		vscroll2.setVerticalScrollBarEnabled(false);
		s.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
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
	
	
	public void _USSD_Call(final String _code) {
		Code = "*"+_code+ Uri.encode("#");
		intent.setAction(Intent.ACTION_CALL);
		intent.setData(Uri.parse("tel:".concat(Code)));
		startActivity(intent);
	}
	
	
	public void _USSD_Dial(final String _code) {
		Code = "*"+_code+ Uri.encode("#");
		intent.setAction(Intent.ACTION_DIAL);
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