package com.ussdcode.tech;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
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

public class BankcodeActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String fontName = "";
	private String typeace = "";
	private String Code = "";
	
	private LinearLayout linear1;
	private ScrollView vscroll1;
	private LinearLayout linear3;
	private LinearLayout a;
	private LinearLayout b;
	private LinearLayout c;
	private LinearLayout d;
	private LinearLayout e;
	private LinearLayout f;
	private LinearLayout g;
	private LinearLayout h;
	private LinearLayout j;
	private LinearLayout k;
	private LinearLayout l;
	private LinearLayout m;
	private LinearLayout n;
	private LinearLayout o;
	private LinearLayout p;
	private LinearLayout q;
	private LinearLayout r;
	private LinearLayout linear15;
	private TextView textview5;
	private TextView textview3;
	private ImageView imageview2;
	private LinearLayout linear16;
	private TextView textview24;
	private TextView textview6;
	private ImageView imageview3;
	private LinearLayout linear39;
	private TextView textview27;
	private TextView textview28;
	private ImageView imageview19;
	private LinearLayout linear18;
	private TextView textview29;
	private TextView textview8;
	private ImageView imageview5;
	private LinearLayout linear19;
	private TextView textview30;
	private TextView textview9;
	private ImageView imageview6;
	private LinearLayout linear20;
	private TextView textview31;
	private TextView textview10;
	private ImageView imageview7;
	private LinearLayout linear21;
	private TextView textview33;
	private TextView textview11;
	private ImageView imageview10;
	private LinearLayout linear22;
	private TextView textview34;
	private TextView textview12;
	private ImageView imageview9;
	private LinearLayout linear23;
	private TextView textview35;
	private TextView textview13;
	private ImageView imageview12;
	private LinearLayout linear24;
	private TextView textview36;
	private TextView textview14;
	private ImageView imageview11;
	private LinearLayout linear37;
	private TextView textview37;
	private TextView textview21;
	private ImageView imageview13;
	private LinearLayout linear34;
	private TextView textview38;
	private TextView textview17;
	private ImageView imageview14;
	private LinearLayout linear32;
	private TextView textview39;
	private TextView textview15;
	private ImageView imageview15;
	private LinearLayout linear35;
	private TextView textview40;
	private TextView textview18;
	private ImageView imageview20;
	private LinearLayout linear36;
	private TextView textview41;
	private TextView textview19;
	private ImageView imageview21;
	private LinearLayout linear38;
	private TextView textview26;
	private TextView textview23;
	private ImageView imageview22;
	private LinearLayout linear41;
	private TextView textview44;
	private TextView textview43;
	private ImageView imageview23;
	
	private Intent i = new Intent();
	private Intent intent = new Intent();
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.bankcode);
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
		linear3 = findViewById(R.id.linear3);
		a = findViewById(R.id.a);
		b = findViewById(R.id.b);
		c = findViewById(R.id.c);
		d = findViewById(R.id.d);
		e = findViewById(R.id.e);
		f = findViewById(R.id.f);
		g = findViewById(R.id.g);
		h = findViewById(R.id.h);
		j = findViewById(R.id.j);
		k = findViewById(R.id.k);
		l = findViewById(R.id.l);
		m = findViewById(R.id.m);
		n = findViewById(R.id.n);
		o = findViewById(R.id.o);
		p = findViewById(R.id.p);
		q = findViewById(R.id.q);
		r = findViewById(R.id.r);
		linear15 = findViewById(R.id.linear15);
		textview5 = findViewById(R.id.textview5);
		textview3 = findViewById(R.id.textview3);
		imageview2 = findViewById(R.id.imageview2);
		linear16 = findViewById(R.id.linear16);
		textview24 = findViewById(R.id.textview24);
		textview6 = findViewById(R.id.textview6);
		imageview3 = findViewById(R.id.imageview3);
		linear39 = findViewById(R.id.linear39);
		textview27 = findViewById(R.id.textview27);
		textview28 = findViewById(R.id.textview28);
		imageview19 = findViewById(R.id.imageview19);
		linear18 = findViewById(R.id.linear18);
		textview29 = findViewById(R.id.textview29);
		textview8 = findViewById(R.id.textview8);
		imageview5 = findViewById(R.id.imageview5);
		linear19 = findViewById(R.id.linear19);
		textview30 = findViewById(R.id.textview30);
		textview9 = findViewById(R.id.textview9);
		imageview6 = findViewById(R.id.imageview6);
		linear20 = findViewById(R.id.linear20);
		textview31 = findViewById(R.id.textview31);
		textview10 = findViewById(R.id.textview10);
		imageview7 = findViewById(R.id.imageview7);
		linear21 = findViewById(R.id.linear21);
		textview33 = findViewById(R.id.textview33);
		textview11 = findViewById(R.id.textview11);
		imageview10 = findViewById(R.id.imageview10);
		linear22 = findViewById(R.id.linear22);
		textview34 = findViewById(R.id.textview34);
		textview12 = findViewById(R.id.textview12);
		imageview9 = findViewById(R.id.imageview9);
		linear23 = findViewById(R.id.linear23);
		textview35 = findViewById(R.id.textview35);
		textview13 = findViewById(R.id.textview13);
		imageview12 = findViewById(R.id.imageview12);
		linear24 = findViewById(R.id.linear24);
		textview36 = findViewById(R.id.textview36);
		textview14 = findViewById(R.id.textview14);
		imageview11 = findViewById(R.id.imageview11);
		linear37 = findViewById(R.id.linear37);
		textview37 = findViewById(R.id.textview37);
		textview21 = findViewById(R.id.textview21);
		imageview13 = findViewById(R.id.imageview13);
		linear34 = findViewById(R.id.linear34);
		textview38 = findViewById(R.id.textview38);
		textview17 = findViewById(R.id.textview17);
		imageview14 = findViewById(R.id.imageview14);
		linear32 = findViewById(R.id.linear32);
		textview39 = findViewById(R.id.textview39);
		textview15 = findViewById(R.id.textview15);
		imageview15 = findViewById(R.id.imageview15);
		linear35 = findViewById(R.id.linear35);
		textview40 = findViewById(R.id.textview40);
		textview18 = findViewById(R.id.textview18);
		imageview20 = findViewById(R.id.imageview20);
		linear36 = findViewById(R.id.linear36);
		textview41 = findViewById(R.id.textview41);
		textview19 = findViewById(R.id.textview19);
		imageview21 = findViewById(R.id.imageview21);
		linear38 = findViewById(R.id.linear38);
		textview26 = findViewById(R.id.textview26);
		textview23 = findViewById(R.id.textview23);
		imageview22 = findViewById(R.id.imageview22);
		linear41 = findViewById(R.id.linear41);
		textview44 = findViewById(R.id.textview44);
		textview43 = findViewById(R.id.textview43);
		imageview23 = findViewById(R.id.imageview23);
		dialog = new AlertDialog.Builder(this);
		
		imageview2.setOnClickListener(_v -> _USSD_Dial("901"));
		
		imageview3.setOnClickListener(_v -> _USSD_Dial("426"));
		
		imageview19.setOnClickListener(_v -> _USSD_Dial("326"));
		
		imageview5.setOnClickListener(_v -> _USSD_Dial("329"));
		
		imageview6.setOnClickListener(_v -> _USSD_Dial("770"));
		
		imageview7.setOnClickListener(_v -> _USSD_Dial("894"));
		
		imageview10.setOnClickListener(_v -> _USSD_Dial("737"));
		
		imageview9.setOnClickListener(_v -> _USSD_Dial("322"));
		
		imageview12.setOnClickListener(_v -> _USSD_Dial("7111"));
		
		imageview11.setOnClickListener(_v -> _USSD_Dial("833"));
		
		imageview13.setOnClickListener(_v -> _USSD_Dial("909"));
		
		imageview14.setOnClickListener(_v -> _USSD_Dial("822"));
		
		imageview15.setOnClickListener(_v -> _USSD_Dial("919"));
		
		imageview20.setOnClickListener(_v -> _USSD_Dial("7799"));
		
		imageview21.setOnClickListener(_v -> _USSD_Dial("826"));
		
		imageview22.setOnClickListener(_v -> _USSD_Dial("945"));
		
		imageview23.setOnClickListener(_v -> _USSD_Dial("966"));
	}
	
	private void initializeLogic() {
		a.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		b.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		a.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		c.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		e.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		f.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		g.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		h.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		j.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		k.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		l.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		m.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		n.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		o.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		p.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFFFFFFFF, 0xFFFFFFFF));
		q.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		r.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		vscroll1.setVerticalScrollBarEnabled(false);
		_changeActivityFont("oko");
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