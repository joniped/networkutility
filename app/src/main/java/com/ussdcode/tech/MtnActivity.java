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

public class MtnActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String fontName = "";
	private String typeace = "";
	private String Code = "";
	
	private ScrollView vscroll2;
	private LinearLayout linear5;
	private LinearLayout linear6;
	private LinearLayout a;
	private LinearLayout b;
	private LinearLayout c;
	private LinearLayout d;
	private LinearLayout e;
	private LinearLayout f;
	private LinearLayout g;
	private LinearLayout h;
	private LinearLayout i;
	private LinearLayout linear50;
	private LinearLayout j;
	private LinearLayout k;
	private LinearLayout l;
	private LinearLayout m;
	private LinearLayout n;
	private LinearLayout o;
	private LinearLayout p;
	private LinearLayout q;
	private LinearLayout r;
	private LinearLayout s;
	private LinearLayout u;
	private LinearLayout v;
	private LinearLayout w;
	private LinearLayout x;
	private LinearLayout y;
	private LinearLayout z;
	private LinearLayout a1;
	private LinearLayout a2;
	private LinearLayout a3;
	private LinearLayout linear109;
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
	private LinearLayout linear41;
	private TextView textview30;
	private TextView textview31;
	private ImageView imageview16;
	private LinearLayout linear39;
	private TextView textview28;
	private TextView textview29;
	private ImageView imageview15;
	private LinearLayout linear37;
	private TextView textview26;
	private TextView textview27;
	private ImageView imageview14;
	private LinearLayout linear29;
	private TextView textview18;
	private TextView textview19;
	private ImageView imageview10;
	private LinearLayout linear43;
	private TextView textview32;
	private TextView textview33;
	private ImageView imageview17;
	private LinearLayout linear51;
	private TextView textview40;
	private TextView textview41;
	private ImageView imageview21;
	private LinearLayout linear61;
	private TextView textview50;
	private TextView textview51;
	private ImageView imageview26;
	private LinearLayout linear63;
	private TextView textview52;
	private TextView textview53;
	private ImageView imageview27;
	private LinearLayout linear77;
	private TextView textview66;
	private TextView textview67;
	private ImageView imageview34;
	private LinearLayout linear73;
	private TextView textview62;
	private TextView textview63;
	private ImageView imageview32;
	private LinearLayout linear71;
	private TextView textview60;
	private TextView textview61;
	private ImageView imageview31;
	private LinearLayout linear69;
	private TextView textview58;
	private TextView textview59;
	private ImageView imageview30;
	private LinearLayout linear67;
	private TextView textview56;
	private TextView textview57;
	private ImageView imageview29;
	private LinearLayout linear59;
	private TextView textview48;
	private TextView textview49;
	private ImageView imageview25;
	private LinearLayout linear85;
	private TextView textview74;
	private TextView textview75;
	private ImageView imageview38;
	private LinearLayout linear83;
	private TextView textview72;
	private TextView textview73;
	private ImageView imageview37;
	private LinearLayout linear81;
	private TextView textview70;
	private TextView textview71;
	private ImageView imageview36;
	private LinearLayout linear101;
	private TextView textview90;
	private TextView textview91;
	private ImageView imageview46;
	private LinearLayout linear103;
	private TextView textview92;
	private TextView textview93;
	private ImageView imageview47;
	private LinearLayout linear105;
	private TextView textview94;
	private TextView textview95;
	private ImageView imageview48;
	private LinearLayout linear99;
	private TextView textview88;
	private TextView textview89;
	private ImageView imageview45;
	private LinearLayout linear97;
	private TextView textview86;
	private TextView textview87;
	private ImageView imageview44;
	private LinearLayout linear95;
	private TextView textview84;
	private TextView textview85;
	private ImageView imageview43;
	private LinearLayout linear91;
	private TextView textview80;
	private TextView textview81;
	private ImageView imageview41;
	private LinearLayout linear65;
	private TextView textview54;
	private TextView textview55;
	private ImageView imageview28;
	
	private Intent intent = new Intent();
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.mtn);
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
		linear5 = findViewById(R.id.linear5);
		linear6 = findViewById(R.id.linear6);
		a = findViewById(R.id.a);
		b = findViewById(R.id.b);
		c = findViewById(R.id.c);
		d = findViewById(R.id.d);
		e = findViewById(R.id.e);
		f = findViewById(R.id.f);
		g = findViewById(R.id.g);
		h = findViewById(R.id.h);
		i = findViewById(R.id.i);
		linear50 = findViewById(R.id.linear50);
		j = findViewById(R.id.j);
		k = findViewById(R.id.k);
		l = findViewById(R.id.l);
		m = findViewById(R.id.m);
		n = findViewById(R.id.n);
		o = findViewById(R.id.o);
		p = findViewById(R.id.p);
		q = findViewById(R.id.q);
		r = findViewById(R.id.r);
		s = findViewById(R.id.s);
		u = findViewById(R.id.u);
		v = findViewById(R.id.v);
		w = findViewById(R.id.w);
		x = findViewById(R.id.x);
		y = findViewById(R.id.y);
		z = findViewById(R.id.z);
		a1 = findViewById(R.id.a1);
		a2 = findViewById(R.id.a2);
		a3 = findViewById(R.id.a3);
		linear109 = findViewById(R.id.linear109);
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
		linear41 = findViewById(R.id.linear41);
		textview30 = findViewById(R.id.textview30);
		textview31 = findViewById(R.id.textview31);
		imageview16 = findViewById(R.id.imageview16);
		linear39 = findViewById(R.id.linear39);
		textview28 = findViewById(R.id.textview28);
		textview29 = findViewById(R.id.textview29);
		imageview15 = findViewById(R.id.imageview15);
		linear37 = findViewById(R.id.linear37);
		textview26 = findViewById(R.id.textview26);
		textview27 = findViewById(R.id.textview27);
		imageview14 = findViewById(R.id.imageview14);
		linear29 = findViewById(R.id.linear29);
		textview18 = findViewById(R.id.textview18);
		textview19 = findViewById(R.id.textview19);
		imageview10 = findViewById(R.id.imageview10);
		linear43 = findViewById(R.id.linear43);
		textview32 = findViewById(R.id.textview32);
		textview33 = findViewById(R.id.textview33);
		imageview17 = findViewById(R.id.imageview17);
		linear51 = findViewById(R.id.linear51);
		textview40 = findViewById(R.id.textview40);
		textview41 = findViewById(R.id.textview41);
		imageview21 = findViewById(R.id.imageview21);
		linear61 = findViewById(R.id.linear61);
		textview50 = findViewById(R.id.textview50);
		textview51 = findViewById(R.id.textview51);
		imageview26 = findViewById(R.id.imageview26);
		linear63 = findViewById(R.id.linear63);
		textview52 = findViewById(R.id.textview52);
		textview53 = findViewById(R.id.textview53);
		imageview27 = findViewById(R.id.imageview27);
		linear77 = findViewById(R.id.linear77);
		textview66 = findViewById(R.id.textview66);
		textview67 = findViewById(R.id.textview67);
		imageview34 = findViewById(R.id.imageview34);
		linear73 = findViewById(R.id.linear73);
		textview62 = findViewById(R.id.textview62);
		textview63 = findViewById(R.id.textview63);
		imageview32 = findViewById(R.id.imageview32);
		linear71 = findViewById(R.id.linear71);
		textview60 = findViewById(R.id.textview60);
		textview61 = findViewById(R.id.textview61);
		imageview31 = findViewById(R.id.imageview31);
		linear69 = findViewById(R.id.linear69);
		textview58 = findViewById(R.id.textview58);
		textview59 = findViewById(R.id.textview59);
		imageview30 = findViewById(R.id.imageview30);
		linear67 = findViewById(R.id.linear67);
		textview56 = findViewById(R.id.textview56);
		textview57 = findViewById(R.id.textview57);
		imageview29 = findViewById(R.id.imageview29);
		linear59 = findViewById(R.id.linear59);
		textview48 = findViewById(R.id.textview48);
		textview49 = findViewById(R.id.textview49);
		imageview25 = findViewById(R.id.imageview25);
		linear85 = findViewById(R.id.linear85);
		textview74 = findViewById(R.id.textview74);
		textview75 = findViewById(R.id.textview75);
		imageview38 = findViewById(R.id.imageview38);
		linear83 = findViewById(R.id.linear83);
		textview72 = findViewById(R.id.textview72);
		textview73 = findViewById(R.id.textview73);
		imageview37 = findViewById(R.id.imageview37);
		linear81 = findViewById(R.id.linear81);
		textview70 = findViewById(R.id.textview70);
		textview71 = findViewById(R.id.textview71);
		imageview36 = findViewById(R.id.imageview36);
		linear101 = findViewById(R.id.linear101);
		textview90 = findViewById(R.id.textview90);
		textview91 = findViewById(R.id.textview91);
		imageview46 = findViewById(R.id.imageview46);
		linear103 = findViewById(R.id.linear103);
		textview92 = findViewById(R.id.textview92);
		textview93 = findViewById(R.id.textview93);
		imageview47 = findViewById(R.id.imageview47);
		linear105 = findViewById(R.id.linear105);
		textview94 = findViewById(R.id.textview94);
		textview95 = findViewById(R.id.textview95);
		imageview48 = findViewById(R.id.imageview48);
		linear99 = findViewById(R.id.linear99);
		textview88 = findViewById(R.id.textview88);
		textview89 = findViewById(R.id.textview89);
		imageview45 = findViewById(R.id.imageview45);
		linear97 = findViewById(R.id.linear97);
		textview86 = findViewById(R.id.textview86);
		textview87 = findViewById(R.id.textview87);
		imageview44 = findViewById(R.id.imageview44);
		linear95 = findViewById(R.id.linear95);
		textview84 = findViewById(R.id.textview84);
		textview85 = findViewById(R.id.textview85);
		imageview43 = findViewById(R.id.imageview43);
		linear91 = findViewById(R.id.linear91);
		textview80 = findViewById(R.id.textview80);
		textview81 = findViewById(R.id.textview81);
		imageview41 = findViewById(R.id.imageview41);
		linear65 = findViewById(R.id.linear65);
		textview54 = findViewById(R.id.textview54);
		textview55 = findViewById(R.id.textview55);
		imageview28 = findViewById(R.id.imageview28);
		dialog = new AlertDialog.Builder(this);
		
		imageview3.setOnClickListener(_v -> _USSD_Call("310"));
		
		imageview4.setOnClickListener(_v -> _USSD_Dial("311*0000000"));
		
		imageview5.setOnClickListener(_v -> _USSD_Call("323*4"));
		
		imageview6.setOnClickListener(_v -> _USSD_Call("323"));
		
		imageview16.setOnClickListener(_v -> _USSD_Dial("312"));
		
		imageview15.setOnClickListener(_v -> _USSD_Call("904"));
		
		imageview14.setOnClickListener(_v -> _USSD_Call("303"));
		
		imageview10.setOnClickListener(_v -> _USSD_Call("180"));
		
		imageview17.setOnClickListener(_v -> _USSD_Call("123*1*1"));
		
		imageview21.setOnClickListener(_v -> _USSD_Dial("321*08144000000*100*0000"));
		
		imageview26.setOnClickListener(_v -> _USSD_Call("323*1"));
		
		imageview27.setOnClickListener(_v -> _USSD_Call("123*5"));
		
		imageview34.setOnClickListener(_v -> _USSD_Dial("133*1*00000"));
		
		imageview32.setOnClickListener(_v -> _USSD_Call("123*1*2"));
		
		imageview31.setOnClickListener(_v -> _USSD_Dial("133*2*00000"));
		
		imageview30.setOnClickListener(_v -> _USSD_Call("159*4"));
		
		imageview29.setOnClickListener(_v -> _USSD_Call("159*3"));
		
		imageview25.setOnClickListener(_v -> _USSD_Call("410"));
		
		imageview37.setOnClickListener(_v -> _USSD_Call("323*5"));
		
		imageview36.setOnClickListener(_v -> _USSD_Call("123*2*1"));
		
		imageview46.setOnClickListener(_v -> _USSD_Call("406"));
		
		imageview47.setOnClickListener(_v -> _USSD_Call("123*2*2"));
		
		imageview48.setOnClickListener(_v -> _USSD_Call("123*2*3"));
		
		imageview45.setOnClickListener(_v -> _USSD_Call("408*1"));
		
		imageview44.setOnClickListener(_v -> _USSD_Call("123*20"));
		
		imageview43.setOnClickListener(_v -> _USSD_Call("131*2"));
		
		imageview28.setOnClickListener(_v -> _USSD_Call("305"));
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
		s.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		u.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		v.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		w.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		x.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		_changeActivityFont("oko");
		y.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		z.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		a1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		a2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
		vscroll2.setVerticalScrollBarEnabled(false);
		a3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF000000, 0xFFFFFFFF));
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