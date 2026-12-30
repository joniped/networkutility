package com.ussdcode.tech;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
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
import java.util.regex.*;
import org.json.*;

public class SwiftcodeActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String fontName = "";
	private String typeace = "";
	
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
	private LinearLayout h;
	private LinearLayout i;
	private LinearLayout j;
	private LinearLayout k;
	private LinearLayout l;
	private LinearLayout m;
	private LinearLayout n;
	private LinearLayout o;
	private LinearLayout p;
	private LinearLayout q;
	private LinearLayout r;
	private LinearLayout linear21;
	private TextView textview20;
	private TextView textview1;
	private ImageView imageview20;
	private LinearLayout linear22;
	private TextView textview21;
	private TextView textview2;
	private ImageView imageview19;
	private LinearLayout linear23;
	private TextView textview22;
	private TextView textview3;
	private ImageView imageview18;
	private LinearLayout linear24;
	private TextView textview24;
	private TextView textview4;
	private ImageView imageview17;
	private LinearLayout linear25;
	private TextView textview25;
	private TextView textview5;
	private ImageView imageview16;
	private LinearLayout linear26;
	private TextView textview27;
	private TextView textview6;
	private ImageView imageview14;
	private LinearLayout linear27;
	private TextView textview28;
	private TextView textview7;
	private ImageView imageview15;
	private LinearLayout linear28;
	private TextView textview29;
	private TextView textview8;
	private ImageView imageview13;
	private LinearLayout linear29;
	private TextView textview31;
	private TextView textview9;
	private ImageView imageview12;
	private LinearLayout linear30;
	private TextView textview33;
	private TextView textview10;
	private ImageView imageview11;
	private LinearLayout linear31;
	private TextView textview32;
	private TextView textview11;
	private ImageView imageview10;
	private LinearLayout linear32;
	private TextView textview35;
	private TextView textview12;
	private ImageView imageview9;
	private LinearLayout linear33;
	private TextView textview36;
	private TextView textview13;
	private ImageView imageview7;
	private LinearLayout linear34;
	private TextView textview37;
	private TextView textview14;
	private ImageView imageview6;
	private LinearLayout linear35;
	private TextView textview38;
	private TextView textview15;
	private ImageView imageview5;
	private LinearLayout linear36;
	private TextView textview39;
	private TextView textview16;
	private ImageView imageview4;
	private LinearLayout linear37;
	private TextView textview40;
	private TextView textview18;
	private ImageView imageview3;
	private LinearLayout linear38;
	private TextView textview41;
	private TextView textview19;
	private ImageView imageview2;
	
	private Intent intent = new Intent();
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.swiftcode);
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
		h = findViewById(R.id.h);
		i = findViewById(R.id.i);
		j = findViewById(R.id.j);
		k = findViewById(R.id.k);
		l = findViewById(R.id.l);
		m = findViewById(R.id.m);
		n = findViewById(R.id.n);
		o = findViewById(R.id.o);
		p = findViewById(R.id.p);
		q = findViewById(R.id.q);
		r = findViewById(R.id.r);
		linear21 = findViewById(R.id.linear21);
		textview20 = findViewById(R.id.textview20);
		textview1 = findViewById(R.id.textview1);
		imageview20 = findViewById(R.id.imageview20);
		linear22 = findViewById(R.id.linear22);
		textview21 = findViewById(R.id.textview21);
		textview2 = findViewById(R.id.textview2);
		imageview19 = findViewById(R.id.imageview19);
		linear23 = findViewById(R.id.linear23);
		textview22 = findViewById(R.id.textview22);
		textview3 = findViewById(R.id.textview3);
		imageview18 = findViewById(R.id.imageview18);
		linear24 = findViewById(R.id.linear24);
		textview24 = findViewById(R.id.textview24);
		textview4 = findViewById(R.id.textview4);
		imageview17 = findViewById(R.id.imageview17);
		linear25 = findViewById(R.id.linear25);
		textview25 = findViewById(R.id.textview25);
		textview5 = findViewById(R.id.textview5);
		imageview16 = findViewById(R.id.imageview16);
		linear26 = findViewById(R.id.linear26);
		textview27 = findViewById(R.id.textview27);
		textview6 = findViewById(R.id.textview6);
		imageview14 = findViewById(R.id.imageview14);
		linear27 = findViewById(R.id.linear27);
		textview28 = findViewById(R.id.textview28);
		textview7 = findViewById(R.id.textview7);
		imageview15 = findViewById(R.id.imageview15);
		linear28 = findViewById(R.id.linear28);
		textview29 = findViewById(R.id.textview29);
		textview8 = findViewById(R.id.textview8);
		imageview13 = findViewById(R.id.imageview13);
		linear29 = findViewById(R.id.linear29);
		textview31 = findViewById(R.id.textview31);
		textview9 = findViewById(R.id.textview9);
		imageview12 = findViewById(R.id.imageview12);
		linear30 = findViewById(R.id.linear30);
		textview33 = findViewById(R.id.textview33);
		textview10 = findViewById(R.id.textview10);
		imageview11 = findViewById(R.id.imageview11);
		linear31 = findViewById(R.id.linear31);
		textview32 = findViewById(R.id.textview32);
		textview11 = findViewById(R.id.textview11);
		imageview10 = findViewById(R.id.imageview10);
		linear32 = findViewById(R.id.linear32);
		textview35 = findViewById(R.id.textview35);
		textview12 = findViewById(R.id.textview12);
		imageview9 = findViewById(R.id.imageview9);
		linear33 = findViewById(R.id.linear33);
		textview36 = findViewById(R.id.textview36);
		textview13 = findViewById(R.id.textview13);
		imageview7 = findViewById(R.id.imageview7);
		linear34 = findViewById(R.id.linear34);
		textview37 = findViewById(R.id.textview37);
		textview14 = findViewById(R.id.textview14);
		imageview6 = findViewById(R.id.imageview6);
		linear35 = findViewById(R.id.linear35);
		textview38 = findViewById(R.id.textview38);
		textview15 = findViewById(R.id.textview15);
		imageview5 = findViewById(R.id.imageview5);
		linear36 = findViewById(R.id.linear36);
		textview39 = findViewById(R.id.textview39);
		textview16 = findViewById(R.id.textview16);
		imageview4 = findViewById(R.id.imageview4);
		linear37 = findViewById(R.id.linear37);
		textview40 = findViewById(R.id.textview40);
		textview18 = findViewById(R.id.textview18);
		imageview3 = findViewById(R.id.imageview3);
		linear38 = findViewById(R.id.linear38);
		textview41 = findViewById(R.id.textview41);
		textview19 = findViewById(R.id.textview19);
		imageview2 = findViewById(R.id.imageview2);
		dialog = new AlertDialog.Builder(this);
		
		imageview20.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "ABNGNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview19.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "DBLNNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview18.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "ECOCNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview17.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "FCMBNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview16.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "FIDTNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview14.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "FBNINGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview15.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "GTBINGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview13.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "HBCLNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview12.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "JAIZNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview11.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "PLNINGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview10.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "PRDTNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview9.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "SBICNGLB"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview7.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "NAMENGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview6.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "UNAFNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview5.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "ICITNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview4.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "UBNINGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview3.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "WEMANGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
		});
		
		imageview2.setOnClickListener(_v -> {
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", "ZEIBNGLA"));
			SketchwareUtil.showMessage(getApplicationContext(), "Copied");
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
		o.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		p.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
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