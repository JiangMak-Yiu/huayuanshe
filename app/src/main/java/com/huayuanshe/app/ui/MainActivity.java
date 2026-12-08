package com.huayuanshe.app.ui;

import a0.b;
import a6.a;
import android.R;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.webkit.URLUtil;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.i;
import androidx.activity.result.d;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.e0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import c2.s;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.tabs.TabLayout;
import com.huayuanshe.app.data.BookmarkStore;
import com.huayuanshe.app.data.Bookshelf;
import com.huayuanshe.app.data.MusicLibrary;
import com.huayuanshe.app.data.Prefs;
import com.huayuanshe.app.data.SiteRepository;
import com.huayuanshe.app.data.model.Site;
import com.huayuanshe.app.ui.MainActivity;
import com.nlf.calendar.Lunar;
import d.c;
import d.e;
import d6.a4;
import d6.b3;
import d6.c0;
import d6.c3;
import d6.d2;
import d6.e2;
import d6.e3;
import d6.f3;
import d6.g1;
import d6.g3;
import d6.h3;
import d6.h4;
import d6.i0;
import d6.i3;
import d6.i6;
import d6.j3;
import d6.j4;
import d6.k0;
import d6.k1;
import d6.k3;
import d6.l3;
import d6.m3;
import d6.o3;
import d6.o4;
import d6.p;
import d6.p0;
import d6.p1;
import d6.p3;
import d6.p4;
import d6.q1;
import d6.q3;
import d6.r;
import d6.s0;
import d6.u2;
import d6.u4;
import d6.v2;
import d6.v3;
import d6.w0;
import d6.w2;
import d6.w3;
import d6.x0;
import d6.x3;
import d6.y0;
import d6.y2;
import d6.y3;
import d6.z2;
import d6.z3;
import e1.q0;
import e6.a1;
import e6.b1;
import e6.d1;
import e6.e1;
import e6.f0;
import e6.h1;
import e6.l0;
import e6.n0;
import e6.n1;
import e6.o1;
import e6.q;
import e6.r1;
import e6.t0;
import e6.u0;
import e6.u1;
import e6.v0;
import e6.w1;
import e6.z0;
import f.n;
import f6.h;
import f6.m;
import g6.f;
import g6.g;
import g6.j;
import g6.k;
import h1.l;
import h6.o;
import j3.u;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import k0.m2;
import k0.n2;
import l1.j0;
import m3.h0;
import m3.t;
import q7.b0;
import q7.d0;
import q7.v;
import q7.x;
import u5.o0;

/* loaded from: /root/hys/unzip/classes.dex */
public final class MainActivity extends n implements h {
    public static final z2 Companion = new z2();
    public RecyclerView A0;
    public LinearLayout B0;
    public String C0;
    public String D0;
    public boolean E0;
    public p0 F0;
    public LinearLayout G0;
    public LinearLayout H0;
    public TextView I0;
    public final List J0;
    public final d K0;
    public a L;
    public final String L0;
    public SiteRepository M;
    public LinearLayout M0;
    public m N;
    public boolean N0;
    public i0 O;
    public j0 O0;
    public i0 P;
    public List P0;
    public List Q;
    public int Q0;
    public long R;
    public List R0;
    public boolean S;
    public View S0;
    public List T;
    public LinearLayout T0;
    public LinearLayout U;
    public boolean U0;
    public LinearLayout V;
    public LinearLayout V0;
    public LinearLayout W;
    public TextView W0;
    public final String X;
    public ScrollView X0;
    public boolean Y;
    public TextView Y0;
    public final String Z;
    public SeekBar Z0;

    /* renamed from: a0, reason: collision with root package name */
    public final String f2495a0;
    public TextView a1;

    /* renamed from: b0, reason: collision with root package name */
    public final d f2496b0;

    /* renamed from: b1, reason: collision with root package name */
    public int f2497b1;

    /* renamed from: c0, reason: collision with root package name */
    public final d f2498c0;

    /* renamed from: c1, reason: collision with root package name */
    public final Handler f2499c1;

    /* renamed from: d0, reason: collision with root package name */
    public final d f2500d0;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f2501d1;

    /* renamed from: e0, reason: collision with root package name */
    public ImageView f2502e0;

    /* renamed from: e1, reason: collision with root package name */
    public final i f2503e1;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f2504f0;

    /* renamed from: f1, reason: collision with root package name */
    public FrameLayout f2505f1;

    /* renamed from: g0, reason: collision with root package name */
    public w1 f2506g0;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f2507g1;

    /* renamed from: h0, reason: collision with root package name */
    public final j f2508h0;

    /* renamed from: h1, reason: collision with root package name */
    public PopupWindow f2509h1;

    /* renamed from: i0, reason: collision with root package name */
    public final Handler f2510i0;

    /* renamed from: i1, reason: collision with root package name */
    public String f2511i1;

    /* renamed from: j0, reason: collision with root package name */
    public final d f2512j0;

    /* renamed from: j1, reason: collision with root package name */
    public LinearLayout f2513j1;

    /* renamed from: k0, reason: collision with root package name */
    public final d f2514k0;

    /* renamed from: k1, reason: collision with root package name */
    public final LinkedHashSet f2515k1;

    /* renamed from: l0, reason: collision with root package name */
    public final d f2516l0;

    /* renamed from: l1, reason: collision with root package name */
    public final LinkedHashSet f2517l1;

    /* renamed from: m0, reason: collision with root package name */
    public PopupWindow f2518m0;

    /* renamed from: m1, reason: collision with root package name */
    public boolean f2519m1;

    /* renamed from: n0, reason: collision with root package name */
    public final int[] f2520n0;

    /* renamed from: n1, reason: collision with root package name */
    public Integer f2521n1;

    /* renamed from: o0, reason: collision with root package name */
    public PopupWindow f2522o0;

    /* renamed from: o1, reason: collision with root package name */
    public int[] f2523o1;

    /* renamed from: p0, reason: collision with root package name */
    public PopupWindow f2524p0;

    /* renamed from: p1, reason: collision with root package name */
    public Drawable f2525p1;

    /* renamed from: q0, reason: collision with root package name */
    public float f2526q0;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f2527q1;

    /* renamed from: r0, reason: collision with root package name */
    public float f2528r0;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f2529r1;

    /* renamed from: s0, reason: collision with root package name */
    public float f2530s0;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f2531s1;

    /* renamed from: t0, reason: collision with root package name */
    public float f2532t0;

    /* renamed from: t1, reason: collision with root package name */
    public PopupWindow f2533t1;

    /* renamed from: u0, reason: collision with root package name */
    public PopupWindow f2534u0;

    /* renamed from: v0, reason: collision with root package name */
    public List f2535v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f2536w0;

    /* renamed from: x0, reason: collision with root package name */
    public LinearLayout f2537x0;

    /* renamed from: y0, reason: collision with root package name */
    public final String f2538y0;

    /* renamed from: z0, reason: collision with root package name */
    public String f2539z0;

    public MainActivity() {
        o oVar = o.f5543b;
        this.Q = oVar;
        int i9 = 1;
        this.S = true;
        this.T = oVar;
        this.X = "menu";
        this.Z = "https://dyszy.lanzn.com/s/hysyy";
        this.f2495a0 = "drawer";
        this.f2496b0 = l(new u2(this, i9), new e());
        this.f2498c0 = l(new s(), new c(i9));
        this.f2500d0 = l(new u2(this, 2), new e());
        this.f2508h0 = new j(new f3(this, 26));
        this.f2510i0 = new Handler(Looper.getMainLooper());
        this.f2512j0 = l(new u2(this, 3), new c(i9));
        this.f2514k0 = l(new u2(this, 4), new e());
        this.f2516l0 = l(new u2(this, 5), new e());
        this.f2520n0 = new int[]{-1379346, -135184, -1182980, -528133, -2328, -1378315};
        this.f2535v0 = oVar;
        this.f2538y0 = "home";
        this.C0 = "搜索";
        this.D0 = "必应";
        this.J0 = j5.e.I(new y2("影视聚合", "影视接口集合 · 选集播放直达", "https://pub.vlinkx.cn/hysys", "film", -11760129), new y2("小说聚合", "小说书源集合 · 收集书站导航", "https://pub.vlinkx.cn/hysxs", "book_fill", -6590977), new y2("音乐聚合", "音乐音源集合 · 歌单收藏联动", "https://pub.vlinkx.cn/hysyy", "music_note_beamed", -37231));
        this.K0 = l(new u2(this, 6), new c(0));
        this.L0 = "";
        this.N0 = true;
        this.P0 = oVar;
        this.R0 = oVar;
        this.f2497b1 = -1;
        this.f2499c1 = new Handler(Looper.getMainLooper());
        this.f2503e1 = new i(12, this);
        this.f2515k1 = new LinkedHashSet();
        this.f2517l1 = new LinkedHashSet();
    }

    public static final void A(LinearLayout linearLayout, MainActivity mainActivity, t6.m mVar, String str, String str2, String str3, s6.a aVar) {
        int i9 = mVar.f10779b;
        mVar.f10779b = i9 + 1;
        LinearLayout f9 = android.support.v4.media.c.f(mainActivity, 0, 16);
        f9.setPadding(mainActivity.V(10), 0, mainActivity.V(10), 0);
        f9.setLayoutParams(new LinearLayout.LayoutParams(-1, mainActivity.V(38)));
        TypedArray obtainStyledAttributes = mainActivity.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        f9.setBackground(drawable);
        FrameLayout frameLayout = new FrameLayout(mainActivity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        int i10 = 1;
        gradientDrawable.setShape(1);
        int[] iArr = mainActivity.f2520n0;
        gradientDrawable.setColor(iArr[Math.floorMod(i9, iArr.length)]);
        frameLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, new FrameLayout.LayoutParams(mainActivity.V(27), mainActivity.V(27)));
        f9.addView(frameLayout);
        TextView g9 = android.support.v4.media.c.g(mainActivity, str2, 14.0f);
        g9.setTextColor(Color.parseColor("#222222"));
        g9.setMaxLines(1);
        g9.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(mainActivity.V(10));
        f9.addView(g9, layoutParams);
        if (!a7.n.t1(str3)) {
            TextView g10 = android.support.v4.media.c.g(mainActivity, str3, 11.0f);
            Object obj = z.e.f12568a;
            g10.setTextColor(a0.c.a(mainActivity, 2131099681));
            g10.setMaxLines(1);
            f9.addView(g10, new LinearLayout.LayoutParams(-2, -2));
        }
        f9.setOnClickListener(new d2(mainActivity, aVar, i10));
        linearLayout.addView(f9);
    }

    public static final LinearLayout E(MainActivity mainActivity, String str, String str2, j3 j3Var) {
        LinearLayout f9 = android.support.v4.media.c.f(mainActivity, 1, 17);
        f9.setPadding(mainActivity.V(2), mainActivity.V(3), mainActivity.V(2), mainActivity.V(2));
        TypedArray obtainStyledAttributes = mainActivity.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        f9.setBackground(drawable);
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        f9.addView(textView);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(str2);
        textView2.setTextSize(8.0f);
        textView2.setGravity(17);
        textView2.setTextColor(-419430401);
        textView2.setIncludeFontPadding(false);
        textView2.setPadding(0, mainActivity.V(3), 0, 0);
        f9.addView(textView2);
        f9.setOnClickListener(new p(j3Var, 9));
        return f9;
    }

    public static final TextView E0(MainActivity mainActivity, String str, boolean z8, s6.a aVar) {
        int a9;
        int i9;
        TextView g9 = android.support.v4.media.c.g(mainActivity, str, 11.5f);
        if (z8) {
            a9 = -1;
        } else {
            Context context = g9.getContext();
            Object obj = z.e.f12568a;
            a9 = a0.c.a(context, 2131099681);
        }
        g9.setTextColor(a9);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(mainActivity.W(14.0f));
        if (z8) {
            Context context2 = g9.getContext();
            Object obj2 = z.e.f12568a;
            i9 = a0.c.a(context2, 2131099681);
        } else {
            i9 = 0;
        }
        gradientDrawable.setColor(i9);
        if (!z8) {
            int V = mainActivity.V(1);
            Context context3 = g9.getContext();
            Object obj3 = z.e.f12568a;
            gradientDrawable.setStroke(V, a0.c.a(context3, 2131099681));
        }
        g9.setBackground(gradientDrawable);
        g9.setPadding(mainActivity.V(12), mainActivity.V(5), mainActivity.V(12), mainActivity.V(5));
        g9.setOnClickListener(new p(aVar, 6));
        return g9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        if (r3 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String G(String str, String str2, String str3, v vVar) {
        Object S;
        String b9;
        try {
            if (t5.j.f(str, "custom")) {
                n7.m mVar = l0.f4106a;
                b9 = l0.a(str2, str3);
            } else {
                n7.m mVar2 = l0.f4106a;
                b9 = l0.b(str, str3);
            }
            x xVar = new x();
            xVar.d(b9);
            xVar.b("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/124 Mobile Safari/537.36");
            if (t5.j.f(str, "mitu")) {
                xVar.b("Referer", "https://www.qqmp3.vip/");
            }
            b0 c6 = new u7.i(vVar, xVar.a(), false).c();
            try {
                d0 d0Var = c6.f10012s;
                if (d0Var != null) {
                    S = d0Var.q();
                }
                S = "";
                t5.j.y(c6, null);
            } finally {
            }
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        return (String) (S instanceof g ? "" : S);
    }

    public static final TextView H(MainActivity mainActivity, String str, boolean z8, s6.a aVar) {
        int a9;
        TextView g9 = android.support.v4.media.c.g(mainActivity, str, 12.5f);
        if (z8) {
            a9 = -1;
        } else {
            Context context = g9.getContext();
            Object obj = z.e.f12568a;
            a9 = a0.c.a(context, 2131099681);
        }
        g9.setTextColor(a9);
        g9.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(mainActivity.W(13.0f));
        if (z8) {
            Context context2 = g9.getContext();
            Object obj2 = z.e.f12568a;
            gradientDrawable.setColor(a0.c.a(context2, 2131099681));
        } else {
            gradientDrawable.setColor(-1275068417);
        }
        g9.setBackground(gradientDrawable);
        g9.setPadding(mainActivity.V(12), mainActivity.V(6), mainActivity.V(12), mainActivity.V(6));
        g9.setOnClickListener(new p(aVar, 4));
        return g9;
    }

    public static final TextView K(MainActivity mainActivity, String str, f3 f3Var) {
        TextView g9 = android.support.v4.media.c.g(mainActivity, str, 12.5f);
        Context context = g9.getContext();
        Object obj = z.e.f12568a;
        g9.setTextColor(a0.c.a(context, 2131099681));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(mainActivity.W(13.0f));
        gradientDrawable.setColor(-1275068417);
        g9.setBackground(gradientDrawable);
        g9.setPadding(mainActivity.V(12), mainActivity.V(6), mainActivity.V(12), mainActivity.V(6));
        g9.setOnClickListener(new p(f3Var, 5));
        return g9;
    }

    public static final View L0(LayoutInflater layoutInflater, MainActivity mainActivity, int i9, String str, s6.a aVar) {
        a aVar2 = mainActivity.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        View inflate = layoutInflater.inflate(2131558463, (ViewGroup) aVar2.f175b, false);
        ImageView imageView = (ImageView) inflate.findViewById(2131362257);
        TextView textView = (TextView) inflate.findViewById(2131362259);
        imageView.setImageResource(i9);
        imageView.setColorFilter(-2959655);
        textView.setText(str);
        textView.setTextColor(-2959655);
        inflate.setOnClickListener(new k0(aVar, mainActivity, imageView, 3));
        return inflate;
    }

    public static final void O0(MainActivity mainActivity, LinearLayout linearLayout, f... fVarArr) {
        LinearLayout e5 = android.support.v4.media.c.e(mainActivity, 0);
        e5.setPadding(0, 0, 0, mainActivity.V(6));
        for (f fVar : fVarArr) {
            String str = (String) fVar.f5260b;
            s6.a aVar = (s6.a) fVar.f5261c;
            TextView textView = new TextView(mainActivity);
            textView.setText(str);
            textView.setTextSize(12.0f);
            textView.setGravity(17);
            textView.setPadding(0, mainActivity.V(8), 0, mainActivity.V(8));
            Object obj = z.e.f12568a;
            textView.setBackground(b.b(mainActivity, 2131230844));
            textView.setOnClickListener(new p(aVar, 12));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMarginEnd(mainActivity.V(6));
            e5.addView(textView, layoutParams);
        }
        linearLayout.addView(e5);
    }

    public static final void P0(List list, e6.x xVar, t6.n nVar, MainActivity mainActivity) {
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                j5.e.k0();
                throw null;
            }
            View view = (View) obj;
            String str = (String) e6.x.f4224b.get(i9);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(e6.x.d(str));
            if (a7.n.m1(str, (String) nVar.f10780b)) {
                int V = mainActivity.V(3);
                Object obj2 = z.e.f12568a;
                gradientDrawable.setStroke(V, a0.c.a(mainActivity, 2131100436));
            }
            view.setBackground(gradientDrawable);
            i9 = i10;
        }
    }

    public static final void Q0(t6.n nVar, List list) {
        ColorStateList valueOf = ColorStateList.valueOf(e6.x.d((String) nVar.f10780b));
        t5.j.q(valueOf, "valueOf(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setImageTintList(valueOf);
        }
    }

    public static final TextView R0(MainActivity mainActivity, String str) {
        TextView h9 = e6.x.h(mainActivity, str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(mainActivity.V(6), mainActivity.V(10), 0, 0);
        h9.setLayoutParams(layoutParams);
        return h9;
    }

    public static String Y(long j9) {
        long j10 = j9 / 1000;
        long j11 = 60;
        String format = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j10 / j11), Long.valueOf(j10 % j11)}, 2));
        t5.j.q(format, "format(...)");
        return format;
    }

    public static final void Y0(MainActivity mainActivity, LinearLayout linearLayout, String str, String str2, h3 h3Var) {
        LinearLayout f9 = android.support.v4.media.c.f(mainActivity, 0, 16);
        f9.setPadding(mainActivity.V(12), 0, mainActivity.V(18), 0);
        f9.setLayoutParams(new LinearLayout.LayoutParams(mainActivity.V(178), mainActivity.V(46)));
        TypedArray obtainStyledAttributes = mainActivity.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        f9.setBackground(drawable);
        f9.setOnClickListener(new d2(mainActivity, h3Var, 0));
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        f9.addView(textView, new LinearLayout.LayoutParams(mainActivity.V(26), mainActivity.V(26)));
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(str2);
        textView2.setTextSize(14.5f);
        textView2.setTextColor(-14540254);
        textView2.setPadding(mainActivity.V(8), 0, 0, 0);
        f9.addView(textView2);
        linearLayout.addView(f9);
    }

    public static final void e1(EditText editText, MainActivity mainActivity, EditText editText2, t6.n nVar, ImageView imageView, TextView textView, TextView textView2) {
        String o02 = v0.j.o0(editText.getText().toString());
        if (o02 == null) {
            Toast.makeText(mainActivity, "网址格式不正确", 0).show();
        } else {
            Toast.makeText(mainActivity, "正在识别标题…", 0).show();
            t0.a(o02, new j4(editText2, mainActivity, editText, nVar, imageView, textView, textView2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0051, code lost:
    
        if (r1 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f1(EditText editText, MainActivity mainActivity, EditText editText2, t6.n nVar, ImageView imageView, TextView textView, TextView textView2) {
        String b22;
        String str;
        e6.x xVar = e6.x.f4223a;
        if (e6.x.a(mainActivity, (String) nVar.f10780b, imageView, textView)) {
            imageView.setVisibility(0);
            textView.setVisibility(8);
            textView2.setText("图标：自定义图标（点「选择图标」可更换）");
            return;
        }
        imageView.setVisibility(8);
        textView.setVisibility(0);
        b22 = a7.o.b2(1, a7.n.V1(editText.getText().toString()).toString());
        if (a7.n.t1(b22)) {
            String obj = editText2.getText().toString();
            t5.j.r(obj, "url");
            try {
                str = Uri.parse(obj).getHost();
            } catch (Throwable unused) {
            }
        }
        textView.setText(b22);
        textView2.setText("图标：自动识别网站图标");
        str = "";
        b22 = a7.o.b2(1, a7.n.B1("www.", str));
        if (a7.n.t1(b22)) {
            b22 = "链";
        }
        textView.setText(b22);
        textView2.setText("图标：自动识别网站图标");
    }

    public static final void h1(LinearLayout linearLayout, MainActivity mainActivity, String str, s6.a aVar) {
        TextView g9 = android.support.v4.media.c.g(mainActivity, str, 12.0f);
        g9.setTextColor(Color.parseColor("#0B7A5E"));
        g9.setPadding(mainActivity.V(10), mainActivity.V(5), mainActivity.V(10), mainActivity.V(5));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(mainActivity.W(10.0f));
        gradientDrawable.setColor(-1641747);
        g9.setBackground(gradientDrawable);
        g9.setOnClickListener(new p(aVar, 13));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(mainActivity.V(8));
        linearLayout.addView(g9, layoutParams);
    }

    public static final TextView i1(MainActivity mainActivity, String str, String str2) {
        TextView textView = new TextView(mainActivity);
        textView.setText(str + "\u3000" + str2);
        textView.setTextSize(14.0f);
        Context context = textView.getContext();
        Object obj = z.e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100436));
        return textView;
    }

    public static final TextView k0(MainActivity mainActivity, String str, boolean z8, s6.a aVar) {
        int a9;
        Drawable drawable;
        TextView g9 = android.support.v4.media.c.g(mainActivity, str, 13.0f);
        if (z8) {
            a9 = -1;
        } else {
            Context context = g9.getContext();
            Object obj = z.e.f12568a;
            a9 = a0.c.a(context, 2131099681);
        }
        g9.setTextColor(a9);
        g9.setGravity(17);
        if (z8) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(mainActivity.W(18.0f));
            Context context2 = g9.getContext();
            Object obj2 = z.e.f12568a;
            gradientDrawable.setColor(a0.c.a(context2, 2131099681));
            drawable = gradientDrawable;
        } else {
            Context context3 = g9.getContext();
            Object obj3 = z.e.f12568a;
            drawable = b.b(context3, 2131230869);
        }
        g9.setBackground(drawable);
        g9.setPadding(mainActivity.V(16), mainActivity.V(9), mainActivity.V(16), mainActivity.V(9));
        g9.setOnClickListener(new p(aVar, 11));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(mainActivity.V(10));
        g9.setLayoutParams(layoutParams);
        return g9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0121, code lost:
    
        if (r3 == null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void p0(MainActivity mainActivity, Site site) {
        String url;
        mainActivity.getClass();
        t5.j.r(site, "site");
        if (!mainActivity.S) {
            m mVar = mainActivity.N;
            if (mVar == null) {
                t5.j.L0("webHost");
                throw null;
            }
            Site site2 = mVar.f4730m;
            if (t5.j.f(site2 != null ? site2.getId() : null, site.getId())) {
                return;
            }
        }
        if (a7.n.t1(site.getUrl())) {
            Toast.makeText(mainActivity, mainActivity.getString(2131886329), 1).show();
            return;
        }
        mainActivity.r0();
        mainActivity.L();
        mainActivity.X0(false);
        mainActivity.f0();
        m mVar2 = mainActivity.N;
        if (mVar2 == null) {
            t5.j.L0("webHost");
            throw null;
        }
        Site site3 = mVar2.f4730m;
        if (!t5.j.f(site3 != null ? site3.getId() : null, site.getId())) {
            mVar2.h();
            mVar2.f4730m = site;
            mVar2.f4733p++;
            WebView webView = mVar2.f4719b;
            WebSettings settings = webView.getSettings();
            n nVar = mVar2.f4718a;
            String defaultUserAgent = WebSettings.getDefaultUserAgent(nVar);
            String ua = site.getUa();
            if (t5.j.f(ua, "desktop") ? true : t5.j.f(ua, "mobile") ? false : Prefs.INSTANCE.desktopUaDefault(nVar)) {
                t5.j.n(defaultUserAgent);
                Pattern compile = Pattern.compile("Android [0-9.]+; ");
                t5.j.q(compile, "compile(...)");
                String replaceAll = compile.matcher(defaultUserAgent).replaceAll("");
                t5.j.q(replaceAll, "replaceAll(...)");
                defaultUserAgent = a7.n.F1(a7.n.F1(replaceAll, "Mobile ", ""), "Mobile;", "");
            } else {
                t5.j.n(defaultUserAgent);
            }
            settings.setUserAgentString(defaultUserAgent);
            webView.getSettings().setJavaScriptEnabled(site.getAllowJs());
            ((MainActivity) mVar2.f4726i).i0(false);
            webView.stopLoading();
            mVar2.f4732o = false;
            mVar2.f4729l.removeCallbacks(mVar2.f4738v);
            mVar2.e();
            try {
                webView.resumeTimers();
            } catch (Throwable th) {
                v0.j.S(th);
            }
            f6.j jVar = (f6.j) mVar2.f4727j.get(site.getId());
            mVar2.f4731n = jVar != null ? jVar.f4714b : -1;
            if (jVar != null && (url = jVar.f4713a) != null) {
                if (!a7.n.L1(url, "http", false)) {
                    url = null;
                }
            }
            url = site.getUrl();
            webView.loadUrl(url);
        }
        try {
            n7.m mVar3 = e6.v.f4206a;
            e6.v.a(mainActivity, site.getName(), site.getUrl());
        } catch (Throwable th2) {
            v0.j.S(th2);
        }
        mainActivity.m1();
        if (site.getNeedLogin()) {
            Prefs prefs = Prefs.INSTANCE;
            if (prefs.loginHintShown(mainActivity, site.getId())) {
                return;
            }
            prefs.setLoginHintShown(mainActivity, site.getId());
            a aVar = mainActivity.L;
            if (aVar == null) {
                t5.j.L0("binding");
                throw null;
            }
            o5.o h9 = o5.o.h(aVar.f183j, "该站点需要登录，建议先在网页内登录", 0);
            a aVar2 = mainActivity.L;
            if (aVar2 == null) {
                t5.j.L0("binding");
                throw null;
            }
            h9.e(aVar2.f175b);
            h9.i();
        }
    }

    public static final void q(final MainActivity mainActivity, final String str) {
        HorizontalScrollView horizontalScrollView;
        LinearLayout linearLayout;
        String str2;
        LinearLayout linearLayout2;
        List<e3> I;
        mainActivity.getClass();
        k kVar = t5.j.f(str, "book") ? new k("书海 · 网址入口", "输入小说网站网址，在 App 内打开阅读", "book") : t5.j.f(str, "video") ? new k("视界 · 网址入口", "输入视频网站网址，在 App 内打开观看", "video") : new k("音沸 · 网址入口", "输入音乐网站网址，在 App 内打开播放", "music");
        final String str3 = (String) kVar.f5269b;
        String str4 = (String) kVar.f5270c;
        String str5 = (String) kVar.f5271i;
        String str6 = t5.j.f(str5, "book") ? "书海收藏夹" : t5.j.f(str5, "video") ? "视界收藏夹" : "音沸收藏夹";
        LinearLayout e5 = android.support.v4.media.c.e(mainActivity, 1);
        e5.setPadding(mainActivity.V(14), mainActivity.V(10), mainActivity.V(14), mainActivity.V(24));
        TextView g9 = android.support.v4.media.c.g(mainActivity, "本页仅提供网页浏览工具，不内置任何内容源；内容由所访问网站提供。", 11.0f);
        Context context = g9.getContext();
        Object obj = z.e.f12568a;
        g9.setTextColor(a0.c.a(context, 2131100437));
        g9.setPadding(0, 0, 0, mainActivity.V(10));
        e5.addView(g9);
        final EditText editText = new EditText(mainActivity);
        editText.setHint(str4);
        editText.setTextSize(13.0f);
        editText.setBackground(b.b(editText.getContext(), 2131230859));
        editText.setPadding(mainActivity.V(12), mainActivity.V(10), mainActivity.V(12), mainActivity.V(10));
        editText.setSingleLine(true);
        editText.setImeOptions(2);
        e5.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: d6.o1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
                z2 z2Var = MainActivity.Companion;
                EditText editText2 = editText;
                t5.j.r(editText2, "$input");
                MainActivity mainActivity2 = mainActivity;
                t5.j.r(mainActivity2, "this$0");
                String str7 = str;
                t5.j.r(str7, "$kind");
                String str8 = str3;
                t5.j.r(str8, "$title");
                if (i9 != 2) {
                    return false;
                }
                MainActivity.q0(editText2, mainActivity2, str7, str8);
                return true;
            }
        });
        LinearLayout linearLayout3 = new LinearLayout(mainActivity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = mainActivity.V(10);
        linearLayout3.setLayoutParams(layoutParams);
        TextView textView = new TextView(mainActivity);
        textView.setText("🔖 收藏夹");
        textView.setTextSize(13.0f);
        textView.setTextColor(a0.c.a(textView.getContext(), 2131099681));
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(mainActivity.W(14.0f));
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(mainActivity.V(1), a0.c.a(textView.getContext(), 2131099681));
        textView.setBackground(gradientDrawable);
        textView.setPadding(mainActivity.V(10), mainActivity.V(9), mainActivity.V(10), mainActivity.V(9));
        textView.setOnClickListener(new k0(mainActivity, str5, str6, 5));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(mainActivity.V(8));
        linearLayout3.addView(textView, layoutParams2);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText("打开网址");
        textView2.setTextSize(13.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(mainActivity.W(14.0f));
        gradientDrawable2.setColor(a0.c.a(textView2.getContext(), 2131099681));
        textView2.setBackground(gradientDrawable2);
        textView2.setPadding(mainActivity.V(10), mainActivity.V(9), mainActivity.V(10), mainActivity.V(9));
        textView2.setOnClickListener(new u(editText, mainActivity, str, str3, 2));
        linearLayout3.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        e5.addView(linearLayout3);
        TextView g10 = android.support.v4.media.c.g(mainActivity, "— 常用网站 —", 12.0f);
        g10.setTextColor(a0.c.a(g10.getContext(), 2131100437));
        g10.setPadding(0, mainActivity.V(14), 0, mainActivity.V(6));
        e5.addView(g10);
        HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(mainActivity);
        horizontalScrollView2.setHorizontalScrollBarEnabled(false);
        horizontalScrollView2.setOverScrollMode(2);
        LinearLayout e9 = android.support.v4.media.c.e(mainActivity, 0);
        e9.setPadding(0, 0, 0, mainActivity.V(2));
        if (t5.j.f(str, "book")) {
            str2 = str3;
            linearLayout2 = e5;
            horizontalScrollView = horizontalScrollView2;
            linearLayout = e9;
            I = j5.e.I(new e3("起点中文网", "https://www.qidian.com/"), new e3("番茄小说", "https://fanqienovel.com/"), new e3("晋江文学城", "https://www.jjwxc.net/"), new e3("纵横中文网", "https://www.zongheng.com/"), new e3("17K小说网", "https://www.17k.com/"), new e3("七猫免费小说", "https://www.qimao.com/"), new e3("QQ阅读", "https://book.qq.com/"), new e3("微信读书", "https://weread.qq.com/"), new e3("豆瓣阅读", "https://read.douban.com/"), new e3("掌阅", "https://www.zhangyue.com/"), new e3("塔读文学", "https://www.tadu.com/"), new e3("国家数字图书馆", "https://www.nlc.cn/"), new e3("中国作家网", "https://www.chinawriter.com.cn/"));
        } else {
            horizontalScrollView = horizontalScrollView2;
            linearLayout = e9;
            str2 = str3;
            linearLayout2 = e5;
            I = t5.j.f(str, "video") ? j5.e.I(new e3("哔哩哔哩", "https://www.bilibili.com/"), new e3("央视影音", "https://tv.cctv.com/"), new e3("腾讯视频", "https://v.qq.com/"), new e3("芒果TV", "https://www.mgtv.com/")) : j5.e.I(new e3("网易云音乐", "https://music.163.com/"), new e3("QQ音乐", "https://y.qq.com/"), new e3("咪咕音乐", "https://music.migu.cn/"), new e3("酷狗音乐", "https://www.kugou.com/"));
        }
        for (e3 e3Var : I) {
            TextView textView3 = new TextView(mainActivity);
            textView3.setText(e3Var.f2832a);
            textView3.setTextSize(12.5f);
            textView3.setTextColor(a0.c.a(textView3.getContext(), 2131099681));
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(mainActivity.W(13.0f));
            gradientDrawable3.setColor(-1275068417);
            textView3.setBackground(gradientDrawable3);
            textView3.setPadding(mainActivity.V(12), mainActivity.V(6), mainActivity.V(12), mainActivity.V(6));
            textView3.setOnClickListener(new k0(mainActivity, str, e3Var, 6));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMarginEnd(mainActivity.V(8));
            linearLayout.addView(textView3, layoutParams3);
        }
        HorizontalScrollView horizontalScrollView3 = horizontalScrollView;
        horizontalScrollView3.addView(linearLayout);
        LinearLayout linearLayout4 = linearLayout2;
        linearLayout4.addView(horizontalScrollView3, new LinearLayout.LayoutParams(-1, -2));
        View x3 = mainActivity.x(str5);
        if (x3 != null) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = mainActivity.V(10);
            linearLayout4.addView(x3, layoutParams4);
        }
        mainActivity.W0(str2, linearLayout4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r0 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q0(EditText editText, MainActivity mainActivity, String str, String str2) {
        String str3;
        String obj = a7.n.V1(editText.getText().toString()).toString();
        if (obj.length() == 0) {
            Toast.makeText(mainActivity, "请输入网址", 0).show();
            return;
        }
        if (!a7.n.L1(obj, "http", false)) {
            obj = "https://".concat(obj);
        }
        mainActivity.L();
        t5.j.r(obj, "url");
        try {
            str3 = Uri.parse(obj).getHost();
        } catch (Throwable unused) {
        }
        str3 = "";
        mainActivity.m0("x_hub_" + str + "_" + str3, a7.n.S1(str2, " · "), obj);
    }

    public static final void r(MainActivity mainActivity, long j9) {
        j0 j0Var = mainActivity.O0;
        if (j0Var == null) {
            return;
        }
        if (j9 < 0) {
            j9 = 0;
        }
        j0Var.j(j9);
        if (!j0Var.k0()) {
            j0Var.k();
        }
        mainActivity.p1();
        mainActivity.q1();
    }

    public static final String r1(long j9) {
        long j10 = j9 / 1000;
        long j11 = 60;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j10 / j11), Long.valueOf(j10 % j11)}, 2));
        t5.j.q(format, "format(...)");
        return format;
    }

    public static final void s(final MainActivity mainActivity, final Site site) {
        mainActivity.getClass();
        a aVar = mainActivity.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        PopupMenu popupMenu = new PopupMenu(mainActivity, aVar.f183j);
        popupMenu.getMenu().add(0, 1, 0, mainActivity.getString(2131886323));
        if (site.getBuiltin()) {
            popupMenu.getMenu().add(0, 9, 0, "内置站点，不可编辑").setEnabled(false);
        } else {
            popupMenu.getMenu().add(0, 2, 0, mainActivity.getString(2131886332));
            popupMenu.getMenu().add(0, 3, 0, mainActivity.getString(2131886126));
            popupMenu.getMenu().add(0, 4, 0, mainActivity.getString(2131886259));
            popupMenu.getMenu().add(0, 5, 0, mainActivity.getString(2131886134));
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: d6.m1
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                z2 z2Var = MainActivity.Companion;
                MainActivity mainActivity2 = MainActivity.this;
                t5.j.r(mainActivity2, "this$0");
                Site site2 = site;
                t5.j.r(site2, "$site");
                int itemId = menuItem.getItemId();
                if (itemId == 1) {
                    mainActivity2.n0(site2.getUrl());
                } else if (itemId == 2) {
                    mainActivity2.V0(site2);
                } else if (itemId == 3) {
                    mainActivity2.V0(site2);
                } else if (itemId == 4) {
                    SiteRepository siteRepository = mainActivity2.M;
                    if (siteRepository == null) {
                        t5.j.L0("repo");
                        throw null;
                    }
                    siteRepository.moveTop(site2.getId());
                    mainActivity2.x0();
                    mainActivity2.y0();
                } else if (itemId == 5) {
                    mainActivity2.P(site2);
                }
                return true;
            }
        });
        popupMenu.show();
    }

    public static final TextView u(MainActivity mainActivity, String str, f3 f3Var) {
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(10.5f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        Context context = textView.getContext();
        Object obj = z.e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131099681));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(mainActivity.W(13.0f));
        gradientDrawable.setColor(a0.c.a(textView.getContext(), R.color.transparent));
        gradientDrawable.setStroke(mainActivity.V(1), a0.c.a(textView.getContext(), 2131099681));
        textView.setBackground(gradientDrawable);
        textView.setPadding(mainActivity.V(7), mainActivity.V(5), mainActivity.V(7), mainActivity.V(5));
        textView.setOnClickListener(new p(f3Var, 7));
        return textView;
    }

    public static void w0(ImageView imageView) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.06f, 1.0f, 1.06f, imageView.getWidth() / 2.0f, imageView.getHeight() / 2.0f);
        scaleAnimation.setDuration(120L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setAnimationListener(new w3.f(imageView, 2));
        imageView.startAnimation(scaleAnimation);
    }

    public final void A0() {
        TextView textView;
        String str;
        boolean z8;
        View view = this.S0;
        if (view == null || (textView = (TextView) view.findViewById(2131361926)) == null) {
            return;
        }
        e6.j0 j0Var = (e6.j0) h6.m.y0(this.Q0, this.P0);
        if (j0Var != null) {
            List<MusicLibrary.Playlist> list = MusicLibrary.INSTANCE.list(this);
            boolean z9 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List<MusicLibrary.Song> songs = ((MusicLibrary.Playlist) it.next()).getSongs();
                    if (!(songs instanceof Collection) || !songs.isEmpty()) {
                        for (MusicLibrary.Song song : songs) {
                            if (t5.j.f(song.getTitle(), j0Var.f4089a) && t5.j.f(song.getArtist(), j0Var.f4090b)) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    z8 = false;
                    if (z8) {
                        z9 = true;
                        break;
                    }
                }
            }
            if (z9) {
                str = "❤";
                textView.setText(str);
            }
        }
        str = "♡";
        textView.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [g6.g] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    public final void B0() {
        Bitmap bitmap;
        ?? r22 = this.M0;
        if (r22 == 0) {
            return;
        }
        r22.removeAllViews();
        int i9 = 5;
        List<Bookshelf.Book> G0 = h6.m.G0(Bookshelf.INSTANCE.list(this), new x.g(i9));
        if (G0.isEmpty()) {
            r22.addView(X("书架空空的。可以「网络搜书」找一本，或导入本地 TXT"));
            return;
        }
        String str = this.L0;
        if (!(str.length() == 0)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : G0) {
                Bookshelf.Book book = (Bookshelf.Book) obj;
                if (a7.n.i1(book.getTitle(), str, true) || a7.n.i1(book.getAuthor(), str, true)) {
                    arrayList.add(obj);
                }
            }
            G0 = arrayList;
        }
        if (G0.isEmpty()) {
            r22.addView(X("书架里没有匹配「" + str + "」的书"));
            return;
        }
        for (Bookshelf.Book book2 : G0) {
            ?? e5 = android.support.v4.media.c.e(this, 0);
            GradientDrawable d9 = android.support.v4.media.c.d(e5, V(10), V(10), V(10), V(10));
            d9.setCornerRadius(W(12.0f));
            d9.setColor(-1);
            e5.setBackground(d9);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = V(8);
            e5.setLayoutParams(layoutParams);
            ImageView imageView = new ImageView(this);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            File coverFile = Bookshelf.INSTANCE.coverFile(this, book2);
            if (coverFile != null) {
                try {
                    bitmap = BitmapFactory.decodeFile(coverFile.getAbsolutePath());
                } catch (Throwable th) {
                    bitmap = v0.j.S(th);
                }
                r12 = bitmap instanceof g ? null : bitmap;
            }
            if (r12 == null) {
                v vVar = q.f4155a;
                r12 = q.d(book2.getTitle(), book2.getId());
            }
            imageView.setImageBitmap(r12);
            e5.addView(imageView, new LinearLayout.LayoutParams(V(62), V(84)));
            ?? linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(V(10), 0, V(6), 0);
            ?? f9 = android.support.v4.media.c.f(this, 0, 16);
            TextView textView = new TextView(this);
            textView.setText(book2.getTitle());
            textView.setTextSize(15.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            Context context = textView.getContext();
            Object obj2 = z.e.f12568a;
            textView.setTextColor(a0.c.a(context, 2131100436));
            f9.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (!a7.n.t1(book2.getSource())) {
                TextView g9 = android.support.v4.media.c.g(this, "网络", 9.0f);
                g9.setTextColor(a0.c.a(g9.getContext(), 2131099681));
                g9.setPadding(V(i9), V(1), V(i9), V(1));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(W(6.0f));
                gradientDrawable.setColor(-419430401);
                g9.setBackground(gradientDrawable);
                f9.addView(g9);
            }
            linearLayout.addView(f9);
            if ((!a7.n.t1(book2.getAuthor())) || book2.getSizeChars() > 0) {
                TextView textView2 = new TextView(this);
                StringBuilder sb = new StringBuilder();
                if (!a7.n.t1(book2.getAuthor())) {
                    sb.append(book2.getAuthor());
                }
                if (book2.getSizeChars() > 0) {
                    if (sb.length() > 0) {
                        sb.append(" · ");
                    }
                    sb.append(book2.getSizeChars() + " 字");
                }
                if (book2.getProgress() > 0.0f) {
                    sb.append(" · 已读 " + ((int) (book2.getProgress() * 100)) + "%");
                }
                if (book2.getLastReadAt() > 0) {
                    if (sb.length() > 0) {
                        sb.append(" · ");
                    }
                    sb.append("上次阅读 ");
                    sb.append(DateFormat.format("MM-dd HH:mm", book2.getLastReadAt()).toString());
                }
                String sb2 = sb.toString();
                t5.j.q(sb2, "toString(...)");
                textView2.setText(sb2);
                textView2.setTextSize(10.0f);
                textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100437));
                textView2.setPadding(0, V(2), 0, 0);
                linearLayout.addView(textView2);
            }
            if (!a7.n.t1(book2.getIntro())) {
                TextView textView3 = new TextView(this);
                textView3.setText(book2.getIntro());
                textView3.setTextSize(11.0f);
                textView3.setTextColor(-8746107);
                textView3.setMaxLines(2);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setPadding(0, V(3), 0, 0);
                textView3.setLineSpacing(W(1.0f), 1.0f);
                linearLayout.addView(textView3);
            }
            e5.addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
            e5.setOnClickListener(new d6.c(this, 10, book2));
            e5.setOnLongClickListener(new d6.m(book2, 11, this));
            r22.addView(e5);
            i9 = 5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x008f, code lost:
    
        if (r14 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinearLayout C(boolean z8, boolean z9) {
        String a9;
        boolean z10;
        Object obj;
        String str = "";
        if (z8) {
            a9 = "搜索";
        } else {
            List list = e1.f4032a;
            a9 = e1.a(Prefs.INSTANCE.get(this, "home_search_cat", ""));
        }
        String str2 = z8 ? "必应" : Prefs.INSTANCE.get(this, "home_search_eng", "");
        n7.m mVar = b1.f3998a;
        ArrayList a10 = b1.a(this);
        if (!a10.contains(a9) && (a9 = (String) h6.m.x0(a10)) == null) {
            a9 = "搜索";
        }
        this.C0 = a9;
        ArrayList c6 = b1.c(this, a9);
        int i9 = 0;
        int i10 = 1;
        if (!c6.isEmpty()) {
            Iterator it = c6.iterator();
            while (it.hasNext()) {
                d1 d1Var = (d1) it.next();
                if (!d1Var.f4026d && t5.j.f(d1Var.f4023a, str2)) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (!z10) {
            Iterator it2 = c6.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (!((d1) obj).f4026d) {
                    break;
                }
            }
            d1 d1Var2 = (d1) obj;
            if (d1Var2 != null) {
                str2 = d1Var2.f4023a;
            }
            this.D0 = str;
            LinearLayout e5 = android.support.v4.media.c.e(this, 1);
            e5.setPadding(0, !z9 ? 0 : V(4), 0, !z9 ? 0 : V(8));
            LinearLayout f9 = android.support.v4.media.c.f(this, 0, 17);
            LinearLayout f10 = android.support.v4.media.c.f(this, 0, 17);
            int i11 = 2;
            if (!z9) {
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                horizontalScrollView.setOverScrollMode(2);
                horizontalScrollView.setFillViewport(true);
                horizontalScrollView.addView(f9, new ViewGroup.LayoutParams(-2, -2));
                e5.addView(horizontalScrollView);
                HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(this);
                horizontalScrollView2.setHorizontalScrollBarEnabled(false);
                horizontalScrollView2.setOverScrollMode(2);
                horizontalScrollView2.setFillViewport(true);
                horizontalScrollView2.addView(f10, new ViewGroup.LayoutParams(-2, -2));
                e5.addView(horizontalScrollView2);
            }
            LinearLayout f11 = android.support.v4.media.c.f(this, 0, 16);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(W(21.0f));
            gradientDrawable.setColor(1073741824);
            f11.setBackground(gradientDrawable);
            f11.setElevation(V(5));
            f11.setPadding(V(18), 0, 0, 0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, V(42));
            layoutParams.topMargin = !z9 ? 0 : V(8);
            layoutParams.bottomMargin = !z9 ? 0 : V(2);
            f11.setLayoutParams(layoutParams);
            EditText editText = new EditText(this);
            editText.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            editText.setBackground(null);
            editText.setTextSize(14.0f);
            editText.setTextColor(-1);
            editText.setHintTextColor(-1275068417);
            editText.setSingleLine(true);
            editText.setInputType(1);
            editText.setPadding(0, 0, 0, 0);
            editText.setImeOptions(3);
            editText.setOnEditorActionListener(new d6.b(i10, this));
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: d6.x2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                    z2 z2Var = MainActivity.Companion;
                    MainActivity mainActivity = MainActivity.this;
                    t5.j.r(mainActivity, "this$0");
                    if (i12 != 66 || keyEvent.getAction() != 0) {
                        return false;
                    }
                    t5.j.p(view, "null cannot be cast to non-null type android.widget.EditText");
                    mainActivity.T((EditText) view);
                    return true;
                }
            });
            TextView textView = new TextView(this);
            textView.setText("✕");
            textView.setTextSize(13.0f);
            textView.setGravity(17);
            textView.setTextColor(-855638017);
            textView.setPadding(V(6), V(3), V(6), V(3));
            textView.setVisibility(8);
            textView.setOnClickListener(new j3.j(7, editText));
            editText.addTextChangedListener(new androidx.appcompat.widget.y2(textView, i11));
            FrameLayout frameLayout = new FrameLayout(this);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadii(new float[8]);
            gradientDrawable2.setColor(855638016);
            frameLayout.setBackground(gradientDrawable2);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(V(52), -1));
            frameLayout.setTag("home_search_go");
            frameLayout.setContentDescription("搜索");
            frameLayout.setOnClickListener(new d6.t0(this, editText, i9));
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231181);
            imageView.setColorFilter(-1);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(V(20), V(20), 17));
            FrameLayout frameLayout2 = new FrameLayout(this);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            gradientDrawable3.setCornerRadii(new float[]{0.0f, 0.0f, W(21.0f), W(21.0f), W(21.0f), W(21.0f), 0.0f, 0.0f});
            gradientDrawable3.setColor(855638016);
            frameLayout2.setBackground(gradientDrawable3);
            frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(V(46), -1));
            frameLayout2.setTag("home_fold_toggle");
            frameLayout2.setContentDescription("折叠或展开主页");
            frameLayout2.setOnClickListener(new w2(this, 13));
            ImageView imageView2 = new ImageView(this);
            imageView2.setImageResource(!this.E0 ? 2131231012 : 2131231013);
            imageView2.setColorFilter(-1);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(V(20), V(20), 8388627);
            layoutParams2.setMarginStart(V(8));
            frameLayout2.addView(imageView2, layoutParams2);
            f11.addView(editText);
            f11.addView(textView);
            f11.addView(frameLayout);
            f11.addView(frameLayout2);
            e5.addView(f11);
            z0(f9, f10, editText);
            return e5;
        }
        str = str2;
        this.D0 = str;
        LinearLayout e52 = android.support.v4.media.c.e(this, 1);
        e52.setPadding(0, !z9 ? 0 : V(4), 0, !z9 ? 0 : V(8));
        LinearLayout f92 = android.support.v4.media.c.f(this, 0, 17);
        LinearLayout f102 = android.support.v4.media.c.f(this, 0, 17);
        int i112 = 2;
        if (!z9) {
        }
        LinearLayout f112 = android.support.v4.media.c.f(this, 0, 16);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(0);
        gradientDrawable4.setCornerRadius(W(21.0f));
        gradientDrawable4.setColor(1073741824);
        f112.setBackground(gradientDrawable4);
        f112.setElevation(V(5));
        f112.setPadding(V(18), 0, 0, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, V(42));
        layoutParams3.topMargin = !z9 ? 0 : V(8);
        layoutParams3.bottomMargin = !z9 ? 0 : V(2);
        f112.setLayoutParams(layoutParams3);
        EditText editText2 = new EditText(this);
        editText2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        editText2.setBackground(null);
        editText2.setTextSize(14.0f);
        editText2.setTextColor(-1);
        editText2.setHintTextColor(-1275068417);
        editText2.setSingleLine(true);
        editText2.setInputType(1);
        editText2.setPadding(0, 0, 0, 0);
        editText2.setImeOptions(3);
        editText2.setOnEditorActionListener(new d6.b(i10, this));
        editText2.setOnKeyListener(new View.OnKeyListener() { // from class: d6.x2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                z2 z2Var = MainActivity.Companion;
                MainActivity mainActivity = MainActivity.this;
                t5.j.r(mainActivity, "this$0");
                if (i12 != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                t5.j.p(view, "null cannot be cast to non-null type android.widget.EditText");
                mainActivity.T((EditText) view);
                return true;
            }
        });
        TextView textView2 = new TextView(this);
        textView2.setText("✕");
        textView2.setTextSize(13.0f);
        textView2.setGravity(17);
        textView2.setTextColor(-855638017);
        textView2.setPadding(V(6), V(3), V(6), V(3));
        textView2.setVisibility(8);
        textView2.setOnClickListener(new j3.j(7, editText2));
        editText2.addTextChangedListener(new androidx.appcompat.widget.y2(textView2, i112));
        FrameLayout frameLayout3 = new FrameLayout(this);
        GradientDrawable gradientDrawable22 = new GradientDrawable();
        gradientDrawable22.setShape(0);
        gradientDrawable22.setCornerRadii(new float[8]);
        gradientDrawable22.setColor(855638016);
        frameLayout3.setBackground(gradientDrawable22);
        frameLayout3.setLayoutParams(new LinearLayout.LayoutParams(V(52), -1));
        frameLayout3.setTag("home_search_go");
        frameLayout3.setContentDescription("搜索");
        frameLayout3.setOnClickListener(new d6.t0(this, editText2, i9));
        ImageView imageView3 = new ImageView(this);
        imageView3.setImageResource(2131231181);
        imageView3.setColorFilter(-1);
        frameLayout3.addView(imageView3, new FrameLayout.LayoutParams(V(20), V(20), 17));
        FrameLayout frameLayout22 = new FrameLayout(this);
        GradientDrawable gradientDrawable32 = new GradientDrawable();
        gradientDrawable32.setShape(0);
        gradientDrawable32.setCornerRadii(new float[]{0.0f, 0.0f, W(21.0f), W(21.0f), W(21.0f), W(21.0f), 0.0f, 0.0f});
        gradientDrawable32.setColor(855638016);
        frameLayout22.setBackground(gradientDrawable32);
        frameLayout22.setLayoutParams(new LinearLayout.LayoutParams(V(46), -1));
        frameLayout22.setTag("home_fold_toggle");
        frameLayout22.setContentDescription("折叠或展开主页");
        frameLayout22.setOnClickListener(new w2(this, 13));
        ImageView imageView22 = new ImageView(this);
        imageView22.setImageResource(!this.E0 ? 2131231012 : 2131231013);
        imageView22.setColorFilter(-1);
        FrameLayout.LayoutParams layoutParams22 = new FrameLayout.LayoutParams(V(20), V(20), 8388627);
        layoutParams22.setMarginStart(V(8));
        frameLayout22.addView(imageView22, layoutParams22);
        f112.addView(editText2);
        f112.addView(textView2);
        f112.addView(frameLayout3);
        f112.addView(frameLayout22);
        e52.addView(f112);
        z0(f92, f102, editText2);
        return e52;
    }

    public final void C0() {
        TextView textView = this.W0;
        if (textView == null) {
            return;
        }
        int i9 = -1;
        if (this.R0.isEmpty()) {
            this.f2497b1 = -1;
            textView.setText("正在获取歌词…");
            return;
        }
        j0 j0Var = this.O0;
        long j9 = 0;
        if (j0Var != null) {
            long F0 = j0Var.F0();
            if (F0 >= 0) {
                j9 = F0;
            }
        }
        n7.m mVar = l0.f4106a;
        List list = this.R0;
        t5.j.r(list, "lines");
        if (!list.isEmpty()) {
            int size = list.size() - 1;
            int i10 = 0;
            while (i10 <= size) {
                int i11 = (i10 + size) / 2;
                if (((e6.i0) list.get(i11)).f4079a <= j9) {
                    i10 = i11 + 1;
                    i9 = i11;
                } else {
                    size = i11 - 1;
                }
            }
        }
        if (i9 == this.f2497b1) {
            return;
        }
        this.f2497b1 = i9;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i12 = 0;
        for (Object obj : this.R0) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                j5.e.k0();
                throw null;
            }
            e6.i0 i0Var = (e6.i0) obj;
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) i0Var.f4080b).append((CharSequence) "\n\n");
            if (i12 == i9) {
                spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 0);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-13421747), length, spannableStringBuilder.length(), 0);
                spannableStringBuilder.setSpan(new RelativeSizeSpan(1.12f), length, spannableStringBuilder.length(), 0);
            } else {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-4609354), length, spannableStringBuilder.length(), 0);
            }
            spannableStringBuilder.setSpan(new x3(this, i0Var), length, spannableStringBuilder.length() - 2, 0);
            i12 = i13;
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.post(new l(textView, i9, this.X0, 7));
        TextView textView2 = this.Y0;
        if (textView2 == null) {
            return;
        }
        textView2.setText(Y(((e6.i0) this.R0.get(i9 >= 0 ? i9 : 0)).f4079a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00dd, code lost:
    
        if (r11 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HorizontalScrollView D() {
        int i9;
        String str;
        String str2;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        int i10 = 2;
        horizontalScrollView.setOverScrollMode(2);
        int i11 = -1;
        horizontalScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        horizontalScrollView.setPadding(V(2), V(2), V(2), V(2));
        ViewGroup.LayoutParams layoutParams = horizontalScrollView.getLayoutParams();
        t5.j.p(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        int i12 = 4;
        ((LinearLayout.LayoutParams) layoutParams).setMargins(V(6), V(4), V(6), V(2));
        int i13 = 16;
        LinearLayout f9 = android.support.v4.media.c.f(this, 0, 16);
        f9.setPadding(V(4), V(0), V(4), V(0));
        List b9 = e6.v.b(this);
        int i14 = 8;
        if (b9.isEmpty()) {
            horizontalScrollView.setVisibility(8);
            return horizontalScrollView;
        }
        Iterator it = b9.iterator();
        while (true) {
            i9 = 1;
            if (!it.hasNext()) {
                ImageView imageView = new ImageView(this);
                imageView.setImageResource(2131231168);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(-14717092);
                imageView.setBackground(gradientDrawable);
                imageView.setColorFilter(-1);
                imageView.setContentDescription("全部删除书签");
                imageView.setTag("home_tabs_clear_all");
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(V(26), V(26));
                layoutParams2.setMarginStart(V(2));
                imageView.setLayoutParams(layoutParams2);
                imageView.setOnClickListener(new d6.c(this, 3, horizontalScrollView));
                f9.addView(imageView);
                horizontalScrollView.addView(f9);
                return horizontalScrollView;
            }
            e6.u uVar = (e6.u) it.next();
            LinearLayout f10 = android.support.v4.media.c.f(this, 0, i13);
            GradientDrawable d9 = android.support.v4.media.c.d(f10, V(i14), 0, V(4), 0);
            d9.setCornerRadius(W(14.0f));
            d9.setColor(i11);
            d9.setStroke(V(1), 570425344);
            f10.setBackground(d9);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, V(26));
            layoutParams3.setMarginEnd(V(6));
            f10.setLayoutParams(layoutParams3);
            TextView textView = new TextView(this);
            str = uVar.f4197b;
            if (a7.n.t1(str)) {
                String str3 = uVar.f4198c;
                t5.j.r(str3, "url");
                try {
                    str2 = Uri.parse(str3).getHost();
                } catch (Throwable unused) {
                }
            }
            textView.setText(str);
            textView.setTextSize(10.0f);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTextColor(-12303292);
            textView.setIncludeFontPadding(false);
            textView.setMaxWidth(V(88));
            f10.addView(textView);
            TextView textView2 = new TextView(this);
            textView2.setText("×");
            textView2.setTextSize(12.0f);
            textView2.setTextColor(-6710887);
            textView2.setGravity(17);
            textView2.setIncludeFontPadding(false);
            textView2.setLayoutParams(new LinearLayout.LayoutParams(V(18), V(22)));
            textView2.setOnClickListener(new k0(this, uVar, horizontalScrollView, i9));
            f10.addView(textView2);
            f10.setOnClickListener(new d6.c(this, i10, uVar));
            f10.setOnLongClickListener(new d6.m(this, i12, uVar));
            f9.addView(f10);
            i11 = -1;
            i13 = 16;
            i14 = 8;
        }
        str2 = "";
        str = a7.n.B1("www.", str2);
        textView.setText(str);
        textView.setTextSize(10.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-12303292);
        textView.setIncludeFontPadding(false);
        textView.setMaxWidth(V(88));
        f10.addView(textView);
        TextView textView22 = new TextView(this);
        textView22.setText("×");
        textView22.setTextSize(12.0f);
        textView22.setTextColor(-6710887);
        textView22.setGravity(17);
        textView22.setIncludeFontPadding(false);
        textView22.setLayoutParams(new LinearLayout.LayoutParams(V(18), V(22)));
        textView22.setOnClickListener(new k0(this, uVar, horizontalScrollView, i9));
        f10.addView(textView22);
        f10.setOnClickListener(new d6.c(this, i10, uVar));
        f10.setOnLongClickListener(new d6.m(this, i12, uVar));
        f9.addView(f10);
        i11 = -1;
        i13 = 16;
        i14 = 8;
    }

    public final void D0() {
        LinearLayout linearLayout = this.B0;
        if (linearLayout == null) {
            return;
        }
        List<String> folders = BookmarkStore.INSTANCE.folders(this, this.f2538y0);
        linearLayout.removeAllViews();
        linearLayout.setVisibility(folders.isEmpty() ? 8 : 0);
        int i9 = 1;
        TextView E0 = E0(this, "全部", this.f2539z0 == null, new f3(this, 28));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(V(6));
        linearLayout.addView(E0, layoutParams);
        for (String str : folders) {
            TextView E02 = E0(this, p.a.i("📁 ", str), t5.j.f(this.f2539z0, str), new h3(this, str, i9));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginEnd(V(6));
            linearLayout.addView(E02, layoutParams2);
        }
    }

    public final void F(LinearLayout linearLayout) {
        linearLayout.removeAllViews();
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout f9 = android.support.v4.media.c.f(this, 0, 16);
        f9.setPadding(V(6), V(2), V(6), V(2));
        EditText editText = new EditText(this);
        editText.setHint("搜索歌名 / 歌手");
        editText.setTextSize(12.5f);
        Context context = editText.getContext();
        Object obj = z.e.f12568a;
        editText.setBackground(b.b(context, 2131230859));
        editText.setPadding(V(10), V(5), V(10), V(5));
        int i9 = 1;
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        editText.setImeOptions(3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(V(170), -2);
        layoutParams.setMarginEnd(V(8));
        f9.addView(editText, layoutParams);
        View H = H(this, "搜索", true, o3.f3109c);
        editText.setOnEditorActionListener(new d6.b(2, H));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginEnd(V(8));
        f9.addView(H, layoutParams2);
        View H2 = H(this, "收藏夹", false, new f3(this, 12));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginEnd(V(8));
        f9.addView(H2, layoutParams3);
        TextView textView = new TextView(this);
        Prefs prefs = Prefs.INSTANCE;
        Context context2 = textView.getContext();
        t5.j.q(context2, "getContext(...)");
        String musicApi = prefs.musicApi(context2);
        if (a7.n.t1(musicApi)) {
            musicApi = n0.c(this);
            if (a7.n.t1(musicApi)) {
                musicApi = "音源：内置米兔（主）+ 聚合源";
            }
        }
        textView.setText(musicApi);
        textView.setTextSize(12.5f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setTextColor(a0.c.a(textView.getContext(), 2131099681));
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(W(13.0f));
        gradientDrawable.setColor(-1275068417);
        textView.setBackground(gradientDrawable);
        textView.setPadding(V(12), V(6), V(12), V(6));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginEnd(V(8));
        f9.addView(textView, layoutParams4);
        View H3 = H(this, "检测", false, new m3(this, textView, i9));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMarginEnd(V(8));
        f9.addView(H3, layoutParams5);
        f9.addView(H(this, "设置", false, new m3(this, textView, 0)));
        horizontalScrollView.addView(f9);
        linearLayout.addView(horizontalScrollView);
        NestedScrollView nestedScrollView = new NestedScrollView(this, null);
        nestedScrollView.setHorizontalScrollBarEnabled(false);
        nestedScrollView.setOverScrollMode(2);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams6.topMargin = V(6);
        linearLayout.addView(nestedScrollView, layoutParams6);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        nestedScrollView.addView(linearLayout2);
        View e5 = android.support.v4.media.c.e(this, 1);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = V(8);
        linearLayout2.addView(e5, layoutParams7);
        View x3 = x("music");
        if (x3 != null) {
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams8.topMargin = V(10);
            linearLayout2.addView(x3, layoutParams8);
        }
        LinearLayout f10 = android.support.v4.media.c.f(this, 0, 16);
        TextView g9 = android.support.v4.media.c.g(this, "💿 我的歌单", 15.0f);
        g9.setTypeface(g9.getTypeface(), 1);
        g9.setTextColor(a0.c.a(g9.getContext(), 2131100436));
        g9.setPadding(0, V(8), 0, V(10));
        g9.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        f10.addView(g9);
        TextView textView2 = new TextView(this);
        MusicLibrary musicLibrary = MusicLibrary.INSTANCE;
        textView2.setText(musicLibrary.list(this).isEmpty() ? "还没有歌单，点右侧「＋ 新建歌单」" : p.a.c("共 ", musicLibrary.list(this).size(), " 个歌单 · 点按管理"));
        textView2.setTextSize(11.0f);
        textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100437));
        textView2.setPadding(V(10), 0, 0, 0);
        f10.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("＋ 新建歌单");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(W(15.0f));
        gradientDrawable2.setColor(a0.c.a(textView3.getContext(), 2131099681));
        textView3.setBackground(gradientDrawable2);
        textView3.setPadding(V(12), V(7), V(12), V(7));
        textView3.setOnClickListener(new w2(this, 29));
        f10.addView(textView3);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = V(12);
        linearLayout2.addView(f10, layoutParams9);
        for (MusicLibrary.Playlist playlist : musicLibrary.list(this)) {
            LinearLayout f11 = android.support.v4.media.c.f(this, 0, 16);
            GradientDrawable d9 = android.support.v4.media.c.d(f11, V(12), V(10), V(12), V(10));
            d9.setCornerRadius(W(10.0f));
            d9.setColor(-419430401);
            f11.setBackground(d9);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams10.bottomMargin = V(6);
            f11.setLayoutParams(layoutParams10);
            e6.x xVar = e6.x.f4223a;
            String icon = playlist.getIcon();
            if (a7.n.t1(icon)) {
                icon = "music_note_beamed";
            }
            int e9 = e6.x.e(this, icon);
            ImageView imageView = new ImageView(this);
            if (e9 != 0) {
                imageView.setImageResource(e9);
                String color = playlist.getColor();
                if (a7.n.t1(color)) {
                    color = "1F6F5C";
                }
                imageView.setColorFilter(Color.parseColor("#" + ((Object) color)));
            }
            imageView.setLayoutParams(new LinearLayout.LayoutParams(V(24), V(24)));
            f11.addView(imageView);
            TextView textView4 = new TextView(this);
            textView4.setText(playlist.getName() + " · " + playlist.getSongs().size() + " 首");
            textView4.setTextSize(14.0f);
            textView4.setMaxLines(1);
            textView4.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            Context context3 = textView4.getContext();
            Object obj2 = z.e.f12568a;
            textView4.setTextColor(a0.c.a(context3, 2131100436));
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams11.setMarginStart(V(10));
            f11.addView(textView4, layoutParams11);
            f11.setOnClickListener(new d6.c(this, 8, playlist));
            linearLayout2.addView(f11);
        }
        t6.n nVar = new t6.n();
        nVar.f10780b = o.f5543b;
        H.setOnClickListener(new u(editText, this, nVar, e5, 1));
        textView.setOnLongClickListener(new d6.m(nVar, 5, this));
        View rootView = linearLayout.getRootView();
        t5.j.q(rootView, "getRootView(...)");
        w(rootView);
        if (linearLayout.getTag() == null) {
            linearLayout.setTag("music_page_root");
        }
        this.T0 = linearLayout;
        l1();
    }

    public final void F0() {
        h0 adapter;
        List<BookmarkStore.Bookmark> load = BookmarkStore.INSTANCE.load(this, this.f2538y0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : load) {
            if (((BookmarkStore.Bookmark) obj).getShowOnHome()) {
                arrayList.add(obj);
            }
        }
        String str = this.f2539z0;
        if (str != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (t5.j.f(((BookmarkStore.Bookmark) next).getFolder(), str)) {
                    arrayList2.add(next);
                }
            }
            arrayList = arrayList2;
        }
        RecyclerView recyclerView = this.A0;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            u4 u4Var = (u4) adapter;
            ArrayList arrayList3 = u4Var.f3243g;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            LinkedHashSet linkedHashSet = u4Var.f3244h;
            ArrayList arrayList4 = new ArrayList(h6.j.p0(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((BookmarkStore.Bookmark) it2.next()).getId());
            }
            linkedHashSet.retainAll(h6.m.M0(arrayList4));
            u4Var.f8046a.b();
            u4Var.f3242f.invoke(Integer.valueOf(linkedHashSet.size()));
        }
        RecyclerView recyclerView2 = this.A0;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setVisibility(arrayList.isEmpty() ? 8 : 0);
    }

    public final void G0() {
        LinearLayout linearLayout = this.G0;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        n7.m mVar = v0.f4207a;
        Iterator it = v0.a(this).iterator();
        while (true) {
            int i9 = 0;
            if (!it.hasNext()) {
                LinearLayout f9 = android.support.v4.media.c.f(this, 1, 17);
                f9.setLayoutParams(new LinearLayout.LayoutParams(V(42), -2));
                f9.setOnClickListener(new x0(this, i9));
                FrameLayout frameLayout = new FrameLayout(this);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(-1275068417);
                gradientDrawable.setStroke(V(1), -863334247);
                frameLayout.setBackground(gradientDrawable);
                TextView textView = new TextView(this);
                textView.setText("＋");
                textView.setTextSize(11.0f);
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setTextColor(-10854296);
                frameLayout.addView(textView, new FrameLayout.LayoutParams(V(28), V(28), 17));
                f9.addView(frameLayout, new LinearLayout.LayoutParams(V(28), V(28)));
                TextView textView2 = new TextView(this);
                textView2.setText("添加");
                textView2.setTextSize(9.0f);
                textView2.setGravity(17);
                textView2.setIncludeFontPadding(false);
                textView2.setTextColor(-12959932);
                textView2.setShadowLayer(2.5f, 0.0f, 0.5f, -1711276033);
                textView2.setPadding(0, V(3), 0, 0);
                f9.addView(textView2);
                linearLayout.addView(f9);
                return;
            }
            u0 u0Var = (u0) it.next();
            LinearLayout f10 = android.support.v4.media.c.f(this, 1, 17);
            f10.setLayoutParams(new LinearLayout.LayoutParams(V(42), -2));
            FrameLayout frameLayout2 = new FrameLayout(this);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(-219353360);
            gradientDrawable2.setStroke(V(1), 570425344);
            frameLayout2.setBackground(gradientDrawable2);
            TextView textView3 = new TextView(this);
            String b22 = a7.o.b2(1, u0Var.f4200b);
            if (a7.n.t1(b22)) {
                b22 = "链";
            }
            textView3.setText(b22);
            textView3.setTextSize(9.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            textView3.setTextColor(-13947085);
            textView3.setTypeface(textView3.getTypeface(), 1);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(W(6.0f));
            gradientDrawable3.setColor(520093696);
            textView3.setBackground(gradientDrawable3);
            ImageView imageView = new ImageView(this);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setVisibility(8);
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            gradientDrawable4.setCornerRadius(W(6.0f));
            imageView.setBackground(gradientDrawable4);
            imageView.setClipToOutline(true);
            frameLayout2.addView(textView3, new FrameLayout.LayoutParams(V(20), V(20), 17));
            frameLayout2.addView(imageView, new FrameLayout.LayoutParams(V(20), V(20), 17));
            String obj = a7.n.V1(u0Var.f4203e).toString();
            e6.x xVar = e6.x.f4223a;
            if (e6.x.f(obj)) {
                e6.x.a(this, obj, imageView, textView3);
            } else if (true ^ a7.n.t1(obj)) {
                textView3.setText(obj);
                textView3.setTextSize(obj.length() <= 2 ? 10.0f : 9.0f);
            } else {
                long j9 = u0Var.f4199a;
                imageView.setTag(Long.valueOf(j9));
                v vVar = q.f4155a;
                q.e(this, new Site(android.support.v4.media.c.m("ql_", j9), u0Var.f4200b, u0Var.f4201c, (String) null, (String) null, 0, true, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, 16312, (t6.e) null), new w3(imageView, u0Var, textView3, i9));
            }
            f10.addView(frameLayout2, new LinearLayout.LayoutParams(V(28), V(28)));
            TextView textView4 = new TextView(this);
            textView4.setText(u0Var.f4200b);
            textView4.setTextSize(9.0f);
            textView4.setGravity(17);
            textView4.setIncludeFontPadding(false);
            textView4.setMaxLines(1);
            textView4.setEllipsize(TextUtils.TruncateAt.END);
            textView4.setTextColor(-12959932);
            textView4.setShadowLayer(2.5f, 0.0f, 0.5f, -1711276033);
            textView4.setPadding(V(1), V(3), V(1), 0);
            f10.addView(textView4, new LinearLayout.LayoutParams(V(42), -2));
            f10.setOnClickListener(new d6.c(this, 1, u0Var));
            f10.setOnLongClickListener(new d6.m(this, 3, u0Var));
            linearLayout.addView(f10);
        }
    }

    public final void H0() {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar.r;
        t5.j.q(frameLayout, "fabHome");
        if (!frameLayout.isLaidOut() || frameLayout.getWidth() == 0 || frameLayout.getHeight() == 0) {
            return;
        }
        Prefs prefs = Prefs.INSTANCE;
        float h9 = j5.e.h(prefs.fabOffsetX(this), 0.0f, 1.0f);
        float h10 = j5.e.h(prefs.fabOffsetY(this), 0.0f, 1.0f);
        float f9 = this.f2528r0;
        float f10 = this.f2526q0;
        frameLayout.setTranslationX(j5.e.h(f9 - ((f9 - f10) * h9), f10, f9));
        float f11 = this.f2532t0;
        float f12 = this.f2530s0;
        frameLayout.setTranslationY(j5.e.h(f11 - ((f11 - f12) * h10), f12, f11));
    }

    public final void I(LinearLayout linearLayout) {
        linearLayout.removeAllViews();
        linearLayout.setPadding(V(12), this.E0 ? 0 : V(10), V(12), V(92));
        boolean f9 = t5.j.f(Prefs.INSTANCE.get(this, "menu_bookmarks_merged", "0"), "1");
        String str = this.f2538y0;
        int i9 = 1;
        if (!f9) {
            BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
            String str2 = this.X;
            List<BookmarkStore.Bookmark> load = bookmarkStore.load(this, str2);
            if (!load.isEmpty()) {
                List<BookmarkStore.Bookmark> load2 = bookmarkStore.load(this, str);
                ArrayList arrayList = new ArrayList(h6.j.p0(load2, 10));
                for (BookmarkStore.Bookmark bookmark : load2) {
                    arrayList.add(new f(bookmark.getName(), bookmark.getUrl()));
                }
                Set M0 = h6.m.M0(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : load) {
                    BookmarkStore.Bookmark bookmark2 = (BookmarkStore.Bookmark) obj;
                    if (!M0.contains(new f(bookmark2.getName(), bookmark2.getUrl()))) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    BookmarkStore.Bookmark bookmark3 = (BookmarkStore.Bookmark) it.next();
                    BookmarkStore.INSTANCE.add(this, this.f2538y0, bookmark3.getName(), bookmark3.getUrl(), bookmark3.getDesc(), bookmark3.getFolder(), bookmark3.getIcon());
                }
                Iterator<T> it2 = load.iterator();
                while (it2.hasNext()) {
                    BookmarkStore.INSTANCE.delete(this, str2, ((BookmarkStore.Bookmark) it2.next()).getId());
                }
            }
            Prefs.INSTANCE.set(this, "menu_bookmarks_merged", "1");
        }
        SiteRepository siteRepository = this.M;
        if (siteRepository == null) {
            t5.j.L0("repo");
            throw null;
        }
        List<Site> homeUserSites = siteRepository.homeUserSites();
        if (!homeUserSites.isEmpty()) {
            if (BookmarkStore.INSTANCE.load(this, str).isEmpty()) {
                for (Site site : homeUserSites) {
                    BookmarkStore.INSTANCE.add(this, this.f2538y0, site.getName(), site.getUrl(), site.getDesc(), "");
                }
            }
            for (Site site2 : homeUserSites) {
                SiteRepository siteRepository2 = this.M;
                if (siteRepository2 == null) {
                    t5.j.L0("repo");
                    throw null;
                }
                siteRepository2.deleteSite(site2.getId());
            }
        }
        if (this.E0) {
            View C = C(true, true);
            C.setTag("home_folded_search");
            linearLayout.addView(C);
            return;
        }
        linearLayout.addView(D());
        linearLayout.addView(new View(this), new LinearLayout.LayoutParams(-1, V(44)));
        linearLayout.addView(C(false, false));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        horizontalScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout f10 = android.support.v4.media.c.f(this, 0, 16);
        f10.setPadding(V(8), V(6), V(8), V(2));
        this.G0 = f10;
        horizontalScrollView.addView(f10);
        G0();
        linearLayout.addView(horizontalScrollView);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        y(linearLayout2, true);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(V(2), 0, V(2), 0);
        this.B0 = linearLayout3;
        RecyclerView recyclerView = new RecyclerView(this, null);
        recyclerView.setLayoutManager(new GridLayoutManager(4));
        recyclerView.setOverScrollMode(2);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(new u4(new p3(this), new q3(this), new l3(this, i9)));
        this.A0 = recyclerView;
        D0();
        F0();
    }

    public final void I0(boolean z8) {
        LinearLayout linearLayout;
        if (this.E0 == z8) {
            return;
        }
        this.E0 = z8;
        Prefs.INSTANCE.set(this, "home_folded", z8 ? "1" : "0");
        if (!this.S || (linearLayout = this.f2537x0) == null) {
            return;
        }
        I(linearLayout);
    }

    public final void J(LinearLayout linearLayout) {
        linearLayout.removeAllViews();
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        final int i9 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout e5 = android.support.v4.media.c.e(this, 0);
        e5.setPadding(V(6), V(2), V(6), V(2));
        TextView textView = new TextView(this);
        textView.setText("🌐 网络搜书");
        float f9 = 12.5f;
        textView.setTextSize(12.5f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f10 = 13.0f;
        gradientDrawable.setCornerRadius(W(13.0f));
        Context context = textView.getContext();
        Object obj = z.e.f12568a;
        int i10 = 2131099681;
        gradientDrawable.setColor(a0.c.a(context, 2131099681));
        textView.setBackground(gradientDrawable);
        textView.setPadding(V(12), V(6), V(12), V(6));
        textView.setOnClickListener(new w2(this, 7));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(V(8));
        e5.addView(textView, layoutParams);
        View K = K(this, "＋ 本地 TXT", new f3(this, 14));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginEnd(V(8));
        e5.addView(K, layoutParams2);
        View K2 = K(this, "🔍 书源搜索", new f3(this, 15));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginEnd(V(8));
        e5.addView(K2, layoutParams3);
        View K3 = K(this, "📖 小说聚合", new f3(this, 16));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginEnd(V(8));
        e5.addView(K3, layoutParams4);
        e5.addView(K(this, "🗂 收藏夹", new f3(this, 17)));
        horizontalScrollView.addView(e5);
        linearLayout.addView(horizontalScrollView);
        List I = j5.e.I(new f("起点中文网", "https://www.qidian.com"), new f("番茄小说", "https://fanqienovel.com"), new f("QQ阅读", "https://yuewen.qq.com"), new f("17K小说网", "https://www.17k.com"), new f("纵横中文", "https://www.zongheng.com"), new f("书旗小说", "https://www.shuqi.com"));
        HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(this);
        horizontalScrollView2.setHorizontalScrollBarEnabled(false);
        horizontalScrollView2.setOverScrollMode(2);
        LinearLayout e9 = android.support.v4.media.c.e(this, 0);
        e9.setPadding(V(6), V(2), V(6), V(2));
        for (Object obj2 : I) {
            int i11 = i9 + 1;
            if (i9 < 0) {
                j5.e.k0();
                throw null;
            }
            f fVar = (f) obj2;
            final String str = (String) fVar.f5260b;
            final String str2 = (String) fVar.f5261c;
            TextView g9 = android.support.v4.media.c.g(this, str, f9);
            Context context2 = g9.getContext();
            Object obj3 = z.e.f12568a;
            g9.setTextColor(a0.c.a(context2, i10));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(W(f10));
            gradientDrawable2.setColor(-1275068417);
            g9.setBackground(gradientDrawable2);
            g9.setPadding(V(12), V(6), V(12), V(6));
            g9.setOnClickListener(new View.OnClickListener() { // from class: d6.d1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z2 z2Var = MainActivity.Companion;
                    MainActivity mainActivity = MainActivity.this;
                    t5.j.r(mainActivity, "this$0");
                    String str3 = str;
                    t5.j.r(str3, "$name");
                    String str4 = str2;
                    t5.j.r(str4, "$url");
                    mainActivity.m0("novel_" + i9, str3, str4);
                }
            });
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams5.setMarginEnd(V(8));
            e9.addView(g9, layoutParams5);
            f9 = 12.5f;
            f10 = 13.0f;
            i10 = 2131099681;
            i9 = i11;
        }
        horizontalScrollView2.addView(e9);
        linearLayout.addView(horizontalScrollView2);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2);
        this.M0 = linearLayout2;
        B0();
    }

    public final void J0(boolean z8) {
        int i9;
        try {
            Window window = getWindow();
            android.support.v4.media.p pVar = new android.support.v4.media.p(getWindow().getDecorView());
            m5.e n2Var = Build.VERSION.SDK_INT >= 30 ? new n2(window, pVar) : new m2(window, pVar);
            if (z8) {
                n2Var.D0();
                n2Var.j0();
                i9 = getWindow().getAttributes().layoutInDisplayCutoutMode;
                this.f2521n1 = Integer.valueOf(i9);
                Window window2 = getWindow();
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window2.setAttributes(attributes);
                a aVar = this.L;
                if (aVar == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                FrameLayout frameLayout = aVar.f197y;
                t5.j.q(frameLayout, "rootFrame");
                this.f2523o1 = new int[]{frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom()};
                frameLayout.setPadding(0, 0, 0, 0);
                frameLayout.setOnApplyWindowInsetsListener(new d6.u0());
                this.f2525p1 = getWindow().getDecorView().getBackground();
                getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
                return;
            }
            n2Var.F0(7);
            Integer num = this.f2521n1;
            if (num != null) {
                int intValue = num.intValue();
                Window window3 = getWindow();
                WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
                attributes2.layoutInDisplayCutoutMode = intValue;
                window3.setAttributes(attributes2);
            }
            a aVar2 = this.L;
            if (aVar2 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar2.f197y.setOnApplyWindowInsetsListener(null);
            int[] iArr = this.f2523o1;
            if (iArr != null) {
                a aVar3 = this.L;
                if (aVar3 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar3.f197y.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            this.f2523o1 = null;
            Drawable drawable = this.f2525p1;
            if (drawable != null) {
                getWindow().setBackgroundDrawable(drawable);
            }
            this.f2525p1 = null;
        } catch (Throwable th) {
            v0.j.S(th);
        }
    }

    public final void K0() {
        int identifier;
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f175b.removeAllViews();
        LayoutInflater from = LayoutInflater.from(this);
        SiteRepository siteRepository = this.M;
        if (siteRepository == null) {
            t5.j.L0("repo");
            throw null;
        }
        List<Site> bottomSites = siteRepository.bottomSites();
        ArrayList arrayList = new ArrayList();
        Iterator<Site> it = bottomSites.iterator();
        while (true) {
            int i9 = 0;
            int i10 = 2;
            if (!it.hasNext()) {
                this.Q = arrayList;
                a aVar2 = this.L;
                if (aVar2 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar2.f175b.addView(L0(from, this, 2131231166, "后退", new f3(this, 29)), 0);
                a aVar3 = this.L;
                if (aVar3 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                int i11 = 1;
                aVar3.f175b.addView(L0(from, this, 2131231170, "前进", new y3(this, i9)), 1);
                View L0 = L0(from, this, 2131231172, "主页", new y3(this, i11));
                a aVar4 = this.L;
                if (aVar4 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar4.f175b.addView(L0, 2);
                View L02 = L0(from, this, 2131231175, "星球", new y3(this, i10));
                a aVar5 = this.L;
                if (aVar5 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar5.f175b.addView(L02, 3);
                a aVar6 = this.L;
                if (aVar6 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                View inflate = from.inflate(2131558463, (ViewGroup) aVar6.f175b, false);
                ImageView imageView = (ImageView) inflate.findViewById(2131362257);
                TextView textView = (TextView) inflate.findViewById(2131362259);
                imageView.setColorFilter(-2959655);
                textView.setTextColor(-2959655);
                imageView.setImageResource(2131231160);
                textView.setText("菜单");
                a aVar7 = this.L;
                if (aVar7 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar7.f175b.addView(inflate, 4);
                inflate.setOnClickListener(new d6.c(this, 4, imageView));
                a aVar8 = this.L;
                if (aVar8 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                final t6.l lVar = new t6.l();
                final t6.l lVar2 = new t6.l();
                final t6.k kVar = new t6.k();
                aVar8.f193u.setOnTouchListener(new View.OnTouchListener() { // from class: d6.a1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        z2 z2Var = MainActivity.Companion;
                        t6.l lVar3 = t6.l.this;
                        t5.j.r(lVar3, "$downRawY");
                        t6.l lVar4 = lVar2;
                        t5.j.r(lVar4, "$startTransY");
                        t6.k kVar2 = kVar;
                        t5.j.r(kVar2, "$dragging");
                        MainActivity mainActivity = this;
                        t5.j.r(mainActivity, "this$0");
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked == 2) {
                                    float rawY = motionEvent.getRawY() - lVar3.f10778b;
                                    if (!kVar2.f10777b && Math.abs(rawY) > mainActivity.V(12)) {
                                        kVar2.f10777b = true;
                                    }
                                    if (kVar2.f10777b) {
                                        ViewParent parent = view.getParent();
                                        t5.j.p(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                        int height = (((ViewGroup) parent).getHeight() - view.getHeight()) - mainActivity.V(8);
                                        view.setTranslationY(j5.e.h(lVar4.f10778b + rawY, -mainActivity.V(8), height - view.getTop() >= 0 ? r0 : 0));
                                    }
                                } else if (actionMasked != 3) {
                                    return false;
                                }
                            }
                            if (kVar2.f10777b) {
                                ViewParent parent2 = view.getParent();
                                t5.j.p(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                                int height2 = ((ViewGroup) parent2).getHeight() - view.getHeight();
                                if (height2 < 1) {
                                    height2 = 1;
                                }
                                Prefs.INSTANCE.set(mainActivity, "nav_peek_y", String.valueOf(j5.e.h(view.getTranslationY() / height2, -0.05f, 0.95f)));
                            } else if (motionEvent.getActionMasked() == 1) {
                                mainActivity.e0();
                                mainActivity.f2507g1 = false;
                                mainActivity.S0(false);
                            }
                        } else {
                            lVar3.f10778b = motionEvent.getRawY();
                            lVar4.f10778b = view.getTranslationY();
                            kVar2.f10777b = false;
                        }
                        return true;
                    }
                });
                l3 l3Var = new l3(this, 5);
                a aVar9 = this.L;
                if (aVar9 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar9.f194v.setOnSwipeRight(new z3(l3Var, this, i9));
                a aVar10 = this.L;
                if (aVar10 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar10.f194v.setOnSwipeLeft(new z3(l3Var, this, i11));
                m1();
                return;
            }
            Site next = it.next();
            if (!t5.j.f(next.getName(), "炫猿导航")) {
                a aVar11 = this.L;
                if (aVar11 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                View inflate2 = from.inflate(2131558463, (ViewGroup) aVar11.f175b, false);
                a aVar12 = this.L;
                if (aVar12 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar12.f175b.addView(inflate2);
                ImageView imageView2 = (ImageView) inflate2.findViewById(2131362257);
                TextView textView2 = (TextView) inflate2.findViewById(2131362259);
                View findViewById = inflate2.findViewById(2131362258);
                if (a7.n.L1(next.getIcon(), "vec:", false) && (identifier = getResources().getIdentifier("ic_".concat(a7.n.B1("vec:", next.getIcon())), "drawable", getPackageName())) != 0) {
                    imageView2.setImageResource(identifier);
                }
                textView2.setText(next.getName());
                inflate2.setOnClickListener(new k0(this, next, imageView2, i10));
                t5.j.n(imageView2);
                t5.j.n(findViewById);
                arrayList.add(new b3(inflate2, imageView2, textView2, findViewById, next));
            }
        }
    }

    public final void L() {
        FrameLayout frameLayout = this.f2505f1;
        if (frameLayout != null) {
            try {
                ViewParent parent = frameLayout.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(frameLayout);
                }
            } catch (Throwable th) {
                v0.j.S(th);
            }
            try {
                a aVar = this.L;
                if (aVar == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                aVar.f197y.removeView(frameLayout);
            } catch (Throwable th2) {
                v0.j.S(th2);
            }
        }
        this.f2505f1 = null;
    }

    public final void M() {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar.f185l.f224a;
        t5.j.q(frameLayout, "getRoot(...)");
        if (frameLayout.getVisibility() != 0) {
            return;
        }
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar2.f186m.setVisibility(0);
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar3.f187n.setVisibility(0);
        frameLayout.animate().translationX(-frameLayout.getWidth()).setDuration(200L).setInterpolator(new AccelerateInterpolator()).withEndAction(new z5.a(1, frameLayout)).start();
        a aVar4 = this.L;
        if (aVar4 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar4.f198z.animate().alpha(0.0f).setDuration(200L).withEndAction(new v2(this, 3)).start();
        a aVar5 = this.L;
        if (aVar5 != null) {
            aVar5.f184k.setVisibility(8);
        } else {
            t5.j.L0("binding");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        if (r3 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M0(final boolean z8) {
        String str;
        final EditText editText = new EditText(this);
        editText.setHint("网址（https://…）");
        editText.setTextSize(13.0f);
        editText.setSingleLine(true);
        final EditText editText2 = new EditText(this);
        editText2.setHint("名称（留空自动识别标题）");
        editText2.setTextSize(13.0f);
        editText2.setSingleLine(true);
        if (this.S) {
            str = "";
        } else {
            m mVar = this.N;
            if (mVar == null) {
                t5.j.L0("webHost");
                throw null;
            }
            str = mVar.d();
        }
        if (!a7.n.t1(str)) {
            editText.setText(str);
            m mVar2 = this.N;
            if (mVar2 == null) {
                t5.j.L0("webHost");
                throw null;
            }
            String title = mVar2.f4719b.getTitle();
            if (title != null) {
                if (!(!a7.n.t1(title))) {
                    title = null;
                }
            }
            Site site = mVar2.f4730m;
            title = site != null ? site.getName() : null;
            if (title == null) {
                title = "";
            }
            String str2 = a7.n.t1(title) ^ true ? title : null;
            if (str2 != null) {
                editText2.setText(str2);
            }
        }
        final EditText editText3 = new EditText(this);
        editText3.setHint("文件夹（留空=默认，填新名称即新建）");
        editText3.setTextSize(13.0f);
        editText3.setSingleLine(true);
        List<String> folders = BookmarkStore.INSTANCE.folders(this, this.f2538y0);
        if (!folders.isEmpty()) {
            editText3.setHint("文件夹（现有：" + h6.m.B0(folders, "/", null, null, null, 62) + "/默认）");
        }
        final t6.n nVar = new t6.n();
        nVar.f10780b = "";
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(V(34), V(34)));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setVisibility(8);
        TextView textView = new TextView(this);
        textView.setTextSize(14.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(-1);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(W(10.0f));
        Context context = textView.getContext();
        Object obj = z.e.f12568a;
        gradientDrawable.setColor(a0.c.a(context, 2131099681));
        textView.setBackground(gradientDrawable);
        textView.setLayoutParams(new LinearLayout.LayoutParams(V(34), V(34)));
        textView.setText("网");
        TextView textView2 = new TextView(this);
        textView2.setText("图标：自动识别网站 logo");
        textView2.setTextSize(11.5f);
        textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100437));
        textView2.setPadding(V(10), 0, 0, 0);
        textView2.setGravity(16);
        TextView textView3 = new TextView(this);
        textView3.setText("🎨 选择图标");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(W(16.0f));
        gradientDrawable2.setColor(a0.c.a(textView3.getContext(), 2131099681));
        textView3.setBackground(gradientDrawable2);
        textView3.setPadding(V(12), V(6), V(12), V(6));
        textView3.setOnClickListener(new p1(this, nVar, imageView, textView, textView2, 2));
        TextView textView4 = new TextView(this);
        textView4.setText("🔍 识别标题");
        textView4.setTextSize(12.0f);
        textView4.setTextColor(a0.c.a(textView4.getContext(), 2131099681));
        textView4.setPadding(V(10), V(8), V(10), V(8));
        textView4.setOnClickListener(new u(editText, this, textView4, editText2, 5));
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        e5.setPadding(V(20), V(10), V(20), 0);
        e5.addView(editText);
        e5.addView(editText2);
        e5.addView(editText3);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, V(10), 0, 0);
        linearLayout.addView(textView);
        linearLayout.addView(imageView);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        linearLayout.addView(textView3);
        e5.addView(linearLayout);
        e5.addView(textView4);
        f.j view = new f.j(this).setTitle("添加到我的网站").setView(e5);
        view.d("添加", new DialogInterface.OnClickListener() { // from class: d6.j2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                boolean z9 = z8;
                z2 z2Var = MainActivity.Companion;
                EditText editText4 = editText;
                t5.j.r(editText4, "$etUrl");
                MainActivity mainActivity = this;
                t5.j.r(mainActivity, "this$0");
                EditText editText5 = editText2;
                t5.j.r(editText5, "$etName");
                EditText editText6 = editText3;
                t5.j.r(editText6, "$etFolder");
                t6.n nVar2 = nVar;
                t5.j.r(nVar2, "$pickedIcon");
                String o02 = v0.j.o0(editText4.getText().toString());
                if (o02 == null) {
                    Toast.makeText(mainActivity, "网址格式不正确，未添加", 0).show();
                    return;
                }
                String obj2 = a7.n.V1(editText5.getText().toString()).toString();
                if (a7.n.t1(obj2)) {
                    obj2 = a7.o.b2(10, v0.j.r0(o02));
                }
                String str3 = obj2;
                String obj3 = a7.n.V1(editText6.getText().toString()).toString();
                if (obj3.length() > 0) {
                    BookmarkStore.INSTANCE.createFolder(mainActivity, mainActivity.f2538y0, obj3);
                }
                BookmarkStore.INSTANCE.add(mainActivity, mainActivity.f2538y0, str3, o02, "", obj3, (String) nVar2.f10780b, z9);
                e6.v.a(mainActivity, str3, o02);
                Toast.makeText(mainActivity, "已添加「" + str3 + "」", 0).show();
                mainActivity.D0();
                mainActivity.F0();
            }
        });
        view.b("取消", null);
        view.e();
    }

    public final void N(float f9) {
        this.N0 = false;
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f176c.setVisibility(8);
        l1();
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        final LinearLayout linearLayout = aVar2.f175b;
        t5.j.q(linearLayout, "bottomNav");
        linearLayout.animate().cancel();
        final int i9 = 1;
        linearLayout.animate().alpha(0.0f).translationY(V(16)).translationX(f9).setDuration(150L).withEndAction(new Runnable(this) { // from class: d6.c1

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MainActivity f2774c;

            {
                this.f2774c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i10 = i9;
                LinearLayout linearLayout2 = linearLayout;
                MainActivity mainActivity = this.f2774c;
                switch (i10) {
                    case 0:
                        z2 z2Var = MainActivity.Companion;
                        t5.j.r(mainActivity, "this$0");
                        t5.j.r(linearLayout2, "$v");
                        if (mainActivity.f2527q1) {
                            linearLayout2.setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        z2 z2Var2 = MainActivity.Companion;
                        t5.j.r(mainActivity, "this$0");
                        t5.j.r(linearLayout2, "$v");
                        if (!mainActivity.S || mainActivity.f2507g1) {
                            linearLayout2.setVisibility(8);
                            linearLayout2.setTranslationX(0.0f);
                            mainActivity.k1(false);
                        } else {
                            linearLayout2.setAlpha(1.0f);
                            linearLayout2.setTranslationY(0.0f);
                            linearLayout2.setTranslationX(0.0f);
                            linearLayout2.setVisibility(0);
                        }
                        mainActivity.n1();
                        break;
                }
            }
        }).start();
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar3.f193u;
        t5.j.q(frameLayout, "navPeek");
        frameLayout.animate().cancel();
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(0);
        this.f2531s1 = true;
        Float f12 = a7.l.f1(Prefs.INSTANCE.get(this, "nav_peek_y", ""));
        if (f12 != null) {
            final float floatValue = f12.floatValue();
            a aVar4 = this.L;
            if (aVar4 == null) {
                t5.j.L0("binding");
                throw null;
            }
            final FrameLayout frameLayout2 = aVar4.f193u;
            t5.j.q(frameLayout2, "navPeek");
            frameLayout2.post(new Runnable() { // from class: d6.h2
                @Override // java.lang.Runnable
                public final void run() {
                    z2 z2Var = MainActivity.Companion;
                    FrameLayout frameLayout3 = frameLayout2;
                    t5.j.r(frameLayout3, "$p");
                    ViewParent parent = frameLayout3.getParent();
                    t5.j.p(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    int height = ((ViewGroup) parent).getHeight() - frameLayout3.getHeight();
                    if (height < 1) {
                        height = 1;
                    }
                    frameLayout3.setTranslationY(j5.e.h(floatValue, -0.05f, 0.95f) * height);
                }
            });
        }
        frameLayout.animate().alpha(1.0f).setDuration(180L).start();
    }

    public final void N0(String str) {
        if (!(d3.g.f2636d && !d3.g.f2637e)) {
            Toast.makeText(this, "签名校验未通过，站点编辑已停用", 1).show();
            return;
        }
        SiteRepository siteRepository = this.M;
        if (siteRepository != null) {
            new i6(this, siteRepository, null, Prefs.INSTANCE.desktopUaDefault(this), new l3(this, 12), null, str, 32).f2956h.show();
        } else {
            t5.j.L0("repo");
            throw null;
        }
    }

    public final void O() {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar.r;
        t5.j.q(frameLayout, "fabHome");
        if (!frameLayout.isLaidOut() || frameLayout.getWidth() == 0 || frameLayout.getHeight() == 0) {
            return;
        }
        int[] iArr = new int[2];
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar2.f183j.getLocationOnScreen(iArr);
        frameLayout.getLocationOnScreen(new int[2]);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int V = V(12);
        float translationX = r1[0] - frameLayout.getTranslationX();
        float translationY = r1[1] - frameLayout.getTranslationY();
        int i9 = iArr[1] + V;
        int V2 = displayMetrics.heightPixels - V(24);
        float f9 = translationX - V;
        if (f9 < 0.0f) {
            f9 = 0.0f;
        }
        this.f2526q0 = -f9;
        float width = (displayMetrics.widthPixels - V) - (translationX + frameLayout.getWidth());
        if (width < 0.0f) {
            width = 0.0f;
        }
        this.f2528r0 = width;
        float f10 = translationY - i9;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.f2530s0 = -f10;
        float height = V2 - (translationY + frameLayout.getHeight());
        this.f2532t0 = height >= 0.0f ? height : 0.0f;
    }

    public final void P(Site site) {
        f.j title = new f.j(this).setTitle("删除站点");
        title.f4411a.f4338f = android.support.v4.media.c.n("确定删除「", site.getName(), "」吗？");
        title.d(getString(2131886134), new d6.d(this, 7, site));
        title.b(getString(2131886125), new y0(this, 2));
        title.e();
    }

    public final void Q(String str) {
        Object systemService = getSystemService("clipboard");
        t5.j.p(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("url", str));
        Toast.makeText(this, "已复制链接", 0).show();
    }

    public final String R() {
        m mVar = this.N;
        if (mVar == null) {
            t5.j.L0("webHost");
            throw null;
        }
        String d9 = mVar.d();
        if (a7.n.t1(d9)) {
            m mVar2 = this.N;
            if (mVar2 == null) {
                t5.j.L0("webHost");
                throw null;
            }
            Site site = mVar2.f4730m;
            if (site == null || (d9 = site.getUrl()) == null) {
                d9 = "";
            }
        }
        return u1.c(d9);
    }

    public final void S() {
        LinearLayout linearLayout = this.f2513j1;
        if (linearLayout != null) {
            ViewParent parent = linearLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(linearLayout);
            }
        }
        this.f2513j1 = null;
    }

    public final void S0(boolean z8) {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        LinearLayout linearLayout = aVar.f175b;
        t5.j.q(linearLayout, "bottomNav");
        linearLayout.animate().cancel();
        this.N0 = true;
        linearLayout.setVisibility(0);
        linearLayout.setTranslationX(0.0f);
        k1(true);
        if (z8) {
            linearLayout.setAlpha(1.0f);
            linearLayout.setTranslationY(0.0f);
        } else {
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(V(16));
            linearLayout.animate().alpha(1.0f).translationY(0.0f).setDuration(180L).start();
        }
        n1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b6, code lost:
    
        if (r2 == null) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116 A[EDGE_INSN: B:62:0x0116->B:63:0x0116 BREAK  A[LOOP:0: B:53:0x00f4->B:91:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[LOOP:0: B:53:0x00f4->B:91:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(EditText editText) {
        boolean z8;
        Object obj;
        String obj2;
        boolean z9;
        String str;
        Object S;
        String concat;
        String str2;
        String obj3 = a7.n.V1(editText.getText().toString()).toString();
        boolean z10 = true;
        if (obj3.length() == 0) {
            editText.requestFocus();
            return;
        }
        if (a7.n.j1(obj3, ' ') || a7.n.j1(obj3, '\n')) {
            z8 = false;
        } else if (a7.n.L1(obj3, "http://", false) || a7.n.L1(obj3, "https://", false)) {
            z8 = true;
        } else {
            a7.h[] hVarArr = a7.h.f278b;
            Pattern compile = Pattern.compile("^[\\w\\-]+(\\.[\\w\\-]+)+.*$", 66);
            t5.j.q(compile, "compile(...)");
            z8 = compile.matcher(obj3).matches();
        }
        if (!z8) {
            n7.m mVar = b1.f3998a;
            ArrayList c6 = b1.c(this, this.C0);
            Iterator it = c6.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                d1 d1Var = (d1) obj;
                if (!d1Var.f4026d) {
                    if (t5.j.f(d1Var.f4023a, this.D0)) {
                        z9 = true;
                        if (!z9) {
                            break;
                        }
                    }
                }
                z9 = false;
                if (!z9) {
                }
            }
            d1 d1Var2 = (d1) obj;
            if (d1Var2 == null) {
                Iterator it2 = c6.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (!((d1) next).f4026d) {
                        r7 = next;
                        break;
                    }
                }
                d1Var2 = (d1) r7;
            }
            if (d1Var2 == null) {
                Toast.makeText(this, "当前分类为站点直达，请点击上方条目打开", 0).show();
                return;
            }
            n7.m mVar2 = b1.f3998a;
            String str3 = d1Var2.f4024b;
            t5.j.r(str3, "base");
            String encode = URLEncoder.encode(obj3, "UTF-8");
            t5.j.q(encode, "encode(...)");
            String F1 = a7.n.F1(encode, "+", "%20");
            if (a7.n.i1(str3, "%s", false)) {
                obj2 = a7.n.F1(str3, "%s", F1);
            } else {
                obj2 = a7.n.V1(str3).toString();
                if (a7.n.l1(obj2, "=") || a7.n.l1(obj2, "/") || a7.n.l1(obj2, "?")) {
                    obj2 = obj2.concat(F1);
                }
            }
            p0(this, new Site(android.support.v4.media.c.m("home_search_", System.currentTimeMillis()), "搜索:".concat(obj3), obj2, (String) null, (String) null, 0, true, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, 16312, (t6.e) null));
            return;
        }
        if (!a7.n.L1(obj3, "http://", false) && !a7.n.L1(obj3, "https://", false)) {
            obj3 = "https://".concat(obj3);
        }
        str = obj3;
        try {
            S = new URI(str).getHost();
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        String str4 = (String) (S instanceof g ? null : S);
        if (str4 != null && !a7.n.t1(str4)) {
            z10 = false;
        }
        if (z10 || !a7.n.j1(str4, '.')) {
            Toast.makeText(this, "网址格式有误，请检查后重试", 0).show();
            return;
        } else {
            concat = "home_url_".concat(str4);
            t5.j.r(str, "url");
            try {
                str2 = Uri.parse(str).getHost();
            } catch (Throwable unused) {
            }
        }
        str2 = "";
        p0(this, new Site(concat, a7.n.B1("www.", str2), str, (String) null, (String) null, 0, true, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, 16312, (t6.e) null));
    }

    public final PopupWindow T0(TextView textView, LinearLayout linearLayout) {
        int V = V(268);
        int V2 = V(8);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(V2, V(6), V2, V(10));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(V, -2));
        PopupWindow popupWindow = new PopupWindow((View) frameLayout, -2, -2, true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setElevation(0.0f);
        int V3 = (V(2) + (textView.getWidth() - V)) - V2;
        popupWindow.showAsDropDown(textView, V3 <= 0 ? V3 : 0, V(4));
        return popupWindow;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:25:0x0008, B:7:0x002e, B:9:0x0041, B:10:0x0046, B:12:0x004d, B:14:0x0051, B:15:0x005a, B:18:0x007e, B:19:0x0083, B:20:0x0044, B:4:0x0019), top: B:24:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:25:0x0008, B:7:0x002e, B:9:0x0041, B:10:0x0046, B:12:0x004d, B:14:0x0051, B:15:0x005a, B:18:0x007e, B:19:0x0083, B:20:0x0044, B:4:0x0019), top: B:24:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:25:0x0008, B:7:0x002e, B:9:0x0041, B:10:0x0046, B:12:0x004d, B:14:0x0051, B:15:0x005a, B:18:0x007e, B:19:0x0083, B:20:0x0044, B:4:0x0019), top: B:24:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:25:0x0008, B:7:0x002e, B:9:0x0041, B:10:0x0046, B:12:0x004d, B:14:0x0051, B:15:0x005a, B:18:0x007e, B:19:0x0083, B:20:0x0044, B:4:0x0019), top: B:24:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(boolean z8, String str) {
        String str2;
        m mVar;
        if (z8) {
            try {
                if (a7.n.l1(a7.n.R1(str, '?'), ".png")) {
                    str2 = "image/png";
                    String guessFileName = URLUtil.guessFileName(str, null, str2);
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(!z8 ? Environment.DIRECTORY_PICTURES : Environment.DIRECTORY_DOWNLOADS, guessFileName);
                    mVar = this.N;
                    if (mVar != null) {
                        t5.j.L0("webHost");
                        throw null;
                    }
                    Site site = mVar.f4730m;
                    if (site != null) {
                        request.addRequestHeader("Referer", site.getUrl());
                    }
                    Object systemService = getSystemService("download");
                    t5.j.p(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                    ((DownloadManager) systemService).enqueue(request);
                    Toast.makeText(this, "已开始下载：" + guessFileName, 0).show();
                    return;
                }
            } catch (Throwable unused) {
                Toast.makeText(this, "下载失败，已复制链接", 0).show();
                Q(str);
                return;
            }
        }
        str2 = (z8 && a7.n.l1(a7.n.R1(str, '?'), ".webp")) ? "image/webp" : z8 ? "image/jpeg" : null;
        String guessFileName2 = URLUtil.guessFileName(str, null, str2);
        DownloadManager.Request request2 = new DownloadManager.Request(Uri.parse(str));
        request2.setNotificationVisibility(1);
        request2.setDestinationInExternalPublicDir(!z8 ? Environment.DIRECTORY_PICTURES : Environment.DIRECTORY_DOWNLOADS, guessFileName2);
        mVar = this.N;
        if (mVar != null) {
        }
    }

    public final void U0(e6.j0 j0Var) {
        List<MusicLibrary.Playlist> list = MusicLibrary.INSTANCE.list(this);
        ArrayList arrayList = new ArrayList(h6.j.p0(list, 10));
        for (MusicLibrary.Playlist playlist : list) {
            arrayList.add(playlist.getName() + "（" + playlist.getSongs().size() + "首）");
        }
        Object[] array = arrayList.toArray(new String[0]);
        t5.j.r(array, "<this>");
        int length = array.length;
        Object[] copyOf = Arrays.copyOf(array, length + 1);
        System.arraycopy(new String[]{"＋ 新建歌单并收藏"}, 0, copyOf, length, 1);
        t5.j.n(copyOf);
        String[] strArr = (String[]) copyOf;
        f.j title = new f.j(this).setTitle("收藏到歌单");
        title.a(strArr, new k1(strArr, this, j0Var, list));
        title.b("取消", null);
        title.e();
    }

    public final int V(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void V0(Site site) {
        SiteRepository siteRepository = this.M;
        if (siteRepository != null) {
            new i6(this, siteRepository, site, false, new l3(this, 13), new l3(this, 14), null, 64).f2956h.show();
        } else {
            t5.j.L0("repo");
            throw null;
        }
    }

    public final float W(float f9) {
        return f9 * getResources().getDisplayMetrics().density;
    }

    public final void W0(String str, LinearLayout linearLayout) {
        L();
        FrameLayout frameLayout = new FrameLayout(this);
        Context context = frameLayout.getContext();
        Object obj = z.e.f12568a;
        frameLayout.setBackgroundColor(a0.c.a(context, 2131099684));
        frameLayout.setElevation(V(1));
        frameLayout.setClickable(true);
        frameLayout.setFitsSystemWindows(true);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(V(8), V(10), V(14), V(10));
        linearLayout3.setBackgroundColor(a0.c.a(linearLayout3.getContext(), 2131099684));
        TextView textView = new TextView(this);
        textView.setText("‹");
        textView.setTextSize(28.0f);
        textView.setTextColor(a0.c.a(textView.getContext(), 2131100436));
        textView.setPadding(V(6), 0, V(12), 0);
        textView.setOnClickListener(new x0(this, 3));
        linearLayout3.addView(textView);
        TextView g9 = android.support.v4.media.c.g(this, str, 17.0f);
        g9.setTypeface(g9.getTypeface(), 1);
        g9.setTextColor(a0.c.a(g9.getContext(), 2131100436));
        linearLayout3.addView(g9, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(linearLayout3);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setOverScrollMode(2);
        scrollView.setHorizontalScrollBarEnabled(false);
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        linearLayout2.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        frameLayout.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        ViewParent parent = aVar.f195w.getParent();
        t5.j.p(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout2 = (FrameLayout) parent;
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        int indexOfChild = frameLayout2.indexOfChild(aVar2.f176c);
        int childCount = frameLayout2.getChildCount();
        if (indexOfChild < childCount) {
            indexOfChild = childCount;
        }
        frameLayout2.addView(frameLayout, indexOfChild);
        this.f2505f1 = frameLayout;
    }

    public final TextView X(String str) {
        TextView g9 = android.support.v4.media.c.g(this, str, 12.0f);
        Context context = g9.getContext();
        Object obj = z.e.f12568a;
        g9.setTextColor(a0.c.a(context, 2131100437));
        g9.setPadding(0, V(6), 0, V(14));
        return g9;
    }

    public final void X0(boolean z8) {
        this.S = z8;
        p0 p0Var = this.F0;
        int i9 = 1;
        if (p0Var != null) {
            p0Var.f3127c = z8 && this.f2505f1 == null;
        }
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f195w.setVisibility(z8 ? 0 : 8);
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar2.B.setVisibility(z8 ? 8 : 0);
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar3.f196x.setVisibility(z8 ? 8 : 0);
        if (z8) {
            this.f2527q1 = false;
            this.f2507g1 = false;
            e0();
            S0(true);
        } else {
            N(0.0f);
        }
        a aVar4 = this.L;
        if (aVar4 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar4.C.setVisibility(8);
        a aVar5 = this.L;
        if (aVar5 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar5.r.setVisibility(z8 ? 8 : 0);
        if (!z8) {
            a aVar6 = this.L;
            if (aVar6 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar6.r.post(new v2(this, i9));
        }
        if (z8) {
            PopupWindow popupWindow = this.f2534u0;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            this.f2536w0 = false;
        }
        o1();
        if (z8) {
            f0();
        }
        if (z8) {
            m mVar = this.N;
            if (mVar == null) {
                t5.j.L0("webHost");
                throw null;
            }
            mVar.f4729l.post(new f6.a(mVar, 2));
        } else {
            m mVar2 = this.N;
            if (mVar2 == null) {
                t5.j.L0("webHost");
                throw null;
            }
            mVar2.f4729l.post(new f6.a(mVar2, i9));
            try {
                mVar2.f4719b.resumeTimers();
            } catch (Throwable th) {
                v0.j.S(th);
            }
        }
        if (z8) {
            y0();
        }
        m1();
    }

    public final f0 Z() {
        return (f0) this.f2508h0.getValue();
    }

    public final void Z0() {
        PopupWindow popupWindow = this.f2509h1;
        int i9 = 1;
        int i10 = 0;
        if (popupWindow != null && popupWindow.isShowing()) {
            PopupWindow popupWindow2 = this.f2509h1;
            if (popupWindow2 != null) {
                popupWindow2.dismiss();
                return;
            }
            return;
        }
        Map n02 = v0.j.n0(new f("QQ社群", "QQ千人群"));
        List I = j5.e.I(new k3(this, n02, i10), new k3(this, n02, i9), new l3(this, i10));
        ViewPager2 viewPager2 = new ViewPager2(this);
        viewPager2.setAdapter(new i3(I));
        viewPager2.setOffscreenPageLimit(2);
        List<String> I2 = j5.e.I("●", "●", "●");
        ArrayList arrayList = new ArrayList(h6.j.p0(I2, 10));
        for (String str : I2) {
            TextView textView = new TextView(this);
            textView.setText(str);
            textView.setTextSize(9.0f);
            textView.setTextColor(1442840575);
            arrayList.add(textView);
        }
        LinearLayout f9 = android.support.v4.media.c.f(this, 0, 17);
        f9.setPadding(V(14), V(6), V(14), 0);
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                j5.e.k0();
                throw null;
            }
            TextView textView2 = (TextView) next;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 > 0) {
                layoutParams.setMarginStart(V(5));
            }
            f9.addView(textView2, layoutParams);
            i11 = i12;
        }
        ((List) viewPager2.f1566i.f2683b).add(new d4.b(i9, arrayList));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Object obj = z.e.f12568a;
        linearLayout.setBackground(b.b(this, 2131230841));
        linearLayout.addView(viewPager2, new LinearLayout.LayoutParams(-1, V(118)));
        linearLayout.addView(f9, new LinearLayout.LayoutParams(-1, -2));
        TextView textView3 = new TextView(this);
        textView3.setText("▾");
        textView3.setTextSize(13.0f);
        textView3.setTextColor(-1275068417);
        textView3.setGravity(17);
        textView3.setPadding(0, V(3), 0, V(6));
        textView3.setOnClickListener(new x0(this, 4));
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setPadding(V(16), 0, V(16), 0);
        frameLayout.addView(linearLayout);
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(aVar.f197y.getWidth(), 1073741824), 0);
        int[] iArr = new int[2];
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar2.f175b.getLocationInWindow(iArr);
        int V = (iArr[1] - V(24)) - frameLayout.getMeasuredHeight();
        PopupWindow popupWindow3 = new PopupWindow((View) frameLayout, -1, -2, true);
        popupWindow3.setOutsideTouchable(true);
        popupWindow3.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow3.setElevation(V(8));
        popupWindow3.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: d6.f1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                z2 z2Var = MainActivity.Companion;
                MainActivity mainActivity = MainActivity.this;
                t5.j.r(mainActivity, "this$0");
                mainActivity.f2509h1 = null;
            }
        });
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        popupWindow3.showAtLocation(aVar3.f183j, 0, 0, V);
        this.f2509h1 = popupWindow3;
    }

    public final String[] a0() {
        String string = getString(2131886351);
        t5.j.q(string, "getString(...)");
        String string2 = getString(2131886348);
        t5.j.q(string2, "getString(...)");
        String string3 = getString(2131886352);
        t5.j.q(string3, "getString(...)");
        String string4 = getString(2131886349);
        t5.j.q(string4, "getString(...)");
        String string5 = getString(2131886350);
        t5.j.q(string5, "getString(...)");
        return new String[]{string, string2, string3, string4, string5};
    }

    public final void a1(e6.j0 j0Var) {
        View view = this.S0;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        TextView textView = (TextView) view.findViewById(2131362490);
        String[] strArr = new String[2];
        strArr[0] = j0Var.f4089a;
        String str = j0Var.f4090b;
        if (a7.n.t1(str)) {
            str = "";
        }
        strArr[1] = str;
        List I = j5.e.I(strArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : I) {
            if (!a7.n.t1((String) obj)) {
                arrayList.add(obj);
            }
        }
        textView.setText(h6.m.B0(arrayList, " - ", null, null, null, 62));
        l1();
        A0();
        p1();
        q1();
    }

    public final String b0(View view) {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        if (t5.j.f(view, aVar.f186m)) {
            return "edge_handle_y_l";
        }
        a aVar2 = this.L;
        if (aVar2 != null) {
            return t5.j.f(view, aVar2.f187n) ? "edge_handle_y_r" : "drawer_handle_y";
        }
        t5.j.L0("binding");
        throw null;
    }

    public final void b1(n3.b bVar) {
        EditText editText = new EditText(this);
        editText.setHint("歌单名称");
        editText.setTextSize(13.0f);
        editText.setSingleLine(true);
        List<String> I = j5.e.I("music_note_beamed", "heart_fill", "star_fill", "fire", "trophy_fill", "people_fill", "rocket_fill", "lightning_fill", "cloud_fill", "compass_fill");
        t6.n nVar = new t6.n();
        nVar.f10780b = I.get(0);
        LinearLayout e5 = android.support.v4.media.c.e(this, 0);
        for (String str : I) {
            ImageView imageView = new ImageView(this);
            e6.x xVar = e6.x.f4223a;
            Context context = imageView.getContext();
            t5.j.q(context, "getContext(...)");
            int e9 = e6.x.e(context, str);
            if (e9 != 0) {
                imageView.setImageResource(e9);
            }
            Context context2 = imageView.getContext();
            Object obj = z.e.f12568a;
            imageView.setColorFilter(a0.c.a(context2, 2131099681));
            imageView.setPadding(V(6), V(6), V(6), V(6));
            imageView.setOnClickListener(new p1(nVar, str, I, e5, imageView));
            e5.addView(imageView);
        }
        t6.n nVar2 = new t6.n();
        nVar2.f10780b = "1F6F5C";
        LinearLayout e10 = android.support.v4.media.c.e(this, 0);
        for (String str2 : e6.x.f4224b) {
            View view = new View(this);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(Color.parseColor("#" + str2));
            view.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(V(22), V(22));
            layoutParams.setMargins(V(6), 0, V(6), 0);
            view.setLayoutParams(layoutParams);
            view.setOnClickListener(new d6.c(nVar2, 7, str2));
            e10.addView(view);
        }
        LinearLayout e11 = android.support.v4.media.c.e(this, 1);
        e11.setPadding(V(20), V(10), V(20), 0);
        e11.addView(editText);
        TextView textView = new TextView(this);
        textView.setText("选择图标");
        textView.setTextSize(11.0f);
        textView.setPadding(0, V(10), 0, 0);
        e11.addView(textView);
        NestedScrollView nestedScrollView = new NestedScrollView(this, null);
        nestedScrollView.addView(e5);
        e11.addView(nestedScrollView);
        TextView g9 = android.support.v4.media.c.g(this, "选择颜色", 11.0f);
        g9.setPadding(0, V(10), 0, 0);
        e11.addView(g9);
        e11.addView(e10);
        f.j view2 = new f.j(this).setTitle("新建歌单").setView(e11);
        view2.d("创建", new q1(editText, this, nVar, nVar2, bVar));
        view2.b("取消", null);
        view2.e();
    }

    public final void bindMusicPageForTest$app_release(View view) {
        t5.j.r(view, "page");
        w(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f c0(View view) {
        int top;
        int height;
        ViewParent parent = view.getParent();
        t5.j.p(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        int V = V(12) + aVar.f192t.getBottom();
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        ViewParent parent2 = aVar2.f175b.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        Object parent3 = aVar3.f194v.getParent();
        View view2 = parent3 instanceof View ? (View) parent3 : null;
        int top2 = view2 != null ? view2.getTop() : 0;
        if (viewGroup != null) {
            a aVar4 = this.L;
            if (aVar4 == null) {
                t5.j.L0("binding");
                throw null;
            }
            if (viewGroup != aVar4.f183j) {
                int top3 = viewGroup.getTop() + top2;
                a aVar5 = this.L;
                if (aVar5 == null) {
                    t5.j.L0("binding");
                    throw null;
                }
                top = aVar5.f194v.getTop() + top3;
                height = (top - view.getHeight()) - V(6);
                if (V > height) {
                    V = height;
                }
                return new f(Integer.valueOf(V), Integer.valueOf(height));
            }
        }
        a aVar6 = this.L;
        if (aVar6 == null) {
            t5.j.L0("binding");
            throw null;
        }
        top = aVar6.f175b.getTop();
        height = (top - view.getHeight()) - V(6);
        if (V > height) {
        }
        return new f(Integer.valueOf(V), Integer.valueOf(height));
    }

    public final void c1(final MusicLibrary.Playlist playlist) {
        int i9 = 0;
        if (playlist.getSongs().isEmpty()) {
            Toast.makeText(this, "歌单还没有歌，去音沸搜索长按 ♡ 收藏", 0).show();
            return;
        }
        final t6.n nVar = new t6.n();
        int i10 = 1;
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        int i11 = 10;
        e5.setPadding(V(20), V(10), V(20), 0);
        final int i12 = 0;
        for (Object obj : playlist.getSongs()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                j5.e.k0();
                throw null;
            }
            final MusicLibrary.Song song = (MusicLibrary.Song) obj;
            LinearLayout f9 = android.support.v4.media.c.f(this, i9, 16);
            f9.setPadding(V(4), V(i11), V(4), V(i11));
            TypedArray obtainStyledAttributes = obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
            Drawable drawable = obtainStyledAttributes.getDrawable(i9);
            obtainStyledAttributes.recycle();
            f9.setBackground(drawable);
            TextView textView = new TextView(this);
            textView.setText(i13 + ". " + song.getTitle() + " - " + song.getArtist());
            textView.setTextSize(13.5f);
            Context context = textView.getContext();
            Object obj2 = z.e.f12568a;
            textView.setTextColor(a0.c.a(context, 2131100436));
            textView.setMaxLines(i10);
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            f9.addView(textView, new LinearLayout.LayoutParams(i9, -2, 1.0f));
            TextView textView2 = new TextView(this);
            textView2.setText("🗑");
            textView2.setTextSize(14.0f);
            textView2.setPadding(V(10), V(2), V(2), V(2));
            final int i14 = i12;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: d6.k2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    final int i15 = i14;
                    z2 z2Var = MainActivity.Companion;
                    final MainActivity mainActivity = this;
                    t5.j.r(mainActivity, "this$0");
                    final MusicLibrary.Playlist playlist2 = playlist;
                    t5.j.r(playlist2, "$pl");
                    final MusicLibrary.Song song2 = song;
                    t5.j.r(song2, "$s");
                    final t6.n nVar2 = nVar;
                    t5.j.r(nVar2, "$listDialog");
                    f.j title = new f.j(mainActivity).setTitle("删除歌曲");
                    title.f4411a.f4338f = "从歌单「" + playlist2.getName() + "」中删除「" + song2.getTitle() + "」？";
                    title.d("删除", new DialogInterface.OnClickListener() { // from class: d6.o2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i16) {
                            Object obj3;
                            z2 z2Var2 = MainActivity.Companion;
                            MainActivity mainActivity2 = mainActivity;
                            t5.j.r(mainActivity2, "this$0");
                            MusicLibrary.Playlist playlist3 = playlist2;
                            t5.j.r(playlist3, "$pl");
                            MusicLibrary.Song song3 = song2;
                            t5.j.r(song3, "$s");
                            t6.n nVar3 = nVar2;
                            t5.j.r(nVar3, "$listDialog");
                            MusicLibrary musicLibrary = MusicLibrary.INSTANCE;
                            musicLibrary.removeSong(mainActivity2, playlist3.getId(), i15);
                            Toast.makeText(mainActivity2, "已删除「" + song3.getTitle() + "」", 0).show();
                            LinearLayout linearLayout = mainActivity2.V;
                            if (linearLayout != null) {
                                mainActivity2.F(linearLayout);
                            }
                            f.k kVar = (f.k) nVar3.f10780b;
                            if (kVar != null) {
                                kVar.dismiss();
                            }
                            Iterator<T> it = musicLibrary.list(mainActivity2).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj3 = null;
                                    break;
                                } else {
                                    obj3 = it.next();
                                    if (t5.j.f(((MusicLibrary.Playlist) obj3).getId(), playlist3.getId())) {
                                        break;
                                    }
                                }
                            }
                            MusicLibrary.Playlist playlist4 = (MusicLibrary.Playlist) obj3;
                            if (playlist4 != null) {
                                mainActivity2.c1(playlist4);
                            }
                        }
                    });
                    title.b("取消", null);
                    title.e();
                }
            });
            f9.addView(textView2);
            f9.setOnClickListener(new View.OnClickListener() { // from class: d6.l2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z2 z2Var = MainActivity.Companion;
                    MainActivity mainActivity = this;
                    t5.j.r(mainActivity, "this$0");
                    MusicLibrary.Playlist playlist2 = playlist;
                    t5.j.r(playlist2, "$pl");
                    List<MusicLibrary.Song> songs = playlist2.getSongs();
                    ArrayList arrayList = new ArrayList(h6.j.p0(songs, 10));
                    for (MusicLibrary.Song song2 : songs) {
                        arrayList.add(new e6.j0(song2.getTitle(), song2.getArtist(), song2.getUrl(), song2.getPic()));
                    }
                    mainActivity.u0(i12, arrayList);
                }
            });
            e5.addView(f9);
            i9 = 0;
            i10 = 1;
            i12 = i13;
            i11 = 10;
        }
        f.j view = new f.j(this).setTitle(playlist.getName() + " · 点击播放").setView(e5);
        view.c("清空歌曲", new e2(1, playlist, this));
        view.b("完成", null);
        f.k create = view.create();
        t5.j.q(create, "create(...)");
        nVar.f10780b = create;
        create.show();
    }

    public final void d0() {
        LinearLayout linearLayout = this.V0;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(8);
        ViewParent parent = linearLayout.getParent();
        if (parent != null) {
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            View findViewById = viewGroup != null ? viewGroup.findViewById(2131362255) : null;
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
        }
        this.W0 = null;
        this.X0 = null;
        this.Y0 = null;
        this.Z0 = null;
        this.a1 = null;
        this.f2497b1 = -1;
    }

    public final void d1(final u0 u0Var) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        e5.setPadding(V(20), V(8), V(20), 0);
        final EditText editText = new EditText(this);
        editText.setHint("网址（https://…）");
        if (u0Var == null || (str = u0Var.f4201c) == null) {
            str = "";
        }
        editText.setText(str);
        editText.setTextSize(13.0f);
        editText.setSingleLine(true);
        final EditText editText2 = new EditText(this);
        editText2.setHint("名称（留空自动识别标题）");
        if (u0Var == null || (str2 = u0Var.f4200b) == null) {
            str2 = "";
        }
        editText2.setText(str2);
        editText2.setTextSize(13.0f);
        editText2.setSingleLine(true);
        final t6.n nVar = new t6.n();
        if (u0Var == null || (str3 = u0Var.f4203e) == null) {
            str3 = "";
        }
        nVar.f10780b = str3;
        final ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(V(24), V(24)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(W(7.0f));
        imageView.setBackground(gradientDrawable);
        imageView.setClipToOutline(true);
        imageView.setVisibility(8);
        final TextView textView = new TextView(this);
        textView.setTextSize(11.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        textView.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(W(7.0f));
        Object obj = z.e.f12568a;
        gradientDrawable2.setColor(a0.c.a(this, 2131099681));
        textView.setBackground(gradientDrawable2);
        textView.setLayoutParams(new LinearLayout.LayoutParams(V(24), V(24)));
        textView.setText("网");
        final TextView textView2 = new TextView(this);
        textView2.setText("图标：自动识别网站图标");
        textView2.setTextSize(11.5f);
        textView2.setTextColor(a0.c.a(this, 2131100437));
        textView2.setPadding(V(8), 0, 0, 0);
        textView2.setGravity(16);
        TextView textView3 = new TextView(this);
        textView3.setText("🎨 选择图标");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(W(16.0f));
        gradientDrawable3.setColor(a0.c.a(this, 2131099681));
        textView3.setBackground(gradientDrawable3);
        textView3.setPadding(V(12), V(6), V(12), V(6));
        textView3.setOnClickListener(new g1(this, nVar, imageView, textView, textView2, editText2, editText));
        TextView textView4 = new TextView(this);
        textView4.setText("🔍 识别标题");
        textView4.setTextSize(12.0f);
        textView4.setTextColor(a0.c.a(this, 2131099681));
        textView4.setPadding(V(10), V(8), V(10), V(8));
        textView4.setOnClickListener(new g1(editText, this, editText2, nVar, imageView, textView, textView2));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: d6.h1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z8) {
                z2 z2Var = MainActivity.Companion;
                EditText editText3 = editText2;
                t5.j.r(editText3, "$etName");
                EditText editText4 = editText;
                t5.j.r(editText4, "$etUrl");
                MainActivity mainActivity = this;
                t5.j.r(mainActivity, "this$0");
                t6.n nVar2 = nVar;
                t5.j.r(nVar2, "$pickedIcon");
                ImageView imageView2 = imageView;
                t5.j.r(imageView2, "$ivPreview");
                TextView textView5 = textView;
                t5.j.r(textView5, "$tvLetter");
                TextView textView6 = textView2;
                t5.j.r(textView6, "$tvState");
                if (z8) {
                    return;
                }
                Editable text = editText3.getText();
                t5.j.q(text, "getText(...)");
                if (!a7.n.t1(text) || v0.j.o0(editText4.getText().toString()) == null) {
                    return;
                }
                MainActivity.e1(editText4, mainActivity, editText3, nVar2, imageView2, textView5, textView6);
            }
        });
        editText2.addTextChangedListener(new h4(this, nVar, imageView, textView, textView2, editText2, editText));
        final EditText editText3 = new EditText(this);
        editText3.setHint("自定义字符（可选，如 🎵；留空则用图标库/网站图标）");
        e6.x xVar = e6.x.f4223a;
        if (u0Var == null || (str4 = u0Var.f4203e) == null) {
            str4 = "";
        }
        if (e6.x.f(str4) || u0Var == null || (str5 = u0Var.f4203e) == null) {
            str5 = "";
        }
        editText3.setText(str5);
        editText3.setTextSize(13.0f);
        editText3.setSingleLine(true);
        e5.addView(editText);
        e5.addView(editText2);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, V(8), 0, 0);
        linearLayout.addView(textView);
        linearLayout.addView(imageView);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        linearLayout.addView(textView3);
        e5.addView(linearLayout);
        e5.addView(editText3);
        e5.addView(textView4);
        f1(editText2, this, editText, nVar, imageView, textView, textView2);
        f.j view = new f.j(this).setTitle(u0Var == null ? "添加快链" : "编辑快链").setView(e5);
        view.d(u0Var == null ? "添加" : "保存", new DialogInterface.OnClickListener() { // from class: d6.i1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                z2 z2Var = MainActivity.Companion;
                EditText editText4 = editText;
                t5.j.r(editText4, "$etUrl");
                MainActivity mainActivity = this;
                t5.j.r(mainActivity, "this$0");
                EditText editText5 = editText2;
                t5.j.r(editText5, "$etName");
                EditText editText6 = editText3;
                t5.j.r(editText6, "$etChar");
                t6.n nVar2 = nVar;
                t5.j.r(nVar2, "$pickedIcon");
                String obj2 = a7.n.V1(editText4.getText().toString()).toString();
                String o02 = v0.j.o0(obj2);
                String str6 = o02 == null ? obj2 : o02;
                if (!a7.n.L1(str6, "http", false)) {
                    Toast.makeText(mainActivity, "请填写正确的网址", 0).show();
                    return;
                }
                String obj3 = a7.n.V1(editText5.getText().toString()).toString();
                if (a7.n.t1(obj3)) {
                    obj3 = a7.o.b2(10, v0.j.r0(str6));
                }
                String str7 = obj3;
                String obj4 = a7.n.V1(editText6.getText().toString()).toString();
                if (a7.n.t1(obj4)) {
                    obj4 = (String) nVar2.f10780b;
                }
                String str8 = obj4;
                e6.u0 u0Var2 = u0Var;
                if (u0Var2 == null) {
                    n7.m mVar = e6.v0.f4207a;
                    t5.j.r(str8, "icon");
                    String obj5 = a7.n.V1(str7).toString();
                    String obj6 = a7.n.V1(str6).toString();
                    long currentTimeMillis = System.currentTimeMillis();
                    t5.j.r(obj5, "name");
                    int hashCode = obj5.hashCode();
                    int[] iArr = e6.v0.f4209c;
                    e6.v0.d(mainActivity, h6.m.E0(new e6.u0(currentTimeMillis, obj5, obj6, iArr[Math.floorMod(hashCode, iArr.length)], a7.n.V1(str8).toString()), e6.v0.b(mainActivity)));
                } else {
                    n7.m mVar2 = e6.v0.f4207a;
                    int hashCode2 = str7.hashCode();
                    int[] iArr2 = e6.v0.f4209c;
                    int i10 = iArr2[Math.floorMod(hashCode2, iArr2.length)];
                    long j9 = u0Var2.f4199a;
                    t5.j.r(str8, "icon");
                    e6.u0 u0Var3 = new e6.u0(j9, str7, str6, i10, str8);
                    List<e6.u0> b9 = e6.v0.b(mainActivity);
                    ArrayList arrayList = new ArrayList(h6.j.p0(b9, 10));
                    for (e6.u0 u0Var4 : b9) {
                        if (u0Var4.f4199a == u0Var3.f4199a) {
                            u0Var4 = u0Var3;
                        }
                        arrayList.add(u0Var4);
                    }
                    e6.v0.d(mainActivity, arrayList);
                }
                mainActivity.G0();
            }
        });
        view.b("取消", null);
        view.e();
    }

    public final void e0() {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar.f193u;
        t5.j.q(frameLayout, "navPeek");
        frameLayout.animate().cancel();
        this.f2531s1 = false;
        frameLayout.setVisibility(8);
    }

    public final void f0() {
        a aVar = this.L;
        if (aVar != null) {
            aVar.f190q.setVisibility(8);
        } else {
            t5.j.L0("binding");
            throw null;
        }
    }

    public final void g0(boolean z8) {
        if (!this.Y || z8) {
            a aVar = this.L;
            if (aVar == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar.f185l.C.setText(getString(2131886354));
            v vVar = r1.f4171a;
            new Thread(new e6.m(1, new l3(this, 2))).start();
        }
    }

    public final void g1(u0 u0Var) {
        n7.m mVar = v0.f4207a;
        ArrayList a9 = v0.a(this);
        int i9 = 2;
        if (a9.size() < 2) {
            Toast.makeText(this, "至少两个快链才能排序", 0).show();
            return;
        }
        ArrayList arrayList = new ArrayList(h6.j.p0(a9, 10));
        Iterator it = a9.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                j5.e.k0();
                throw null;
            }
            u0 u0Var2 = (u0) next;
            String str = u0Var2.f4199a == u0Var.f4199a ? "（当前）" : "";
            StringBuilder p8 = android.support.v4.media.c.p("第 ", i11, " 位 · ");
            p8.append(u0Var2.f4200b);
            p8.append(str);
            arrayList.add(p8.toString());
            i10 = i11;
        }
        f.j title = new f.j(this).setTitle("把「" + u0Var.f4200b + "」排到第几位？");
        title.a((CharSequence[]) arrayList.toArray(new String[0]), new r(i9, this, u0Var, a9));
        title.b("取消", null);
        title.e();
    }

    public final LinearLayout h0(ArrayList arrayList) {
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        e5.setPadding(V(10), V(6), V(10), V(2));
        int size = arrayList.size();
        ArrayList<List> arrayList2 = new ArrayList((size / 4) + (size % 4 == 0 ? 0 : 1));
        int i9 = 0;
        while (true) {
            if (!(i9 >= 0 && i9 < size)) {
                break;
            }
            int i10 = size - i9;
            int i11 = 4 > i10 ? i10 : 4;
            ArrayList arrayList3 = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList3.add(arrayList.get(i12 + i9));
            }
            arrayList2.add(arrayList3);
            i9 += 4;
        }
        for (List list : arrayList2) {
            LinearLayout e9 = android.support.v4.media.c.e(this, 0);
            for (int i13 = 0; i13 < 4; i13++) {
                FrameLayout frameLayout = new FrameLayout(this);
                if (i13 < list.size()) {
                    View view = (View) list.get(i13);
                    view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
                    frameLayout.addView(view);
                }
                e9.addView(frameLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
            }
            e5.addView(e9);
        }
        return e5;
    }

    public final void i0(boolean z8) {
        this.f2527q1 = z8;
        if (!z8 || this.S) {
            return;
        }
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        if (aVar.f175b.getVisibility() != 0 || this.f2531s1) {
            return;
        }
        if (!this.f2529r1) {
            this.f2529r1 = true;
            Toast.makeText(this, "该网站自带底部栏，底部导航已自动收起", 0).show();
        }
        N(0.0f);
    }

    public final void j0(boolean z8) {
        this.f2519m1 = z8;
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f192t.setVisibility(z8 ? 8 : 0);
        J0(z8);
        if (z8) {
            a aVar2 = this.L;
            if (aVar2 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar2.f174a.postDelayed(new v2(this, 5), 350L);
        }
        if (z8) {
            a aVar3 = this.L;
            if (aVar3 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar3.f175b.setVisibility(8);
            a aVar4 = this.L;
            if (aVar4 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar4.f176c.setVisibility(8);
            this.N0 = false;
            l1();
            e0();
        } else if (!this.S) {
            N(0.0f);
        } else if (!this.f2507g1) {
            S0(true);
        }
        a aVar5 = this.L;
        if (aVar5 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar5.r.setVisibility((z8 || this.S) ? 8 : 0);
        if (!z8 && !this.S) {
            a aVar6 = this.L;
            if (aVar6 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar6.r.post(new v2(this, 6));
        }
        Iterator it = this.T.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(z8 ? 8 : 0);
        }
        if (z8) {
            f0();
        }
    }

    public final void j1(e6.j0 j0Var) {
        j0 j0Var2 = this.O0;
        if (j0Var2 == null) {
            l1.p pVar = new l1.p(this);
            c7.d.F(!pVar.f7691w);
            pVar.f7691w = true;
            j0 j0Var3 = new j0(pVar);
            this.O0 = j0Var3;
            j0Var3.f7607m.a(new o4(this));
            j0Var2 = j0Var3;
        }
        String str = j0Var.f4091c;
        q0 q0Var = q0.f3611s;
        e1.d0 d0Var = new e1.d0();
        d0Var.f3415b = str == null ? null : Uri.parse(str);
        j0Var2.P(o0.o(d0Var.a()));
        j0Var2.c();
        j0Var2.k();
        if (!this.f2501d1) {
            this.f2501d1 = true;
            this.f2499c1.post(this.f2503e1);
        }
        a1(j0Var);
        int i9 = 0;
        if (this.R0.isEmpty()) {
            new Thread(new d6.w1(this, j0Var, i9)).start();
        }
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            this.f2512j0.c("android.permission.POST_NOTIFICATIONS");
        }
        Z().f4047l = false;
        Z().b(j0Var, true);
    }

    public final void k1(boolean z8) {
        LinkedHashSet<View> linkedHashSet = new LinkedHashSet();
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        View findViewWithTag = aVar.f195w.findViewWithTag("music_page_root");
        if (findViewWithTag != null) {
            linkedHashSet.add(findViewWithTag);
        }
        LinearLayout linearLayout = this.T0;
        if (linearLayout != null) {
            linkedHashSet.add(linearLayout);
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        View view = this.S0;
        boolean z9 = true;
        int i9 = 0;
        if (!(view != null && view.getVisibility() == 0)) {
            LinearLayout linearLayout2 = this.V0;
            if (!(linearLayout2 != null && linearLayout2.getVisibility() == 0)) {
                z9 = false;
            }
        }
        if (!z9) {
            i9 = V(8);
        } else if (z8) {
            i9 = V(84);
        }
        for (View view2 : linkedHashSet) {
            if (view2.getPaddingBottom() != i9) {
                view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), i9);
            }
        }
    }

    public final void l0(String str, String str2) {
        this.f2514k0.c(new Intent(this, (Class<?>) BookmarkActivity.class).putExtra("category", str).putExtra("title", a7.n.C1("收藏夹", str2)));
    }

    public final void l1() {
        boolean z8;
        if (this.N0) {
            a aVar = this.L;
            if (aVar == null) {
                t5.j.L0("binding");
                throw null;
            }
            if (aVar.f175b.getVisibility() != 8) {
                z8 = true;
                k1(z8);
            }
        }
        z8 = false;
        k1(z8);
    }

    public final void m0(String str, String str2, String str3) {
        p0(this, new Site(str, str2, str3, (String) null, "ext", 0, false, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, 16296, (t6.e) null));
    }

    public final void m1() {
        String str = null;
        if (!this.S) {
            m mVar = this.N;
            if (mVar == null) {
                t5.j.L0("webHost");
                throw null;
            }
            Site site = mVar.f4730m;
            if (site != null) {
                str = site.getId();
            }
        }
        for (b3 b3Var : this.Q) {
            boolean f9 = t5.j.f(b3Var.f2760e.getId(), str);
            View view = b3Var.f2756a;
            view.setSelected(f9);
            b3Var.f2759d.setSelected(false);
            int i9 = f9 ? -12208229 : -2959655;
            b3Var.f2757b.setColorFilter(i9);
            TextView textView = b3Var.f2758c;
            textView.setTextColor(i9);
            textView.setTypeface(textView.getTypeface(), f9 ? 1 : 0);
            Site site2 = b3Var.f2760e;
            if (f9 && !t5.j.f(site2.getId(), this.f2511i1) && view.getWidth() > 0) {
                view.animate().scaleX(1.07f).scaleY(1.07f).setDuration(90L).withEndAction(new z5.a(2, b3Var)).start();
            }
            if (f9) {
                this.f2511i1 = site2.getId();
            }
        }
    }

    public final void n0(String str) {
        if (a7.n.t1(str)) {
            return;
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this, "未找到可处理该链接的应用", 0).show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1() {
        boolean z8;
        int i9;
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        View view = aVar.f176c;
        t5.j.q(view, "bottomScrim");
        if (this.f2504f0 && this.S) {
            a aVar2 = this.L;
            if (aVar2 == null) {
                t5.j.L0("binding");
                throw null;
            }
            if (aVar2.f175b.getVisibility() == 0 && !this.f2519m1) {
                z8 = true;
                i9 = z8 ? 0 : 8;
                if (view.getVisibility() == i9) {
                    view.setVisibility(i9);
                    return;
                }
                return;
            }
        }
        z8 = false;
        if (z8) {
        }
        if (view.getVisibility() == i9) {
        }
    }

    public final void o0() {
        x0();
        g0(false);
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f186m.setVisibility(8);
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar2.f187n.setVisibility(8);
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar3.f185l.f224a;
        t5.j.q(frameLayout, "getRoot(...)");
        frameLayout.setVisibility(0);
        frameLayout.animate().translationX(0.0f).setDuration(240L).setInterpolator(new DecelerateInterpolator()).start();
        a aVar4 = this.L;
        if (aVar4 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar4.f198z.setVisibility(0);
        a aVar5 = this.L;
        if (aVar5 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar5.f198z.setAlpha(0.0f);
        a aVar6 = this.L;
        if (aVar6 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar6.f198z.animate().alpha(1.0f).setDuration(240L).start();
        a aVar7 = this.L;
        if (aVar7 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar7.f184k.setVisibility(0);
        a aVar8 = this.L;
        if (aVar8 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar8.f184k.animate().alpha(0.85f).setDuration(240L).start();
        a aVar9 = this.L;
        if (aVar9 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar9.f184k.post(new v2(this, 7));
    }

    public final void o1() {
        int size;
        synchronized (z0.f4241a) {
            size = z0.f4242b.size();
        }
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f189p.setVisibility((size <= 0 || this.S) ? 8 : 0);
        a aVar2 = this.L;
        if (aVar2 != null) {
            aVar2.f189p.setText(size > 99 ? "99+" : String.valueOf(size));
        } else {
            t5.j.L0("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object S;
        View.OnTouchListener onTouchListener;
        setTheme(2131952206);
        super.onCreate(bundle);
        int i9 = 0;
        View inflate = getLayoutInflater().inflate(2131558428, (ViewGroup) null, false);
        int i10 = 2131361887;
        LinearLayout linearLayout = (LinearLayout) t5.j.P(inflate, 2131361887);
        if (linearLayout != null) {
            i10 = 2131361888;
            View P = t5.j.P(inflate, 2131361888);
            if (P != null) {
                i10 = 2131361896;
                if (((MaterialButton) t5.j.P(inflate, 2131361896)) != null) {
                    i10 = 2131361903;
                    if (((TextView) t5.j.P(inflate, 2131361903)) != null) {
                        i10 = 2131361911;
                        TextView textView = (TextView) t5.j.P(inflate, 2131361911);
                        if (textView != null) {
                            i10 = 2131361917;
                            TextView textView2 = (TextView) t5.j.P(inflate, 2131361917);
                            if (textView2 != null) {
                                i10 = 2131361919;
                                if (((TextView) t5.j.P(inflate, 2131361919)) != null) {
                                    i10 = 2131361925;
                                    ImageButton imageButton = (ImageButton) t5.j.P(inflate, 2131361925);
                                    if (imageButton != null) {
                                        i10 = 2131361937;
                                        TextView textView3 = (TextView) t5.j.P(inflate, 2131361937);
                                        if (textView3 != null) {
                                            i10 = 2131361938;
                                            TextView textView4 = (TextView) t5.j.P(inflate, 2131361938);
                                            if (textView4 != null) {
                                                i10 = 2131361939;
                                                LinearLayout linearLayout2 = (LinearLayout) t5.j.P(inflate, 2131361939);
                                                if (linearLayout2 != null) {
                                                    i10 = 2131361941;
                                                    if (((MaterialButton) t5.j.P(inflate, 2131361941)) != null) {
                                                        i10 = 2131361988;
                                                        LinearLayout linearLayout3 = (LinearLayout) t5.j.P(inflate, 2131361988);
                                                        if (linearLayout3 != null) {
                                                            i10 = 2131362027;
                                                            FrameLayout frameLayout = (FrameLayout) t5.j.P(inflate, 2131362027);
                                                            if (frameLayout != null) {
                                                                i10 = 2131362028;
                                                                View P2 = t5.j.P(inflate, 2131362028);
                                                                if (P2 != null) {
                                                                    int i11 = 2131361893;
                                                                    ImageButton imageButton2 = (ImageButton) t5.j.P(P2, 2131361893);
                                                                    if (imageButton2 != null) {
                                                                        i11 = 2131361897;
                                                                        ImageButton imageButton3 = (ImageButton) t5.j.P(P2, 2131361897);
                                                                        if (imageButton3 != null) {
                                                                            i11 = 2131361906;
                                                                            LinearLayout linearLayout4 = (LinearLayout) t5.j.P(P2, 2131361906);
                                                                            if (linearLayout4 != null) {
                                                                                i11 = 2131361907;
                                                                                ImageButton imageButton4 = (ImageButton) t5.j.P(P2, 2131361907);
                                                                                if (imageButton4 != null) {
                                                                                    i11 = 2131361908;
                                                                                    LinearLayout linearLayout5 = (LinearLayout) t5.j.P(P2, 2131361908);
                                                                                    if (linearLayout5 != null) {
                                                                                        i11 = 2131361916;
                                                                                        ImageButton imageButton5 = (ImageButton) t5.j.P(P2, 2131361916);
                                                                                        if (imageButton5 != null) {
                                                                                            i11 = 2131361918;
                                                                                            LinearLayout linearLayout6 = (LinearLayout) t5.j.P(P2, 2131361918);
                                                                                            if (linearLayout6 != null) {
                                                                                                i11 = 2131361931;
                                                                                                LinearLayout linearLayout7 = (LinearLayout) t5.j.P(P2, 2131361931);
                                                                                                if (linearLayout7 != null) {
                                                                                                    i11 = 2131361932;
                                                                                                    LinearLayout linearLayout8 = (LinearLayout) t5.j.P(P2, 2131361932);
                                                                                                    if (linearLayout8 != null) {
                                                                                                        i11 = 2131361945;
                                                                                                        LinearLayout linearLayout9 = (LinearLayout) t5.j.P(P2, 2131361945);
                                                                                                        if (linearLayout9 != null) {
                                                                                                            i11 = 2131361946;
                                                                                                            LinearLayout linearLayout10 = (LinearLayout) t5.j.P(P2, 2131361946);
                                                                                                            if (linearLayout10 != null) {
                                                                                                                i11 = 2131361947;
                                                                                                                LinearLayout linearLayout11 = (LinearLayout) t5.j.P(P2, 2131361947);
                                                                                                                if (linearLayout11 != null) {
                                                                                                                    i11 = 2131361951;
                                                                                                                    LinearLayout linearLayout12 = (LinearLayout) t5.j.P(P2, 2131361951);
                                                                                                                    if (linearLayout12 != null) {
                                                                                                                        i11 = 2131361952;
                                                                                                                        ImageButton imageButton6 = (ImageButton) t5.j.P(P2, 2131361952);
                                                                                                                        if (imageButton6 != null) {
                                                                                                                            i11 = 2131361957;
                                                                                                                            LinearLayout linearLayout13 = (LinearLayout) t5.j.P(P2, 2131361957);
                                                                                                                            if (linearLayout13 != null) {
                                                                                                                                FrameLayout frameLayout2 = (FrameLayout) P2;
                                                                                                                                i11 = 2131362144;
                                                                                                                                ImageView imageView = (ImageView) t5.j.P(P2, 2131362144);
                                                                                                                                if (imageView != null) {
                                                                                                                                    if (((FrameLayout) t5.j.P(P2, 2131362145)) != null) {
                                                                                                                                        i11 = 2131362169;
                                                                                                                                        ImageView imageView2 = (ImageView) t5.j.P(P2, 2131362169);
                                                                                                                                        if (imageView2 != null) {
                                                                                                                                            i11 = 2131362336;
                                                                                                                                            RecyclerView recyclerView = (RecyclerView) t5.j.P(P2, 2131362336);
                                                                                                                                            if (recyclerView != null) {
                                                                                                                                                i11 = 2131362337;
                                                                                                                                                RecyclerView recyclerView2 = (RecyclerView) t5.j.P(P2, 2131362337);
                                                                                                                                                if (recyclerView2 != null) {
                                                                                                                                                    i11 = 2131362475;
                                                                                                                                                    TextView textView5 = (TextView) t5.j.P(P2, 2131362475);
                                                                                                                                                    if (textView5 != null) {
                                                                                                                                                        i11 = 2131362476;
                                                                                                                                                        TextView textView6 = (TextView) t5.j.P(P2, 2131362476);
                                                                                                                                                        if (textView6 != null) {
                                                                                                                                                            i11 = 2131362477;
                                                                                                                                                            TextView textView7 = (TextView) t5.j.P(P2, 2131362477);
                                                                                                                                                            if (textView7 != null) {
                                                                                                                                                                i11 = 2131362478;
                                                                                                                                                                TextView textView8 = (TextView) t5.j.P(P2, 2131362478);
                                                                                                                                                                if (textView8 != null) {
                                                                                                                                                                    i11 = 2131362479;
                                                                                                                                                                    TextView textView9 = (TextView) t5.j.P(P2, 2131362479);
                                                                                                                                                                    if (textView9 != null) {
                                                                                                                                                                        i11 = 2131362483;
                                                                                                                                                                        TextView textView10 = (TextView) t5.j.P(P2, 2131362483);
                                                                                                                                                                        if (textView10 != null) {
                                                                                                                                                                            i11 = 2131362501;
                                                                                                                                                                            TextView textView11 = (TextView) t5.j.P(P2, 2131362501);
                                                                                                                                                                            if (textView11 != null) {
                                                                                                                                                                                i11 = 2131362505;
                                                                                                                                                                                TextView textView12 = (TextView) t5.j.P(P2, 2131362505);
                                                                                                                                                                                if (textView12 != null) {
                                                                                                                                                                                    i11 = 2131362508;
                                                                                                                                                                                    TextView textView13 = (TextView) t5.j.P(P2, 2131362508);
                                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                                        a6.c cVar = new a6.c(frameLayout2, imageButton2, imageButton3, linearLayout4, imageButton4, linearLayout5, imageButton5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, linearLayout12, imageButton6, linearLayout13, imageView, imageView2, recyclerView, recyclerView2, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13);
                                                                                                                                                                                        int i12 = 2131362036;
                                                                                                                                                                                        FrameLayout frameLayout3 = (FrameLayout) t5.j.P(inflate, 2131362036);
                                                                                                                                                                                        if (frameLayout3 != null) {
                                                                                                                                                                                            i12 = 2131362037;
                                                                                                                                                                                            FrameLayout frameLayout4 = (FrameLayout) t5.j.P(inflate, 2131362037);
                                                                                                                                                                                            if (frameLayout4 != null) {
                                                                                                                                                                                                i12 = 2131362047;
                                                                                                                                                                                                LinearLayout linearLayout14 = (LinearLayout) t5.j.P(inflate, 2131362047);
                                                                                                                                                                                                if (linearLayout14 != null) {
                                                                                                                                                                                                    i12 = 2131362108;
                                                                                                                                                                                                    TextView textView14 = (TextView) t5.j.P(inflate, 2131362108);
                                                                                                                                                                                                    if (textView14 != null) {
                                                                                                                                                                                                        i12 = 2131362109;
                                                                                                                                                                                                        FrameLayout frameLayout5 = (FrameLayout) t5.j.P(inflate, 2131362109);
                                                                                                                                                                                                        if (frameLayout5 != null) {
                                                                                                                                                                                                            i12 = 2131362110;
                                                                                                                                                                                                            FrameLayout frameLayout6 = (FrameLayout) t5.j.P(inflate, 2131362110);
                                                                                                                                                                                                            if (frameLayout6 != null) {
                                                                                                                                                                                                                i12 = 2131362111;
                                                                                                                                                                                                                if (((ImageView) t5.j.P(inflate, 2131362111)) != null) {
                                                                                                                                                                                                                    i12 = 2131362131;
                                                                                                                                                                                                                    FrameLayout frameLayout7 = (FrameLayout) t5.j.P(inflate, 2131362131);
                                                                                                                                                                                                                    if (frameLayout7 != null) {
                                                                                                                                                                                                                        i12 = 2131362142;
                                                                                                                                                                                                                        LinearLayout linearLayout15 = (LinearLayout) t5.j.P(inflate, 2131362142);
                                                                                                                                                                                                                        if (linearLayout15 != null) {
                                                                                                                                                                                                                            i12 = 2131362260;
                                                                                                                                                                                                                            FrameLayout frameLayout8 = (FrameLayout) t5.j.P(inflate, 2131362260);
                                                                                                                                                                                                                            if (frameLayout8 != null) {
                                                                                                                                                                                                                                i12 = 2131362261;
                                                                                                                                                                                                                                NavSwipeFrame navSwipeFrame = (NavSwipeFrame) t5.j.P(inflate, 2131362261);
                                                                                                                                                                                                                                if (navSwipeFrame != null) {
                                                                                                                                                                                                                                    i12 = 2131362302;
                                                                                                                                                                                                                                    ViewPager2 viewPager2 = (ViewPager2) t5.j.P(inflate, 2131362302);
                                                                                                                                                                                                                                    if (viewPager2 != null) {
                                                                                                                                                                                                                                        i12 = 2131362320;
                                                                                                                                                                                                                                        ProgressBar progressBar = (ProgressBar) t5.j.P(inflate, 2131362320);
                                                                                                                                                                                                                                        if (progressBar != null) {
                                                                                                                                                                                                                                            FrameLayout frameLayout9 = (FrameLayout) inflate;
                                                                                                                                                                                                                                            i12 = 2131362344;
                                                                                                                                                                                                                                            View P3 = t5.j.P(inflate, 2131362344);
                                                                                                                                                                                                                                            if (P3 != null) {
                                                                                                                                                                                                                                                i12 = 2131362384;
                                                                                                                                                                                                                                                FrameLayout frameLayout10 = (FrameLayout) t5.j.P(inflate, 2131362384);
                                                                                                                                                                                                                                                if (frameLayout10 != null) {
                                                                                                                                                                                                                                                    i12 = 2131362411;
                                                                                                                                                                                                                                                    SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) t5.j.P(inflate, 2131362411);
                                                                                                                                                                                                                                                    if (swipeRefreshLayout != null) {
                                                                                                                                                                                                                                                        i12 = 2131362413;
                                                                                                                                                                                                                                                        TabLayout tabLayout = (TabLayout) t5.j.P(inflate, 2131362413);
                                                                                                                                                                                                                                                        if (tabLayout != null) {
                                                                                                                                                                                                                                                            i12 = 2131362457;
                                                                                                                                                                                                                                                            LinearLayout linearLayout16 = (LinearLayout) t5.j.P(inflate, 2131362457);
                                                                                                                                                                                                                                                            if (linearLayout16 != null) {
                                                                                                                                                                                                                                                                i12 = 2131362481;
                                                                                                                                                                                                                                                                TextView textView15 = (TextView) t5.j.P(inflate, 2131362481);
                                                                                                                                                                                                                                                                if (textView15 != null) {
                                                                                                                                                                                                                                                                    i12 = 2131362482;
                                                                                                                                                                                                                                                                    TextView textView16 = (TextView) t5.j.P(inflate, 2131362482);
                                                                                                                                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                                                                                                                                        i12 = 2131362493;
                                                                                                                                                                                                                                                                        TextView textView17 = (TextView) t5.j.P(inflate, 2131362493);
                                                                                                                                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                                                                                                                                            i12 = 2131362524;
                                                                                                                                                                                                                                                                            WebView webView = (WebView) t5.j.P(inflate, 2131362524);
                                                                                                                                                                                                                                                                            if (webView != null) {
                                                                                                                                                                                                                                                                                this.L = new a(frameLayout9, linearLayout, P, textView, textView2, imageButton, textView3, textView4, linearLayout2, linearLayout3, frameLayout, cVar, frameLayout3, frameLayout4, linearLayout14, textView14, frameLayout5, frameLayout6, frameLayout7, linearLayout15, frameLayout8, navSwipeFrame, viewPager2, progressBar, frameLayout9, P3, frameLayout10, swipeRefreshLayout, tabLayout, linearLayout16, textView15, textView16, textView17, webView);
                                                                                                                                                                                                                                                                                a aVar = this.L;
                                                                                                                                                                                                                                                                                if (aVar == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                setContentView(aVar.f174a);
                                                                                                                                                                                                                                                                                this.M = SiteRepository.Companion.get(this);
                                                                                                                                                                                                                                                                                int i13 = getResources().getDisplayMetrics().widthPixels;
                                                                                                                                                                                                                                                                                int i14 = (int) (360 * getResources().getDisplayMetrics().density);
                                                                                                                                                                                                                                                                                a aVar2 = this.L;
                                                                                                                                                                                                                                                                                if (aVar2 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                ViewGroup.LayoutParams layoutParams = aVar2.f185l.f224a.getLayoutParams();
                                                                                                                                                                                                                                                                                layoutParams.width = Math.min(i14, (int) (i13 * 0.86f));
                                                                                                                                                                                                                                                                                a aVar3 = this.L;
                                                                                                                                                                                                                                                                                if (aVar3 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar3.f185l.f224a.setLayoutParams(layoutParams);
                                                                                                                                                                                                                                                                                a aVar4 = this.L;
                                                                                                                                                                                                                                                                                if (aVar4 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar4.f185l.f224a.setTranslationX(-layoutParams.width);
                                                                                                                                                                                                                                                                                a aVar5 = this.L;
                                                                                                                                                                                                                                                                                if (aVar5 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                WebView webView2 = aVar5.H;
                                                                                                                                                                                                                                                                                t5.j.q(webView2, "webView");
                                                                                                                                                                                                                                                                                a aVar6 = this.L;
                                                                                                                                                                                                                                                                                if (aVar6 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                SwipeRefreshLayout swipeRefreshLayout2 = aVar6.B;
                                                                                                                                                                                                                                                                                t5.j.q(swipeRefreshLayout2, "swipe");
                                                                                                                                                                                                                                                                                a aVar7 = this.L;
                                                                                                                                                                                                                                                                                if (aVar7 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                ProgressBar progressBar2 = aVar7.f196x;
                                                                                                                                                                                                                                                                                t5.j.q(progressBar2, "progress");
                                                                                                                                                                                                                                                                                a aVar8 = this.L;
                                                                                                                                                                                                                                                                                if (aVar8 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                LinearLayout linearLayout17 = aVar8.f188o;
                                                                                                                                                                                                                                                                                t5.j.q(linearLayout17, "errorView");
                                                                                                                                                                                                                                                                                a aVar9 = this.L;
                                                                                                                                                                                                                                                                                if (aVar9 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                TextView textView18 = aVar9.F;
                                                                                                                                                                                                                                                                                t5.j.q(textView18, "tvErrorTitle");
                                                                                                                                                                                                                                                                                a aVar10 = this.L;
                                                                                                                                                                                                                                                                                if (aVar10 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                TextView textView19 = aVar10.E;
                                                                                                                                                                                                                                                                                t5.j.q(textView19, "tvErrorDesc");
                                                                                                                                                                                                                                                                                a aVar11 = this.L;
                                                                                                                                                                                                                                                                                if (aVar11 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                FrameLayout frameLayout11 = aVar11.f191s;
                                                                                                                                                                                                                                                                                t5.j.q(frameLayout11, "fullscreenContainer");
                                                                                                                                                                                                                                                                                m mVar = new m(this, webView2, swipeRefreshLayout2, progressBar2, linearLayout17, textView18, textView19, frameLayout11, this);
                                                                                                                                                                                                                                                                                this.N = mVar;
                                                                                                                                                                                                                                                                                mVar.r = this.f2496b0;
                                                                                                                                                                                                                                                                                a aVar12 = this.L;
                                                                                                                                                                                                                                                                                if (aVar12 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar12.B.setEnabled(false);
                                                                                                                                                                                                                                                                                if (this.f2506g0 == null) {
                                                                                                                                                                                                                                                                                    this.f2506g0 = new w1(this, new y3(this, 13), new y3(this, 14));
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                                                                                                                                                                                                    this.f2512j0.c("android.permission.POST_NOTIFICATIONS");
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                int i15 = 2;
                                                                                                                                                                                                                                                                                this.f2510i0.postDelayed(new v2(this, i15), 4000L);
                                                                                                                                                                                                                                                                                a aVar13 = this.L;
                                                                                                                                                                                                                                                                                if (aVar13 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar13.f179f.setOnClickListener(new w2(this, i9));
                                                                                                                                                                                                                                                                                a aVar14 = this.L;
                                                                                                                                                                                                                                                                                if (aVar14 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar14.f177d.setOnClickListener(new w2(this, 1));
                                                                                                                                                                                                                                                                                a aVar15 = this.L;
                                                                                                                                                                                                                                                                                if (aVar15 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar15.f182i.setOnClickListener(new w2(this, i15));
                                                                                                                                                                                                                                                                                a aVar16 = this.L;
                                                                                                                                                                                                                                                                                if (aVar16 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar16.f178e.setOnClickListener(new w2(this, 3));
                                                                                                                                                                                                                                                                                a aVar17 = this.L;
                                                                                                                                                                                                                                                                                if (aVar17 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar17.f181h.setOnClickListener(new w2(this, 4));
                                                                                                                                                                                                                                                                                a aVar18 = this.L;
                                                                                                                                                                                                                                                                                if (aVar18 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar18.f180g.setOnClickListener(new w2(this, 5));
                                                                                                                                                                                                                                                                                a aVar19 = this.L;
                                                                                                                                                                                                                                                                                if (aVar19 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                int i16 = 8;
                                                                                                                                                                                                                                                                                aVar19.D.setVisibility(8);
                                                                                                                                                                                                                                                                                a aVar20 = this.L;
                                                                                                                                                                                                                                                                                if (aVar20 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar20.D.setOnClickListener(null);
                                                                                                                                                                                                                                                                                a aVar21 = this.L;
                                                                                                                                                                                                                                                                                if (aVar21 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar21.G.setSelected(true);
                                                                                                                                                                                                                                                                                a aVar22 = this.L;
                                                                                                                                                                                                                                                                                if (aVar22 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar22.G.setText(getString(2131886322));
                                                                                                                                                                                                                                                                                a aVar23 = this.L;
                                                                                                                                                                                                                                                                                if (aVar23 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                FrameLayout frameLayout12 = aVar23.r;
                                                                                                                                                                                                                                                                                t5.j.q(frameLayout12, "fabHome");
                                                                                                                                                                                                                                                                                final int scaledTouchSlop = ViewConfiguration.get(this).getScaledTouchSlop();
                                                                                                                                                                                                                                                                                final Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                                                                                                                                                final t6.l lVar = new t6.l();
                                                                                                                                                                                                                                                                                final t6.l lVar2 = new t6.l();
                                                                                                                                                                                                                                                                                final t6.l lVar3 = new t6.l();
                                                                                                                                                                                                                                                                                final t6.l lVar4 = new t6.l();
                                                                                                                                                                                                                                                                                final t6.k kVar = new t6.k();
                                                                                                                                                                                                                                                                                final t6.k kVar2 = new t6.k();
                                                                                                                                                                                                                                                                                final t6.n nVar = new t6.n();
                                                                                                                                                                                                                                                                                frameLayout12.setOnLongClickListener(new d6.v0(this, i15));
                                                                                                                                                                                                                                                                                frameLayout12.setOnTouchListener(new View.OnTouchListener() { // from class: d6.l1
                                                                                                                                                                                                                                                                                    @Override // android.view.View.OnTouchListener
                                                                                                                                                                                                                                                                                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                                                                                                                                                                                                                                                                                        int i17;
                                                                                                                                                                                                                                                                                        int i18;
                                                                                                                                                                                                                                                                                        int size;
                                                                                                                                                                                                                                                                                        z2 z2Var = MainActivity.Companion;
                                                                                                                                                                                                                                                                                        t6.l lVar5 = t6.l.this;
                                                                                                                                                                                                                                                                                        t5.j.r(lVar5, "$downX");
                                                                                                                                                                                                                                                                                        t6.l lVar6 = lVar2;
                                                                                                                                                                                                                                                                                        t5.j.r(lVar6, "$downY");
                                                                                                                                                                                                                                                                                        t6.l lVar7 = lVar3;
                                                                                                                                                                                                                                                                                        t5.j.r(lVar7, "$startTx");
                                                                                                                                                                                                                                                                                        t6.l lVar8 = lVar4;
                                                                                                                                                                                                                                                                                        t5.j.r(lVar8, "$startTy");
                                                                                                                                                                                                                                                                                        t6.k kVar3 = kVar;
                                                                                                                                                                                                                                                                                        t5.j.r(kVar3, "$dragging");
                                                                                                                                                                                                                                                                                        t6.k kVar4 = kVar2;
                                                                                                                                                                                                                                                                                        t5.j.r(kVar4, "$longFired");
                                                                                                                                                                                                                                                                                        t6.n nVar2 = nVar;
                                                                                                                                                                                                                                                                                        t5.j.r(nVar2, "$longPress");
                                                                                                                                                                                                                                                                                        Handler handler2 = handler;
                                                                                                                                                                                                                                                                                        t5.j.r(handler2, "$handler");
                                                                                                                                                                                                                                                                                        MainActivity mainActivity = this;
                                                                                                                                                                                                                                                                                        t5.j.r(mainActivity, "this$0");
                                                                                                                                                                                                                                                                                        int actionMasked = motionEvent.getActionMasked();
                                                                                                                                                                                                                                                                                        if (actionMasked == 0) {
                                                                                                                                                                                                                                                                                            lVar5.f10778b = motionEvent.getRawX();
                                                                                                                                                                                                                                                                                            lVar6.f10778b = motionEvent.getRawY();
                                                                                                                                                                                                                                                                                            lVar7.f10778b = view.getTranslationX();
                                                                                                                                                                                                                                                                                            lVar8.f10778b = view.getTranslationY();
                                                                                                                                                                                                                                                                                            kVar3.f10777b = false;
                                                                                                                                                                                                                                                                                            kVar4.f10777b = false;
                                                                                                                                                                                                                                                                                            f4.i0 i0Var = new f4.i0(kVar4, 9, view);
                                                                                                                                                                                                                                                                                            nVar2.f10780b = i0Var;
                                                                                                                                                                                                                                                                                            handler2.postDelayed(i0Var, 480L);
                                                                                                                                                                                                                                                                                            return true;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        if (actionMasked != 1) {
                                                                                                                                                                                                                                                                                            if (actionMasked == 2) {
                                                                                                                                                                                                                                                                                                float rawX = motionEvent.getRawX() - lVar5.f10778b;
                                                                                                                                                                                                                                                                                                float rawY = motionEvent.getRawY() - lVar6.f10778b;
                                                                                                                                                                                                                                                                                                if (!kVar3.f10777b) {
                                                                                                                                                                                                                                                                                                    float abs = Math.abs(rawX);
                                                                                                                                                                                                                                                                                                    float f9 = scaledTouchSlop;
                                                                                                                                                                                                                                                                                                    if (abs > f9 || Math.abs(rawY) > f9) {
                                                                                                                                                                                                                                                                                                        kVar3.f10777b = true;
                                                                                                                                                                                                                                                                                                        Runnable runnable = (Runnable) nVar2.f10780b;
                                                                                                                                                                                                                                                                                                        if (runnable != null) {
                                                                                                                                                                                                                                                                                                            handler2.removeCallbacks(runnable);
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                if (!kVar3.f10777b) {
                                                                                                                                                                                                                                                                                                    return true;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                view.setTranslationX(j5.e.h(lVar7.f10778b + rawX, mainActivity.f2526q0, mainActivity.f2528r0));
                                                                                                                                                                                                                                                                                                view.setTranslationY(j5.e.h(lVar8.f10778b + rawY, mainActivity.f2530s0, mainActivity.f2532t0));
                                                                                                                                                                                                                                                                                                return true;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            if (actionMasked != 3) {
                                                                                                                                                                                                                                                                                                return true;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        Runnable runnable2 = (Runnable) nVar2.f10780b;
                                                                                                                                                                                                                                                                                        if (runnable2 != null) {
                                                                                                                                                                                                                                                                                            handler2.removeCallbacks(runnable2);
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        if (kVar3.f10777b) {
                                                                                                                                                                                                                                                                                            a6.a aVar24 = mainActivity.L;
                                                                                                                                                                                                                                                                                            if (aVar24 == null) {
                                                                                                                                                                                                                                                                                                t5.j.L0("binding");
                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            FrameLayout frameLayout13 = aVar24.r;
                                                                                                                                                                                                                                                                                            t5.j.q(frameLayout13, "fabHome");
                                                                                                                                                                                                                                                                                            float f10 = mainActivity.f2528r0;
                                                                                                                                                                                                                                                                                            float f11 = f10 - mainActivity.f2526q0;
                                                                                                                                                                                                                                                                                            float f12 = mainActivity.f2532t0 - mainActivity.f2530s0;
                                                                                                                                                                                                                                                                                            Prefs.INSTANCE.setFabOffset(mainActivity, f11 > 0.0f ? j5.e.h((f10 - frameLayout13.getTranslationX()) / f11, 0.0f, 1.0f) : 0.0f, f12 > 0.0f ? j5.e.h((mainActivity.f2532t0 - frameLayout13.getTranslationY()) / f12, 0.0f, 1.0f) : 0.0f);
                                                                                                                                                                                                                                                                                            return true;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        if (kVar4.f10777b || mainActivity.S) {
                                                                                                                                                                                                                                                                                            return true;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        f6.m mVar2 = mainActivity.N;
                                                                                                                                                                                                                                                                                        if (mVar2 == null) {
                                                                                                                                                                                                                                                                                            t5.j.L0("webHost");
                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        mVar2.f();
                                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                                            mVar2.f4719b.evaluateJavascript("if(window.__hySniff){try{window.__hySniff()}catch(e){}}", null);
                                                                                                                                                                                                                                                                                        } catch (Throwable th) {
                                                                                                                                                                                                                                                                                            v0.j.S(th);
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        LinearLayout e5 = android.support.v4.media.c.e(mainActivity, 1);
                                                                                                                                                                                                                                                                                        int i19 = 5;
                                                                                                                                                                                                                                                                                        GradientDrawable d9 = android.support.v4.media.c.d(e5, mainActivity.V(5), mainActivity.V(5), mainActivity.V(5), mainActivity.V(5));
                                                                                                                                                                                                                                                                                        d9.setCornerRadius(mainActivity.W(16.0f));
                                                                                                                                                                                                                                                                                        d9.setColor(-1);
                                                                                                                                                                                                                                                                                        d9.setStroke(mainActivity.V(1), 335544320);
                                                                                                                                                                                                                                                                                        e5.setBackground(d9);
                                                                                                                                                                                                                                                                                        e5.setElevation(mainActivity.V(3));
                                                                                                                                                                                                                                                                                        String R = mainActivity.R();
                                                                                                                                                                                                                                                                                        List list = mainActivity.f2535v0;
                                                                                                                                                                                                                                                                                        if ((list instanceof Collection) && list.isEmpty()) {
                                                                                                                                                                                                                                                                                            i17 = 0;
                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                            Iterator it = list.iterator();
                                                                                                                                                                                                                                                                                            int i20 = 0;
                                                                                                                                                                                                                                                                                            while (it.hasNext()) {
                                                                                                                                                                                                                                                                                                if (((e6.s1) it.next()).f4183f && (i20 = i20 + 1) < 0) {
                                                                                                                                                                                                                                                                                                    j5.e.j0();
                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            i17 = i20;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        List<e6.t1> list2 = e6.u1.f4204a;
                                                                                                                                                                                                                                                                                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                                                                                                                                                                                                                                                                                            i18 = 0;
                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                            int i21 = 0;
                                                                                                                                                                                                                                                                                            for (e6.t1 t1Var : list2) {
                                                                                                                                                                                                                                                                                                List list3 = e6.u1.f4204a;
                                                                                                                                                                                                                                                                                                if (e6.u1.g(mainActivity, t1Var.f4191a) && (i21 = i21 + 1) < 0) {
                                                                                                                                                                                                                                                                                                    j5.e.j0();
                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            i18 = i21;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        t6.m mVar3 = new t6.m();
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "🛡", "浮块拦截", mainActivity.f2535v0.isEmpty() ? "未发现" : i17 + "/" + mainActivity.f2535v0.size(), new f3(mainActivity, 4));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "🚫", "拦截全部浮块", "", new f3(mainActivity, i19));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "✅", "放行全部浮块", "", new f3(mainActivity, 6));
                                                                                                                                                                                                                                                                                        synchronized (e6.z0.f4241a) {
                                                                                                                                                                                                                                                                                            size = e6.z0.f4242b.size();
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "🎯", "资源嗅探", String.valueOf(size), new f3(mainActivity, 7));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "📖", "阅读模式", mainActivity.f2536w0 ? "开" : "关", new f3(mainActivity, 8));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "⚪", "本页规则 · 白/黑名单", a7.n.t1(R) ? "—" : a7.o.b2(18, R), new h3(mainActivity, R, 0));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "🧩", "脚本拦截清单", i18 + "/" + e6.u1.f4204a.size(), new f3(mainActivity, 9));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "🔄", "刷新网页", "", new f3(mainActivity, 10));
                                                                                                                                                                                                                                                                                        MainActivity.A(e5, mainActivity, mVar3, "🔗", "转到网址", "", new f3(mainActivity, 11));
                                                                                                                                                                                                                                                                                        e5.setBackground(null);
                                                                                                                                                                                                                                                                                        e5.setElevation(0.0f);
                                                                                                                                                                                                                                                                                        int V = mainActivity.V(232);
                                                                                                                                                                                                                                                                                        int V2 = mainActivity.V(8);
                                                                                                                                                                                                                                                                                        ScrollView scrollView = new ScrollView(mainActivity);
                                                                                                                                                                                                                                                                                        scrollView.setVerticalScrollBarEnabled(false);
                                                                                                                                                                                                                                                                                        scrollView.setOverScrollMode(2);
                                                                                                                                                                                                                                                                                        scrollView.setClipToOutline(true);
                                                                                                                                                                                                                                                                                        GradientDrawable gradientDrawable = new GradientDrawable();
                                                                                                                                                                                                                                                                                        gradientDrawable.setCornerRadius(mainActivity.W(16.0f));
                                                                                                                                                                                                                                                                                        gradientDrawable.setColor(-1);
                                                                                                                                                                                                                                                                                        gradientDrawable.setStroke(mainActivity.V(1), 335544320);
                                                                                                                                                                                                                                                                                        scrollView.setBackground(gradientDrawable);
                                                                                                                                                                                                                                                                                        scrollView.addView(e5, new FrameLayout.LayoutParams(V, -2));
                                                                                                                                                                                                                                                                                        FrameLayout frameLayout14 = new FrameLayout(mainActivity);
                                                                                                                                                                                                                                                                                        frameLayout14.setClipChildren(false);
                                                                                                                                                                                                                                                                                        frameLayout14.setClipToPadding(false);
                                                                                                                                                                                                                                                                                        frameLayout14.setPadding(V2, mainActivity.V(6), V2, mainActivity.V(10));
                                                                                                                                                                                                                                                                                        frameLayout14.addView(scrollView, new FrameLayout.LayoutParams(V, -2));
                                                                                                                                                                                                                                                                                        PopupWindow popupWindow = new PopupWindow((View) frameLayout14, -2, -2, true);
                                                                                                                                                                                                                                                                                        popupWindow.setOutsideTouchable(true);
                                                                                                                                                                                                                                                                                        popupWindow.setTouchable(true);
                                                                                                                                                                                                                                                                                        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                                                                                                                                                                                                                                                                                        popupWindow.setElevation(0.0f);
                                                                                                                                                                                                                                                                                        mainActivity.f2534u0 = popupWindow;
                                                                                                                                                                                                                                                                                        a6.a aVar25 = mainActivity.L;
                                                                                                                                                                                                                                                                                        if (aVar25 != null) {
                                                                                                                                                                                                                                                                                            aVar25.r.post(new i3.o3(mainActivity, e5, V, scrollView, popupWindow, V2));
                                                                                                                                                                                                                                                                                            return true;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        t5.j.L0("binding");
                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                });
                                                                                                                                                                                                                                                                                frameLayout12.post(new v2(this, i16));
                                                                                                                                                                                                                                                                                View findViewById = findViewById(2131362145);
                                                                                                                                                                                                                                                                                int i17 = 6;
                                                                                                                                                                                                                                                                                if (findViewById != null) {
                                                                                                                                                                                                                                                                                    findViewById.setOnClickListener(new w2(this, i17));
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                Prefs prefs = Prefs.INSTANCE;
                                                                                                                                                                                                                                                                                this.E0 = t5.j.f(prefs.get(this, "home_folded", "0"), "1");
                                                                                                                                                                                                                                                                                d6.q0 q0Var = s0.Companion;
                                                                                                                                                                                                                                                                                a aVar24 = this.L;
                                                                                                                                                                                                                                                                                if (aVar24 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                ViewPager2 viewPager22 = aVar24.f195w;
                                                                                                                                                                                                                                                                                t5.j.q(viewPager22, "pager");
                                                                                                                                                                                                                                                                                v3 v3Var = new v3(this, 1);
                                                                                                                                                                                                                                                                                q0Var.getClass();
                                                                                                                                                                                                                                                                                viewPager22.setAdapter(new s0(v3Var));
                                                                                                                                                                                                                                                                                viewPager22.setOffscreenPageLimit(5);
                                                                                                                                                                                                                                                                                a aVar25 = this.L;
                                                                                                                                                                                                                                                                                if (aVar25 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                int i18 = 0;
                                                                                                                                                                                                                                                                                aVar25.f195w.setUserInputEnabled(false);
                                                                                                                                                                                                                                                                                a aVar26 = this.L;
                                                                                                                                                                                                                                                                                if (aVar26 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                TabLayout tabLayout2 = aVar26.C;
                                                                                                                                                                                                                                                                                ViewPager2 viewPager23 = aVar26.f195w;
                                                                                                                                                                                                                                                                                p5.j jVar = new p5.j(tabLayout2, viewPager23, new u2(this, i18));
                                                                                                                                                                                                                                                                                if (jVar.f9688e) {
                                                                                                                                                                                                                                                                                    throw new IllegalStateException("TabLayoutMediator is already attached");
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                h0 adapter = viewPager23.getAdapter();
                                                                                                                                                                                                                                                                                jVar.f9687d = adapter;
                                                                                                                                                                                                                                                                                if (adapter == null) {
                                                                                                                                                                                                                                                                                    throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                jVar.f9688e = true;
                                                                                                                                                                                                                                                                                ((List) viewPager23.f1566i.f2683b).add(new p5.h(tabLayout2));
                                                                                                                                                                                                                                                                                p5.i iVar = new p5.i(viewPager23, true);
                                                                                                                                                                                                                                                                                ArrayList arrayList = tabLayout2.f2418d0;
                                                                                                                                                                                                                                                                                if (!arrayList.contains(iVar)) {
                                                                                                                                                                                                                                                                                    arrayList.add(iVar);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                jVar.f9687d.f8046a.registerObserver(new m3.z0(1, jVar));
                                                                                                                                                                                                                                                                                jVar.a();
                                                                                                                                                                                                                                                                                tabLayout2.h(viewPager23.getCurrentItem(), 0.0f, true, true, true);
                                                                                                                                                                                                                                                                                a aVar27 = this.L;
                                                                                                                                                                                                                                                                                if (aVar27 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar27.C.setVisibility(8);
                                                                                                                                                                                                                                                                                a aVar28 = this.L;
                                                                                                                                                                                                                                                                                if (aVar28 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                ((List) aVar28.f195w.f1566i.f2683b).add(new d4.b(2, this));
                                                                                                                                                                                                                                                                                X0(true);
                                                                                                                                                                                                                                                                                y0();
                                                                                                                                                                                                                                                                                if (bundle == null) {
                                                                                                                                                                                                                                                                                    SimpleDateFormat simpleDateFormat = h1.f4069a;
                                                                                                                                                                                                                                                                                    SharedPreferences.Editor edit = getSharedPreferences("usage_stats", 0).edit();
                                                                                                                                                                                                                                                                                    String format = h1.f4069a.format(new Date());
                                                                                                                                                                                                                                                                                    String string = getSharedPreferences("usage_stats", 0).getString("day", "");
                                                                                                                                                                                                                                                                                    t5.j.n(string);
                                                                                                                                                                                                                                                                                    if (!t5.j.f(format, string)) {
                                                                                                                                                                                                                                                                                        edit.putString("day", format);
                                                                                                                                                                                                                                                                                        edit.putInt("opens_today", 0);
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    edit.putInt("opens_today", getSharedPreferences("usage_stats", 0).getInt("opens_today", 0) + 1);
                                                                                                                                                                                                                                                                                    edit.putInt("opens_total", getSharedPreferences("usage_stats", 0).getInt("opens_total", 0) + 1);
                                                                                                                                                                                                                                                                                    edit.apply();
                                                                                                                                                                                                                                                                                    h1.a(this, a0()[0]);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (prefs.privacyAccepted(this)) {
                                                                                                                                                                                                                                                                                    boolean z8 = bundle == null;
                                                                                                                                                                                                                                                                                    if (d3.g.f2636d && !d3.g.f2637e) {
                                                                                                                                                                                                                                                                                        e6.x0.f4229b.execute(new z5.a(5, new p4(this, z8)));
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (bundle == null) {
                                                                                                                                                                                                                                                                                    a aVar29 = this.L;
                                                                                                                                                                                                                                                                                    if (aVar29 == null) {
                                                                                                                                                                                                                                                                                        t5.j.L0("binding");
                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    aVar29.A.postDelayed(new v2(this, 0), 2000L);
                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                    a aVar30 = this.L;
                                                                                                                                                                                                                                                                                    if (aVar30 == null) {
                                                                                                                                                                                                                                                                                        t5.j.L0("binding");
                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    aVar30.A.setVisibility(8);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                K0();
                                                                                                                                                                                                                                                                                a aVar31 = this.L;
                                                                                                                                                                                                                                                                                if (aVar31 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar31.f198z.setOnClickListener(new w2(this, 15));
                                                                                                                                                                                                                                                                                int i19 = 9;
                                                                                                                                                                                                                                                                                i0 i0Var = new i0(new l3(this, i16), new l3(this, i19), new y3(this, 5), new l3(this, 10), new l3(this, 11));
                                                                                                                                                                                                                                                                                a aVar32 = this.L;
                                                                                                                                                                                                                                                                                if (aVar32 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar32.f185l.f225b.setOnClickListener(new w2(this, 21));
                                                                                                                                                                                                                                                                                i0 i0Var2 = new i0(new l3(this, i17), new l3(this, 7), o3.f3110i, androidx.lifecycle.j0.f1387z, null);
                                                                                                                                                                                                                                                                                this.P = i0Var;
                                                                                                                                                                                                                                                                                this.O = i0Var2;
                                                                                                                                                                                                                                                                                a aVar33 = this.L;
                                                                                                                                                                                                                                                                                if (aVar33 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar33.f185l.f241s.setLayoutManager(new LinearLayoutManager(1));
                                                                                                                                                                                                                                                                                a aVar34 = this.L;
                                                                                                                                                                                                                                                                                if (aVar34 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar34.f185l.f241s.setAdapter(i0Var2);
                                                                                                                                                                                                                                                                                a aVar35 = this.L;
                                                                                                                                                                                                                                                                                if (aVar35 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar35.f185l.f242t.setLayoutManager(new LinearLayoutManager(1));
                                                                                                                                                                                                                                                                                a aVar36 = this.L;
                                                                                                                                                                                                                                                                                if (aVar36 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar36.f185l.f242t.setAdapter(i0Var);
                                                                                                                                                                                                                                                                                a aVar37 = this.L;
                                                                                                                                                                                                                                                                                if (aVar37 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar37.f185l.r.setOnLongClickListener(new d6.v0(this, 0));
                                                                                                                                                                                                                                                                                a aVar38 = this.L;
                                                                                                                                                                                                                                                                                if (aVar38 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar38.f185l.f231h.setOnClickListener(new w2(this, 22));
                                                                                                                                                                                                                                                                                a aVar39 = this.L;
                                                                                                                                                                                                                                                                                if (aVar39 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar39.f185l.f237n.setOnClickListener(new w2(this, 23));
                                                                                                                                                                                                                                                                                a aVar40 = this.L;
                                                                                                                                                                                                                                                                                if (aVar40 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar40.f185l.f232i.setOnClickListener(new w2(this, 24));
                                                                                                                                                                                                                                                                                a aVar41 = this.L;
                                                                                                                                                                                                                                                                                if (aVar41 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar41.f185l.f239p.setOnClickListener(new w2(this, 25));
                                                                                                                                                                                                                                                                                a aVar42 = this.L;
                                                                                                                                                                                                                                                                                if (aVar42 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar42.f185l.f227d.setOnClickListener(new w2(this, 26));
                                                                                                                                                                                                                                                                                a aVar43 = this.L;
                                                                                                                                                                                                                                                                                if (aVar43 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar43.f185l.f228e.setOnClickListener(new w2(this, 27));
                                                                                                                                                                                                                                                                                a aVar44 = this.L;
                                                                                                                                                                                                                                                                                if (aVar44 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar44.f185l.f230g.setOnClickListener(new w2(this, 28));
                                                                                                                                                                                                                                                                                a aVar45 = this.L;
                                                                                                                                                                                                                                                                                if (aVar45 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar45.f185l.f238o.setOnClickListener(new w2(this, 16));
                                                                                                                                                                                                                                                                                a aVar46 = this.L;
                                                                                                                                                                                                                                                                                if (aVar46 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar46.f185l.f226c.setOnClickListener(new w2(this, 17));
                                                                                                                                                                                                                                                                                a aVar47 = this.L;
                                                                                                                                                                                                                                                                                if (aVar47 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar47.f185l.f233j.setOnClickListener(new w2(this, 18));
                                                                                                                                                                                                                                                                                a aVar48 = this.L;
                                                                                                                                                                                                                                                                                if (aVar48 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar48.f185l.f229f.setOnClickListener(new w2(this, 19));
                                                                                                                                                                                                                                                                                FrameLayout[] frameLayoutArr = new FrameLayout[2];
                                                                                                                                                                                                                                                                                a aVar49 = this.L;
                                                                                                                                                                                                                                                                                if (aVar49 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                frameLayoutArr[0] = aVar49.f186m;
                                                                                                                                                                                                                                                                                frameLayoutArr[1] = aVar49.f187n;
                                                                                                                                                                                                                                                                                List I = j5.e.I(frameLayoutArr);
                                                                                                                                                                                                                                                                                this.T = I;
                                                                                                                                                                                                                                                                                a aVar50 = this.L;
                                                                                                                                                                                                                                                                                if (aVar50 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                FrameLayout frameLayout13 = aVar50.f184k;
                                                                                                                                                                                                                                                                                t5.j.q(frameLayout13, "drawerCloseHandle");
                                                                                                                                                                                                                                                                                Iterator it = h6.m.E0(frameLayout13, I).iterator();
                                                                                                                                                                                                                                                                                while (it.hasNext()) {
                                                                                                                                                                                                                                                                                    final View view = (View) it.next();
                                                                                                                                                                                                                                                                                    view.setTag(a7.l.f1(Prefs.INSTANCE.get(this, b0(view), "")));
                                                                                                                                                                                                                                                                                    a aVar51 = this.L;
                                                                                                                                                                                                                                                                                    if (aVar51 == null) {
                                                                                                                                                                                                                                                                                        t5.j.L0("binding");
                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    if (view == aVar51.f184k) {
                                                                                                                                                                                                                                                                                        final y3 y3Var = new y3(this, 3);
                                                                                                                                                                                                                                                                                        final t6.l lVar5 = new t6.l();
                                                                                                                                                                                                                                                                                        final t6.l lVar6 = new t6.l();
                                                                                                                                                                                                                                                                                        final t6.k kVar3 = new t6.k();
                                                                                                                                                                                                                                                                                        onTouchListener = new View.OnTouchListener() { // from class: d6.v1
                                                                                                                                                                                                                                                                                            @Override // android.view.View.OnTouchListener
                                                                                                                                                                                                                                                                                            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                                                                                                                                                                                                                                                                                z2 z2Var = MainActivity.Companion;
                                                                                                                                                                                                                                                                                                t6.l lVar7 = t6.l.this;
                                                                                                                                                                                                                                                                                                t5.j.r(lVar7, "$downRawY");
                                                                                                                                                                                                                                                                                                t6.l lVar8 = lVar6;
                                                                                                                                                                                                                                                                                                t5.j.r(lVar8, "$startTransY");
                                                                                                                                                                                                                                                                                                t6.k kVar4 = kVar3;
                                                                                                                                                                                                                                                                                                t5.j.r(kVar4, "$dragging");
                                                                                                                                                                                                                                                                                                MainActivity mainActivity = this;
                                                                                                                                                                                                                                                                                                t5.j.r(mainActivity, "this$0");
                                                                                                                                                                                                                                                                                                View view3 = view;
                                                                                                                                                                                                                                                                                                t5.j.r(view3, "$handle");
                                                                                                                                                                                                                                                                                                s6.a aVar52 = y3Var;
                                                                                                                                                                                                                                                                                                t5.j.r(aVar52, "$onTap");
                                                                                                                                                                                                                                                                                                int actionMasked = motionEvent.getActionMasked();
                                                                                                                                                                                                                                                                                                if (actionMasked != 0) {
                                                                                                                                                                                                                                                                                                    if (actionMasked != 1) {
                                                                                                                                                                                                                                                                                                        if (actionMasked == 2) {
                                                                                                                                                                                                                                                                                                            float rawY = motionEvent.getRawY() - lVar7.f10778b;
                                                                                                                                                                                                                                                                                                            if (!kVar4.f10777b && Math.abs(rawY) > mainActivity.V(12)) {
                                                                                                                                                                                                                                                                                                                kVar4.f10777b = true;
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                            if (kVar4.f10777b) {
                                                                                                                                                                                                                                                                                                                float f9 = lVar8.f10778b + rawY;
                                                                                                                                                                                                                                                                                                                g6.f c02 = mainActivity.c0(view3);
                                                                                                                                                                                                                                                                                                                int intValue = ((Number) c02.f5260b).intValue();
                                                                                                                                                                                                                                                                                                                int intValue2 = ((Number) c02.f5261c).intValue();
                                                                                                                                                                                                                                                                                                                float top = view3.getTop();
                                                                                                                                                                                                                                                                                                                view2.setTranslationY(j5.e.h(f9 + top, intValue, intValue2) - top);
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                        } else if (actionMasked != 3) {
                                                                                                                                                                                                                                                                                                            return false;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    if (kVar4.f10777b) {
                                                                                                                                                                                                                                                                                                        g6.f c03 = mainActivity.c0(view3);
                                                                                                                                                                                                                                                                                                        int intValue3 = ((Number) c03.f5260b).intValue();
                                                                                                                                                                                                                                                                                                        int intValue4 = ((Number) c03.f5261c).intValue() - intValue3;
                                                                                                                                                                                                                                                                                                        if (intValue4 < 1) {
                                                                                                                                                                                                                                                                                                            intValue4 = 1;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        float h9 = j5.e.h(((view3.getTranslationY() + view3.getTop()) - intValue3) / intValue4, 0.0f, 1.0f);
                                                                                                                                                                                                                                                                                                        Prefs.INSTANCE.set(mainActivity, mainActivity.b0(view3), String.valueOf(h9));
                                                                                                                                                                                                                                                                                                        view3.setTag(Float.valueOf(h9));
                                                                                                                                                                                                                                                                                                    } else if (motionEvent.getActionMasked() == 1) {
                                                                                                                                                                                                                                                                                                        aVar52.b();
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                    lVar7.f10778b = motionEvent.getRawY();
                                                                                                                                                                                                                                                                                                    lVar8.f10778b = view2.getTranslationY();
                                                                                                                                                                                                                                                                                                    kVar4.f10777b = false;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                return true;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        };
                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                        final y3 y3Var2 = new y3(this, 4);
                                                                                                                                                                                                                                                                                        final t6.l lVar7 = new t6.l();
                                                                                                                                                                                                                                                                                        final t6.l lVar8 = new t6.l();
                                                                                                                                                                                                                                                                                        final t6.k kVar4 = new t6.k();
                                                                                                                                                                                                                                                                                        onTouchListener = new View.OnTouchListener() { // from class: d6.v1
                                                                                                                                                                                                                                                                                            @Override // android.view.View.OnTouchListener
                                                                                                                                                                                                                                                                                            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                                                                                                                                                                                                                                                                                z2 z2Var = MainActivity.Companion;
                                                                                                                                                                                                                                                                                                t6.l lVar72 = t6.l.this;
                                                                                                                                                                                                                                                                                                t5.j.r(lVar72, "$downRawY");
                                                                                                                                                                                                                                                                                                t6.l lVar82 = lVar8;
                                                                                                                                                                                                                                                                                                t5.j.r(lVar82, "$startTransY");
                                                                                                                                                                                                                                                                                                t6.k kVar42 = kVar4;
                                                                                                                                                                                                                                                                                                t5.j.r(kVar42, "$dragging");
                                                                                                                                                                                                                                                                                                MainActivity mainActivity = this;
                                                                                                                                                                                                                                                                                                t5.j.r(mainActivity, "this$0");
                                                                                                                                                                                                                                                                                                View view3 = view;
                                                                                                                                                                                                                                                                                                t5.j.r(view3, "$handle");
                                                                                                                                                                                                                                                                                                s6.a aVar52 = y3Var2;
                                                                                                                                                                                                                                                                                                t5.j.r(aVar52, "$onTap");
                                                                                                                                                                                                                                                                                                int actionMasked = motionEvent.getActionMasked();
                                                                                                                                                                                                                                                                                                if (actionMasked != 0) {
                                                                                                                                                                                                                                                                                                    if (actionMasked != 1) {
                                                                                                                                                                                                                                                                                                        if (actionMasked == 2) {
                                                                                                                                                                                                                                                                                                            float rawY = motionEvent.getRawY() - lVar72.f10778b;
                                                                                                                                                                                                                                                                                                            if (!kVar42.f10777b && Math.abs(rawY) > mainActivity.V(12)) {
                                                                                                                                                                                                                                                                                                                kVar42.f10777b = true;
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                            if (kVar42.f10777b) {
                                                                                                                                                                                                                                                                                                                float f9 = lVar82.f10778b + rawY;
                                                                                                                                                                                                                                                                                                                g6.f c02 = mainActivity.c0(view3);
                                                                                                                                                                                                                                                                                                                int intValue = ((Number) c02.f5260b).intValue();
                                                                                                                                                                                                                                                                                                                int intValue2 = ((Number) c02.f5261c).intValue();
                                                                                                                                                                                                                                                                                                                float top = view3.getTop();
                                                                                                                                                                                                                                                                                                                view2.setTranslationY(j5.e.h(f9 + top, intValue, intValue2) - top);
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                        } else if (actionMasked != 3) {
                                                                                                                                                                                                                                                                                                            return false;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    if (kVar42.f10777b) {
                                                                                                                                                                                                                                                                                                        g6.f c03 = mainActivity.c0(view3);
                                                                                                                                                                                                                                                                                                        int intValue3 = ((Number) c03.f5260b).intValue();
                                                                                                                                                                                                                                                                                                        int intValue4 = ((Number) c03.f5261c).intValue() - intValue3;
                                                                                                                                                                                                                                                                                                        if (intValue4 < 1) {
                                                                                                                                                                                                                                                                                                            intValue4 = 1;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        float h9 = j5.e.h(((view3.getTranslationY() + view3.getTop()) - intValue3) / intValue4, 0.0f, 1.0f);
                                                                                                                                                                                                                                                                                                        Prefs.INSTANCE.set(mainActivity, mainActivity.b0(view3), String.valueOf(h9));
                                                                                                                                                                                                                                                                                                        view3.setTag(Float.valueOf(h9));
                                                                                                                                                                                                                                                                                                    } else if (motionEvent.getActionMasked() == 1) {
                                                                                                                                                                                                                                                                                                        aVar52.b();
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                    lVar72.f10778b = motionEvent.getRawY();
                                                                                                                                                                                                                                                                                                    lVar82.f10778b = view2.getTranslationY();
                                                                                                                                                                                                                                                                                                    kVar42.f10777b = false;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                return true;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        };
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    view.setOnTouchListener(onTouchListener);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                int i20 = 4;
                                                                                                                                                                                                                                                                                a aVar52 = this.L;
                                                                                                                                                                                                                                                                                if (aVar52 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar52.f183j.post(new v2(this, i20));
                                                                                                                                                                                                                                                                                a aVar53 = this.L;
                                                                                                                                                                                                                                                                                if (aVar53 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar53.f190q.setVisibility(8);
                                                                                                                                                                                                                                                                                a aVar54 = this.L;
                                                                                                                                                                                                                                                                                if (aVar54 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                LinearLayout linearLayout18 = aVar54.f185l.f235l;
                                                                                                                                                                                                                                                                                t5.j.q(linearLayout18, "btnTabNav");
                                                                                                                                                                                                                                                                                String str = "https://dyszy.lanzn.com/s/hysyy";
                                                                                                                                                                                                                                                                                linearLayout18.setOnClickListener(new u(this, "x_update", "更新", str, 4));
                                                                                                                                                                                                                                                                                linearLayout18.setOnLongClickListener(new d6.m(this, i19, str));
                                                                                                                                                                                                                                                                                a aVar55 = this.L;
                                                                                                                                                                                                                                                                                if (aVar55 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                LinearLayout linearLayout19 = aVar55.f185l.f234k;
                                                                                                                                                                                                                                                                                t5.j.q(linearLayout19, "btnTabChannel");
                                                                                                                                                                                                                                                                                String str2 = "https://pub.vlinkx.cn/hyslt";
                                                                                                                                                                                                                                                                                linearLayout19.setOnClickListener(new u(this, "x_forum", "华缘论坛", str2, 4));
                                                                                                                                                                                                                                                                                linearLayout19.setOnLongClickListener(new d6.m(this, i19, str2));
                                                                                                                                                                                                                                                                                a aVar56 = this.L;
                                                                                                                                                                                                                                                                                if (aVar56 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                aVar56.f185l.f236m.setOnClickListener(new w2(this, 20));
                                                                                                                                                                                                                                                                                m3.v vVar = new m3.v(new a4(i0Var, this));
                                                                                                                                                                                                                                                                                a aVar57 = this.L;
                                                                                                                                                                                                                                                                                if (aVar57 == null) {
                                                                                                                                                                                                                                                                                    t5.j.L0("binding");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                RecyclerView recyclerView3 = aVar57.f185l.f242t;
                                                                                                                                                                                                                                                                                RecyclerView recyclerView4 = vVar.r;
                                                                                                                                                                                                                                                                                if (recyclerView4 != recyclerView3) {
                                                                                                                                                                                                                                                                                    m3.s sVar = vVar.A;
                                                                                                                                                                                                                                                                                    if (recyclerView4 != null) {
                                                                                                                                                                                                                                                                                        recyclerView4.b0(vVar);
                                                                                                                                                                                                                                                                                        RecyclerView recyclerView5 = vVar.r;
                                                                                                                                                                                                                                                                                        recyclerView5.F.remove(sVar);
                                                                                                                                                                                                                                                                                        if (recyclerView5.G == sVar) {
                                                                                                                                                                                                                                                                                            recyclerView5.G = null;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        ArrayList arrayList2 = vVar.r.R;
                                                                                                                                                                                                                                                                                        if (arrayList2 != null) {
                                                                                                                                                                                                                                                                                            arrayList2.remove(vVar);
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        ArrayList arrayList3 = vVar.f8235p;
                                                                                                                                                                                                                                                                                        for (int size = arrayList3.size() - 1; size >= 0; size--) {
                                                                                                                                                                                                                                                                                            t tVar = (t) arrayList3.get(0);
                                                                                                                                                                                                                                                                                            tVar.f8208g.cancel();
                                                                                                                                                                                                                                                                                            vVar.f8232m.a(vVar.r, tVar.f8206e);
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        arrayList3.clear();
                                                                                                                                                                                                                                                                                        vVar.f8241w = null;
                                                                                                                                                                                                                                                                                        vVar.f8242x = -1;
                                                                                                                                                                                                                                                                                        VelocityTracker velocityTracker = vVar.f8238t;
                                                                                                                                                                                                                                                                                        if (velocityTracker != null) {
                                                                                                                                                                                                                                                                                            velocityTracker.recycle();
                                                                                                                                                                                                                                                                                            vVar.f8238t = null;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        m3.u uVar = vVar.f8244z;
                                                                                                                                                                                                                                                                                        if (uVar != null) {
                                                                                                                                                                                                                                                                                            uVar.f8218b = false;
                                                                                                                                                                                                                                                                                            vVar.f8244z = null;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        if (vVar.f8243y != null) {
                                                                                                                                                                                                                                                                                            vVar.f8243y = null;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    vVar.r = recyclerView3;
                                                                                                                                                                                                                                                                                    if (recyclerView3 != null) {
                                                                                                                                                                                                                                                                                        Resources resources = recyclerView3.getResources();
                                                                                                                                                                                                                                                                                        vVar.f8225f = resources.getDimension(2131165375);
                                                                                                                                                                                                                                                                                        vVar.f8226g = resources.getDimension(2131165374);
                                                                                                                                                                                                                                                                                        vVar.f8236q = ViewConfiguration.get(vVar.r.getContext()).getScaledTouchSlop();
                                                                                                                                                                                                                                                                                        vVar.r.i(vVar);
                                                                                                                                                                                                                                                                                        vVar.r.F.add(sVar);
                                                                                                                                                                                                                                                                                        RecyclerView recyclerView6 = vVar.r;
                                                                                                                                                                                                                                                                                        if (recyclerView6.R == null) {
                                                                                                                                                                                                                                                                                            recyclerView6.R = new ArrayList();
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        recyclerView6.R.add(vVar);
                                                                                                                                                                                                                                                                                        vVar.f8244z = new m3.u(vVar);
                                                                                                                                                                                                                                                                                        vVar.f8243y = new android.support.v4.media.p(vVar.r.getContext(), vVar.f8244z);
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                i0Var.f2930i = new e4.m(1, vVar);
                                                                                                                                                                                                                                                                                k().a(this, new e0(this));
                                                                                                                                                                                                                                                                                if (!Prefs.INSTANCE.privacyAccepted(this)) {
                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                        InputStream openRawResource = getResources().openRawResource(2131820545);
                                                                                                                                                                                                                                                                                        t5.j.q(openRawResource, "openRawResource(...)");
                                                                                                                                                                                                                                                                                        Reader inputStreamReader = new InputStreamReader(openRawResource, a7.a.f259a);
                                                                                                                                                                                                                                                                                        S = t5.j.w0(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                                                                                                                                                                                                                                                                                    } catch (Throwable th) {
                                                                                                                                                                                                                                                                                        S = v0.j.S(th);
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    if (S instanceof g) {
                                                                                                                                                                                                                                                                                        S = "（未能加载文本）";
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    f.j title = new f.j(this).setTitle(getString(2131886330));
                                                                                                                                                                                                                                                                                    f.g gVar = title.f4411a;
                                                                                                                                                                                                                                                                                    gVar.f4338f = (String) S;
                                                                                                                                                                                                                                                                                    gVar.f4345m = false;
                                                                                                                                                                                                                                                                                    title.d("同意并继续", new y0(this, 0));
                                                                                                                                                                                                                                                                                    title.b("退出", new y0(this, 1));
                                                                                                                                                                                                                                                                                    title.e();
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (Build.VERSION.SDK_INT < 33 || z.e.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
                                                                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                Prefs prefs2 = Prefs.INSTANCE;
                                                                                                                                                                                                                                                                                if (prefs2.notifyPermissionAsked(this)) {
                                                                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                prefs2.setNotifyPermissionAsked(this);
                                                                                                                                                                                                                                                                                this.f2498c0.c("android.permission.POST_NOTIFICATIONS");
                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        i10 = i12;
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        i11 = 2131362145;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new NullPointerException("Missing required view with ID: ".concat(P2.getResources().getResourceName(i11)));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    @Override // f.n, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        f0 Z = Z();
        Z.getClass();
        MainActivity mainActivity = Z.f4036a;
        new z.k0(mainActivity).a(Z.f4044i);
        android.support.v4.media.session.j0 j0Var = Z.f4045j;
        if (j0Var != null) {
            j0Var.f(false);
            j0Var.e();
        }
        Z.f4045j = null;
        if (Z.f4046k) {
            try {
                mainActivity.unregisterReceiver(Z.f4050o);
            } catch (Throwable th) {
                v0.j.S(th);
            }
            Z.f4046k = false;
        }
        j0 j0Var2 = this.O0;
        if (j0Var2 != null) {
            j0Var2.a();
        }
        this.O0 = null;
        m mVar = this.N;
        if (mVar == null) {
            t5.j.L0("webHost");
            throw null;
        }
        mVar.f4729l.removeCallbacksAndMessages(null);
        WebView webView = mVar.f4719b;
        webView.stopLoading();
        webView.loadUrl("about:blank");
        webView.clearHistory();
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.destroy();
        Prefs prefs = Prefs.INSTANCE;
        if (t5.j.f(prefs.get(this, "webdav_auto", "0"), "1") && c7.t.x(this)) {
            long currentTimeMillis = System.currentTimeMillis();
            Long h12 = a7.l.h1(prefs.get(this, "webdav_autobackup_last", "0"));
            if (currentTimeMillis - (h12 != null ? h12.longValue() : 0L) >= 86400000) {
                prefs.set(this, "webdav_autobackup_last", String.valueOf(currentTimeMillis));
                new Thread(new k3.d(this, 2)).start();
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (android.os.Debug.waitingForDebugger() != false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    @Override // androidx.fragment.app.v, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResume() {
        boolean z8;
        super.onResume();
        try {
            if (!Debug.isDebuggerConnected()) {
            }
            z8 = true;
        } catch (Throwable unused) {
        }
        if (z8) {
            d3.g.f2637e = true;
        }
        x0();
        if (this.S) {
            y0();
        }
        if (!this.Y) {
            g0(false);
        }
        a aVar = this.L;
        if (aVar != null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout = aVar.f197y;
        t5.j.q(frameLayout, "rootFrame");
        int a02 = t5.j.a0(this);
        Bitmap b02 = t5.j.b0(this, a02 > 0 ? 880 : 1440);
        if (b02 == null) {
            b02 = null;
        } else if (a02 > 0) {
            b02 = f4.f0.U(b02, f4.f0.M(a02));
        }
        this.f2504f0 = b02 != null;
        if (b02 != null) {
            ImageView imageView = this.f2502e0;
            if (imageView == null || imageView.getParent() != frameLayout) {
                if (imageView != null) {
                    ViewParent parent = imageView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(imageView);
                    }
                }
                imageView = new ImageView(this);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setClickable(false);
                imageView.setFocusable(false);
                imageView.setImportantForAccessibility(2);
                frameLayout.addView(imageView, 0, new FrameLayout.LayoutParams(-1, -1));
                this.f2502e0 = imageView;
            }
            imageView.setImageBitmap(b02);
            a aVar2 = this.L;
            if (aVar2 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar2.f183j.setBackground(null);
        } else {
            ImageView imageView2 = this.f2502e0;
            if (imageView2 != null) {
                ViewParent parent2 = imageView2.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(imageView2);
                }
                this.f2502e0 = null;
            }
            a aVar3 = this.L;
            if (aVar3 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar3.f183j.setBackgroundResource(2131099684);
        }
        n1();
        int K = t5.j.K(this);
        Bitmap L = t5.j.L(this, K <= 0 ? 1440 : 880);
        if (L == null) {
            L = null;
        } else if (K > 0) {
            L = f4.f0.U(L, f4.f0.M(K));
        }
        a aVar4 = this.L;
        if (aVar4 == null) {
            t5.j.L0("binding");
            throw null;
        }
        FrameLayout frameLayout2 = aVar4.f185l.f224a;
        t5.j.p(frameLayout2, "null cannot be cast to non-null type android.view.ViewGroup");
        if (L != null) {
            a aVar5 = this.L;
            if (aVar5 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar5.f185l.f240q.setImageBitmap(L);
        } else {
            a aVar6 = this.L;
            if (aVar6 == null) {
                t5.j.L0("binding");
                throw null;
            }
            aVar6.f185l.f240q.setImageResource(2131230968);
        }
        if (frameLayout2.getChildCount() > 0) {
            View childAt = frameLayout2.getChildAt(0);
            ViewGroup viewGroup3 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(2130968872, typedValue, true);
            if (viewGroup3 != null) {
                viewGroup3.setBackgroundColor(typedValue.data);
                return;
            }
            return;
        }
        return;
        z8 = false;
        if (z8) {
        }
        x0();
        if (this.S) {
        }
        if (!this.Y) {
        }
        a aVar7 = this.L;
        if (aVar7 != null) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        if (z8 && this.f2519m1) {
            J0(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r1.k0() == true) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1() {
        View view = this.S0;
        if (view == null) {
            return;
        }
        j0 j0Var = this.O0;
        boolean z8 = j0Var != null;
        ((TextView) view.findViewById(2131361929)).setText(z8 ? "⏸" : "▶");
        TextView textView = this.a1;
        if (textView == null) {
            return;
        }
        textView.setText(z8 ? "⏸" : "▶");
    }

    public final void q1() {
        View view;
        j0 j0Var = this.O0;
        if (j0Var == null || (view = this.S0) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(2131362491);
        long F0 = j0Var.F0();
        if (F0 < 0) {
            F0 = 0;
        }
        String r12 = r1(F0);
        long S = j0Var.S();
        if (S < 0) {
            S = 0;
        }
        textView.setText(r12 + " / " + r1(S));
        SeekBar seekBar = (SeekBar) view.findViewById(2131362256);
        if (seekBar != null && !this.U0) {
            long S2 = j0Var.S();
            long j9 = S2 < 0 ? 0L : S2;
            seekBar.setMax((int) j9);
            seekBar.setProgress((int) j5.e.j(j0Var.F0(), 0L, j9));
        }
        TextView textView2 = this.Y0;
        if (textView2 != null) {
            long F02 = j0Var.F0();
            if (F02 < 0) {
                F02 = 0;
            }
            textView2.setText(Y(F02));
        }
        SeekBar seekBar2 = this.Z0;
        if (seekBar2 != null && !this.U0) {
            long S3 = j0Var.S();
            long j10 = S3 < 0 ? 0L : S3;
            seekBar2.setMax((int) j10);
            seekBar2.setProgress((int) j5.e.j(j0Var.F0(), 0L, j10));
        }
        LinearLayout linearLayout = this.V0;
        boolean z8 = false;
        if ((linearLayout != null && linearLayout.getVisibility() == 0) || this.W0 != null) {
            LinearLayout linearLayout2 = this.V0;
            if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
                z8 = true;
            }
            if (z8 && (!this.R0.isEmpty())) {
                C0();
            }
        }
    }

    public final void r0() {
        j0 j0Var = this.O0;
        if (j0Var != null && j0Var.k0()) {
            j0Var.f();
            p1();
        }
        m mVar = this.N;
        if (mVar != null) {
            mVar.f4719b.evaluateJavascript("(function(){var m=document.querySelectorAll('video,audio');for(var i=0;i<m.length;i++){try{m[i].pause()}catch(e){}}})()", null);
        } else {
            t5.j.L0("webHost");
            throw null;
        }
    }

    public final void s0() {
        Prefs prefs = Prefs.INSTANCE;
        prefs.set(this, "home_search_cat", this.C0);
        prefs.set(this, "home_search_eng", this.D0);
    }

    public final List s1() {
        String videoSources = Prefs.INSTANCE.videoSources(this);
        if (a7.n.t1(videoSources)) {
            List list = e6.p1.f4153a;
            return e6.p1.f4153a;
        }
        List x12 = a7.n.x1(videoSources);
        ArrayList arrayList = new ArrayList();
        Iterator it = x12.iterator();
        while (it.hasNext()) {
            List J1 = a7.n.J1((String) it.next(), new String[]{"|"});
            n1 n1Var = (J1.size() == 2 && a7.n.L1((String) J1.get(1), "http", false)) ? new n1((String) J1.get(0), (String) J1.get(1)) : null;
            if (n1Var != null) {
                arrayList.add(n1Var);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        List list2 = e6.p1.f4153a;
        return e6.p1.f4153a;
    }

    public final void t(LinearLayout linearLayout, e6.b bVar) {
        boolean z8 = bVar.f3989b;
        boolean z9 = bVar.f3990c;
        int i9 = !z8 ? -1754827 : z9 ? -13655189 : -878262;
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        GradientDrawable d9 = android.support.v4.media.c.d(e5, V(10), V(8), V(10), V(8));
        d9.setCornerRadius(W(10.0f));
        d9.setColor(-419430401);
        e5.setBackground(d9);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = V(6);
        e5.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText((!bVar.f3989b ? "❌" : z9 ? "✅" : "⚠️") + " " + bVar.f3988a);
        textView.setTextSize(12.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(i9);
        e5.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(bVar.f3996i);
        textView2.setTextSize(11.0f);
        textView2.setMaxLines(2);
        Context context = textView2.getContext();
        Object obj = z.e.f12568a;
        textView2.setTextColor(a0.c.a(context, 2131100437));
        e5.addView(textView2);
        e5.setOnClickListener(new d6.c(this, 11, bVar));
        e5.setOnLongClickListener(new d6.m(this, 12, bVar));
        linearLayout.addView(e5);
    }

    public final void t0(o1 o1Var, int i9) {
        Toast.makeText(this, "正在获取「" + o1Var.f4145b + "」详情…", 0).show();
        new Thread(new l(this, o1Var, i9, 8)).start();
    }

    public final void u0(final int i9, final List list) {
        if (list.isEmpty()) {
            return;
        }
        if (i9 >= 0 && i9 < list.size()) {
            this.P0 = list;
            this.Q0 = i9;
            this.R0 = o.f5543b;
            this.f2497b1 = -1;
            final e6.j0 j0Var = (e6.j0) list.get(i9);
            a1(j0Var);
            if (!a7.n.t1(j0Var.f4091c)) {
                j1(j0Var);
                return;
            }
            String str = j0Var.f4094f;
            boolean z8 = !a7.n.t1(str);
            String str2 = j0Var.f4093e;
            String str3 = j0Var.f4089a;
            if (z8 && t5.j.f(str2, "歌曲宝")) {
                Toast.makeText(this, "解析「" + str3 + "」…", 0).show();
                final int i10 = 0;
                new Thread(new Runnable() { // from class: d6.n1
                    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
                    
                        if (r3 == null) goto L12;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
                    
                        if (r0 == null) goto L23;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        Object S;
                        Object S2;
                        g6.f fVar;
                        int i11 = i10;
                        List list2 = list;
                        MainActivity mainActivity = this;
                        e6.j0 j0Var2 = j0Var;
                        switch (i11) {
                            case 0:
                                int i12 = i9;
                                z2 z2Var = MainActivity.Companion;
                                t5.j.r(j0Var2, "$song");
                                t5.j.r(mainActivity, "this$0");
                                t5.j.r(list2, "$songs");
                                n7.m mVar = e6.l0.f4106a;
                                mainActivity.runOnUiThread(new i3.e1(e6.l0.j(e6.c.b(), j0Var2.f4094f), mainActivity, j0Var2, list2, i12));
                                break;
                            case 1:
                                int i13 = i9;
                                z2 z2Var2 = MainActivity.Companion;
                                t5.j.r(j0Var2, "$song");
                                t5.j.r(mainActivity, "this$0");
                                t5.j.r(list2, "$songs");
                                n7.m mVar2 = e6.l0.f4106a;
                                q7.v b9 = e6.c.b();
                                n7.m mVar3 = e6.l0.f4106a;
                                String str4 = j0Var2.f4094f;
                                t5.j.r(str4, "id");
                                if (a7.n.t1(str4)) {
                                    fVar = new g6.f("", "");
                                } else {
                                    try {
                                        n7.i iVar = (n7.i) n7.j.e(mVar3.c(e6.l0.i(b9, "https://music-api.gdstudio.xyz/api.php?types=url&source=netease&id=" + str4 + "&br=999000"))).get("url");
                                        if (iVar != null) {
                                            S = n7.j.f(iVar).a();
                                            break;
                                        }
                                        S = "";
                                    } catch (Throwable th) {
                                        S = v0.j.S(th);
                                    }
                                    if (S instanceof g6.g) {
                                        S = "";
                                    }
                                    String str5 = (String) S;
                                    try {
                                        n7.i iVar2 = (n7.i) n7.j.e(mVar3.c(e6.l0.i(b9, "https://music-api.gdstudio.xyz/api.php?types=lyric&source=netease&id=".concat(str4)))).get("lyric");
                                        if (iVar2 != null) {
                                            S2 = n7.j.f(iVar2).a();
                                            break;
                                        }
                                        S2 = "";
                                    } catch (Throwable th2) {
                                        S2 = v0.j.S(th2);
                                    }
                                    fVar = new g6.f(str5, (String) (S2 instanceof g6.g ? "" : S2));
                                }
                                mainActivity.runOnUiThread(new b2((String) fVar.f5260b, mainActivity, j0Var2, list2, (String) fVar.f5261c, i13, 1));
                                break;
                            default:
                                int i14 = i9;
                                z2 z2Var3 = MainActivity.Companion;
                                t5.j.r(j0Var2, "$song");
                                t5.j.r(mainActivity, "this$0");
                                t5.j.r(list2, "$songs");
                                n7.m mVar4 = e6.l0.f4106a;
                                g6.f l8 = e6.l0.l(e6.c.b(), j0Var2.f4094f);
                                mainActivity.runOnUiThread(new b2((String) l8.f5260b, mainActivity, j0Var2, list2, (String) l8.f5261c, i14, 0));
                                break;
                        }
                    }
                }).start();
                return;
            }
            if ((!a7.n.t1(str)) && t5.j.f(str2, "GD无损")) {
                Toast.makeText(this, "解析「" + str3 + "」…", 0).show();
                final int i11 = 1;
                new Thread(new Runnable() { // from class: d6.n1
                    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
                    
                        if (r3 == null) goto L12;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
                    
                        if (r0 == null) goto L23;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        Object S;
                        Object S2;
                        g6.f fVar;
                        int i112 = i11;
                        List list2 = list;
                        MainActivity mainActivity = this;
                        e6.j0 j0Var2 = j0Var;
                        switch (i112) {
                            case 0:
                                int i12 = i9;
                                z2 z2Var = MainActivity.Companion;
                                t5.j.r(j0Var2, "$song");
                                t5.j.r(mainActivity, "this$0");
                                t5.j.r(list2, "$songs");
                                n7.m mVar = e6.l0.f4106a;
                                mainActivity.runOnUiThread(new i3.e1(e6.l0.j(e6.c.b(), j0Var2.f4094f), mainActivity, j0Var2, list2, i12));
                                break;
                            case 1:
                                int i13 = i9;
                                z2 z2Var2 = MainActivity.Companion;
                                t5.j.r(j0Var2, "$song");
                                t5.j.r(mainActivity, "this$0");
                                t5.j.r(list2, "$songs");
                                n7.m mVar2 = e6.l0.f4106a;
                                q7.v b9 = e6.c.b();
                                n7.m mVar3 = e6.l0.f4106a;
                                String str4 = j0Var2.f4094f;
                                t5.j.r(str4, "id");
                                if (a7.n.t1(str4)) {
                                    fVar = new g6.f("", "");
                                } else {
                                    try {
                                        n7.i iVar = (n7.i) n7.j.e(mVar3.c(e6.l0.i(b9, "https://music-api.gdstudio.xyz/api.php?types=url&source=netease&id=" + str4 + "&br=999000"))).get("url");
                                        if (iVar != null) {
                                            S = n7.j.f(iVar).a();
                                            break;
                                        }
                                        S = "";
                                    } catch (Throwable th) {
                                        S = v0.j.S(th);
                                    }
                                    if (S instanceof g6.g) {
                                        S = "";
                                    }
                                    String str5 = (String) S;
                                    try {
                                        n7.i iVar2 = (n7.i) n7.j.e(mVar3.c(e6.l0.i(b9, "https://music-api.gdstudio.xyz/api.php?types=lyric&source=netease&id=".concat(str4)))).get("lyric");
                                        if (iVar2 != null) {
                                            S2 = n7.j.f(iVar2).a();
                                            break;
                                        }
                                        S2 = "";
                                    } catch (Throwable th2) {
                                        S2 = v0.j.S(th2);
                                    }
                                    fVar = new g6.f(str5, (String) (S2 instanceof g6.g ? "" : S2));
                                }
                                mainActivity.runOnUiThread(new b2((String) fVar.f5260b, mainActivity, j0Var2, list2, (String) fVar.f5261c, i13, 1));
                                break;
                            default:
                                int i14 = i9;
                                z2 z2Var3 = MainActivity.Companion;
                                t5.j.r(j0Var2, "$song");
                                t5.j.r(mainActivity, "this$0");
                                t5.j.r(list2, "$songs");
                                n7.m mVar4 = e6.l0.f4106a;
                                g6.f l8 = e6.l0.l(e6.c.b(), j0Var2.f4094f);
                                mainActivity.runOnUiThread(new b2((String) l8.f5260b, mainActivity, j0Var2, list2, (String) l8.f5261c, i14, 0));
                                break;
                        }
                    }
                }).start();
                return;
            }
            if (!(true ^ a7.n.t1(str))) {
                Toast.makeText(this, "「" + str3 + "」暂无播放地址", 0).show();
                return;
            }
            Toast.makeText(this, "解析「" + str3 + "」…", 0).show();
            final int i12 = 2;
            new Thread(new Runnable() { // from class: d6.n1
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
                
                    if (r3 == null) goto L12;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
                
                    if (r0 == null) goto L23;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    Object S;
                    Object S2;
                    g6.f fVar;
                    int i112 = i12;
                    List list2 = list;
                    MainActivity mainActivity = this;
                    e6.j0 j0Var2 = j0Var;
                    switch (i112) {
                        case 0:
                            int i122 = i9;
                            z2 z2Var = MainActivity.Companion;
                            t5.j.r(j0Var2, "$song");
                            t5.j.r(mainActivity, "this$0");
                            t5.j.r(list2, "$songs");
                            n7.m mVar = e6.l0.f4106a;
                            mainActivity.runOnUiThread(new i3.e1(e6.l0.j(e6.c.b(), j0Var2.f4094f), mainActivity, j0Var2, list2, i122));
                            break;
                        case 1:
                            int i13 = i9;
                            z2 z2Var2 = MainActivity.Companion;
                            t5.j.r(j0Var2, "$song");
                            t5.j.r(mainActivity, "this$0");
                            t5.j.r(list2, "$songs");
                            n7.m mVar2 = e6.l0.f4106a;
                            q7.v b9 = e6.c.b();
                            n7.m mVar3 = e6.l0.f4106a;
                            String str4 = j0Var2.f4094f;
                            t5.j.r(str4, "id");
                            if (a7.n.t1(str4)) {
                                fVar = new g6.f("", "");
                            } else {
                                try {
                                    n7.i iVar = (n7.i) n7.j.e(mVar3.c(e6.l0.i(b9, "https://music-api.gdstudio.xyz/api.php?types=url&source=netease&id=" + str4 + "&br=999000"))).get("url");
                                    if (iVar != null) {
                                        S = n7.j.f(iVar).a();
                                        break;
                                    }
                                    S = "";
                                } catch (Throwable th) {
                                    S = v0.j.S(th);
                                }
                                if (S instanceof g6.g) {
                                    S = "";
                                }
                                String str5 = (String) S;
                                try {
                                    n7.i iVar2 = (n7.i) n7.j.e(mVar3.c(e6.l0.i(b9, "https://music-api.gdstudio.xyz/api.php?types=lyric&source=netease&id=".concat(str4)))).get("lyric");
                                    if (iVar2 != null) {
                                        S2 = n7.j.f(iVar2).a();
                                        break;
                                    }
                                    S2 = "";
                                } catch (Throwable th2) {
                                    S2 = v0.j.S(th2);
                                }
                                fVar = new g6.f(str5, (String) (S2 instanceof g6.g ? "" : S2));
                            }
                            mainActivity.runOnUiThread(new b2((String) fVar.f5260b, mainActivity, j0Var2, list2, (String) fVar.f5261c, i13, 1));
                            break;
                        default:
                            int i14 = i9;
                            z2 z2Var3 = MainActivity.Companion;
                            t5.j.r(j0Var2, "$song");
                            t5.j.r(mainActivity, "this$0");
                            t5.j.r(list2, "$songs");
                            n7.m mVar4 = e6.l0.f4106a;
                            g6.f l8 = e6.l0.l(e6.c.b(), j0Var2.f4094f);
                            mainActivity.runOnUiThread(new b2((String) l8.f5260b, mainActivity, j0Var2, list2, (String) l8.f5261c, i14, 0));
                            break;
                    }
                }
            }).start();
        }
    }

    public final void v(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            Object tag = view.getTag();
            Float f9 = tag instanceof Float ? (Float) tag : null;
            if (f9 != null) {
                float floatValue = f9.floatValue();
                view.setTranslationY((((((Number) r2.f5261c).intValue() - r3) * floatValue) + ((Number) c0(view).f5260b).intValue()) - view.getTop());
            }
        }
    }

    public final void v0(int i9) {
        if (this.P0.isEmpty()) {
            return;
        }
        int i10 = this.Q0 + i9;
        if (i10 < 0) {
            i10 = this.P0.size() - 1;
        } else if (i10 >= this.P0.size()) {
            i10 = 0;
        }
        u0(i10, this.P0);
    }

    public final void w(View view) {
        View findViewById = view.findViewById(2131362253);
        if (findViewById == null) {
            return;
        }
        this.S0 = findViewById;
        this.V0 = (LinearLayout) view.findViewById(2131362252);
        ((TextView) findViewById.findViewById(2131361930)).setOnClickListener(new w2(this, 8));
        ((TextView) findViewById.findViewById(2131361929)).setOnClickListener(new w2(this, 9));
        ((TextView) findViewById.findViewById(2131361928)).setOnClickListener(new w2(this, 10));
        ((TextView) findViewById.findViewById(2131361927)).setOnClickListener(new w2(this, 11));
        TextView textView = (TextView) findViewById.findViewById(2131361926);
        if (textView != null) {
            textView.setOnClickListener(new w2(this, 12));
        }
        SeekBar seekBar = (SeekBar) findViewById.findViewById(2131362256);
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new g3(this, 0));
        }
        if (!this.P0.isEmpty()) {
            e6.j0 j0Var = (e6.j0) this.P0.get(this.Q0);
            j0 j0Var2 = this.O0;
            if (j0Var2 != null) {
                j0Var2.k0();
            }
            a1(j0Var);
            q1();
        }
        if (!this.f2501d1) {
            this.f2501d1 = true;
            this.f2499c1.post(this.f2503e1);
        }
        l1();
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar.f175b.addOnLayoutChangeListener(new j3.i(2, this));
    }

    public final HorizontalScrollView x(String str) {
        List<BookmarkStore.Bookmark> H0 = h6.m.H0(BookmarkStore.INSTANCE.load(this, str), 15);
        if (H0.isEmpty()) {
            return null;
        }
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        int i9 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout e5 = android.support.v4.media.c.e(this, 0);
        e5.setPadding(V(6), V(2), V(6), V(2));
        for (BookmarkStore.Bookmark bookmark : H0) {
            TextView textView = new TextView(this);
            String name = bookmark.getName();
            if (a7.n.t1(name)) {
                name = "书签";
            }
            textView.setText(name);
            textView.setTextSize(12.5f);
            Context context = textView.getContext();
            Object obj = z.e.f12568a;
            textView.setTextColor(a0.c.a(context, 2131099681));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(W(13.0f));
            gradientDrawable.setColor(-1275068417);
            textView.setBackground(gradientDrawable);
            textView.setPadding(V(12), V(6), V(12), V(6));
            textView.setOnClickListener(new w0(this, bookmark, i9));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(V(8));
            e5.addView(textView, layoutParams);
        }
        horizontalScrollView.addView(e5);
        return horizontalScrollView;
    }

    public final void x0() {
        a aVar = this.L;
        if (aVar == null) {
            t5.j.L0("binding");
            throw null;
        }
        TextView textView = aVar.f185l.A;
        SiteRepository siteRepository = this.M;
        if (siteRepository == null) {
            t5.j.L0("repo");
            throw null;
        }
        textView.setText("已收录 " + siteRepository.totalCount() + " 个站点\nv4.9.71 · 焕界Nexus.V3.0版");
        SiteRepository siteRepository2 = this.M;
        if (siteRepository2 == null) {
            t5.j.L0("repo");
            throw null;
        }
        List<Site> drawerBuiltin = siteRepository2.drawerBuiltin();
        a aVar2 = this.L;
        if (aVar2 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar2.f185l.f248z.setText(drawerBuiltin.size() + " 个");
        i0 i0Var = this.O;
        if (i0Var == null) {
            t5.j.L0("drawerFixedAdapter");
            throw null;
        }
        ArrayList arrayList = new ArrayList(h6.j.p0(drawerBuiltin, 10));
        Iterator<T> it = drawerBuiltin.iterator();
        while (it.hasNext()) {
            arrayList.add(new d6.d0((Site) it.next(), false));
        }
        ArrayList arrayList2 = i0Var.f2929h;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        i0Var.f8046a.b();
        SiteRepository siteRepository3 = this.M;
        if (siteRepository3 == null) {
            t5.j.L0("repo");
            throw null;
        }
        List<Site> userSites = siteRepository3.userSites();
        a aVar3 = this.L;
        if (aVar3 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar3.f185l.B.setText(userSites.size() + " 个");
        ArrayList arrayList3 = new ArrayList();
        if (userSites.isEmpty()) {
            String string = getString(2131886147);
            t5.j.q(string, "getString(...)");
            arrayList3.add(new c0(string));
        } else {
            Iterator<T> it2 = userSites.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new d6.d0((Site) it2.next(), true));
            }
        }
        i0 i0Var2 = this.P;
        if (i0Var2 == null) {
            t5.j.L0("drawerUserAdapter");
            throw null;
        }
        ArrayList arrayList4 = i0Var2.f2929h;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        i0Var2.f8046a.b();
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Lunar fromDate = Lunar.fromDate(date);
        String format = String.format("%d年%d月%d日", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))}, 3));
        t5.j.q(format, "format(...)");
        String str = t5.j.f10737b[calendar.get(7) - 1];
        List<String> dayYi = fromDate.getDayYi();
        List<String> dayJi = fromDate.getDayJi();
        String concat = "宜 · ".concat(dayYi.isEmpty() ? "诸事不宜" : h6.m.B0(h6.m.H0(dayYi, 4), "、", null, null, null, 62));
        String concat2 = "忌 · ".concat(dayJi.isEmpty() ? "百无禁忌" : h6.m.B0(h6.m.H0(dayJi, 4), "、", null, null, null, 62));
        String str2 = "农历" + fromDate.getMonthInChinese() + "月" + fromDate.getDayInChinese() + " · " + fromDate.getYearInGanZhi() + "年";
        t5.j.q(str2, "toString(...)");
        t5.j.r(str, "weekText");
        t5.j.r(concat, "yiText");
        t5.j.r(concat2, "jiText");
        a aVar4 = this.L;
        if (aVar4 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar4.f185l.f243u.setText(format);
        a aVar5 = this.L;
        if (aVar5 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar5.f185l.f246x.setText(str);
        a aVar6 = this.L;
        if (aVar6 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar6.f185l.f245w.setText(str2);
        a aVar7 = this.L;
        if (aVar7 == null) {
            t5.j.L0("binding");
            throw null;
        }
        aVar7.f185l.f247y.setText(concat);
        a aVar8 = this.L;
        if (aVar8 != null) {
            aVar8.f185l.f244v.setText(concat2);
        } else {
            t5.j.L0("binding");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02db A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(LinearLayout linearLayout, boolean z8) {
        e6.b bVar;
        linearLayout.removeAllViews();
        View x3 = x("site");
        if (x3 != null) {
            linearLayout.addView(x3);
        }
        if (z8) {
            return;
        }
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        e5.setPadding(V(14), V(12), V(14), V(14));
        Context context = e5.getContext();
        Object obj = z.e.f12568a;
        e5.setBackground(b.b(context, 2131230860));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = V(10);
        e5.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView g9 = android.support.v4.media.c.g(this, "⚡ 接口检测", 15.0f);
        g9.setTypeface(g9.getTypeface(), 1);
        g9.setTextColor(a0.c.a(g9.getContext(), 2131100436));
        g9.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(g9);
        TextView textView = new TextView(this);
        textView.setText("📺 槿篱TV");
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(a0.c.a(textView.getContext(), 2131099681));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(W(15.0f));
        gradientDrawable.setColor(a0.c.a(textView.getContext(), R.color.transparent));
        gradientDrawable.setStroke(V(1), a0.c.a(textView.getContext(), 2131099681));
        textView.setBackground(gradientDrawable);
        textView.setPadding(V(12), V(7), V(12), V(7));
        textView.setOnClickListener(new w2(this, 14));
        linearLayout2.addView(textView);
        e5.addView(linearLayout2);
        TextView textView2 = new TextView(this);
        textView2.setText("粘贴影视接口 / 书源 / 音源 / 订阅接口链接（一行一个），本地检测是否可用");
        textView2.setTextSize(11.0f);
        int i9 = 2131100437;
        textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100437));
        textView2.setPadding(0, V(2), 0, V(6));
        e5.addView(textView2);
        EditText editText = new EditText(this);
        editText.setHint("https://…/接口.json\nhttps://…/书源.json");
        Prefs prefs = Prefs.INSTANCE;
        Context context2 = editText.getContext();
        t5.j.q(context2, "getContext(...)");
        editText.setText(prefs.apiCheckInput(context2));
        editText.setTextSize(12.0f);
        editText.setMinLines(3);
        editText.setMaxLines(6);
        editText.setGravity(48);
        editText.setBackground(b.b(editText.getContext(), 2131230867));
        editText.setPadding(V(10), V(8), V(10), V(8));
        editText.setTextColor(a0.c.a(editText.getContext(), 2131100436));
        editText.setHintTextColor(a0.c.a(editText.getContext(), 2131100437));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = V(8);
        e5.addView(editText, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        TextView textView3 = new TextView(this);
        textView3.setText("开始检测");
        textView3.setTextSize(11.5f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        textView3.setIncludeFontPadding(false);
        textView3.setMaxLines(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(W(14.0f));
        gradientDrawable2.setColor(a0.c.a(textView3.getContext(), 2131099681));
        textView3.setBackground(gradientDrawable2);
        textView3.setPadding(V(10), V(6), V(10), V(6));
        TextView g10 = android.support.v4.media.c.g(this, "清空", 11.5f);
        g10.setTextColor(a0.c.a(g10.getContext(), 2131100437));
        g10.setGravity(17);
        g10.setIncludeFontPadding(false);
        g10.setMaxLines(1);
        g10.setBackground(b.b(g10.getContext(), 2131230869));
        g10.setPadding(V(10), V(6), V(10), V(6));
        this.I0 = textView3;
        textView3.setOnClickListener(new d6.t0(this, editText, 1));
        g10.setOnClickListener(new d6.t0(editText, this));
        linearLayout3.addView(textView3);
        View u8 = u(this, "🧩 接口大全", new f3(this, 0));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(V(6));
        linearLayout3.addView(u8, layoutParams3);
        View u9 = u(this, "🔖 收藏夹", new f3(this, 1));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginStart(V(5));
        linearLayout3.addView(u9, layoutParams4);
        linearLayout3.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMarginStart(V(5));
        linearLayout3.addView(g10, layoutParams5);
        e5.addView(linearLayout3);
        LinearLayout e9 = android.support.v4.media.c.e(this, 1);
        this.H0 = e9;
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = V(8);
        e5.addView(e9, layoutParams6);
        LinearLayout linearLayout4 = this.H0;
        if (linearLayout4 != null) {
            String apiCheckResults = prefs.apiCheckResults(this);
            if (!a7.n.t1(apiCheckResults)) {
                List x12 = a7.n.x1(apiCheckResults);
                ArrayList arrayList = new ArrayList();
                Iterator it = x12.iterator();
                while (it.hasNext()) {
                    List J1 = a7.n.J1((String) it.next(), new String[]{"\u0001"});
                    if (J1.size() >= 9) {
                        try {
                            bVar = new e6.b((String) J1.get(0), Boolean.parseBoolean((String) J1.get(2)), Boolean.parseBoolean((String) J1.get(3)), e6.a.valueOf((String) J1.get(1)), Integer.parseInt((String) J1.get(4)), Integer.parseInt((String) J1.get(5)), Long.parseLong((String) J1.get(6)), Integer.parseInt((String) J1.get(7)), (String) J1.get(8));
                        } catch (Throwable unused) {
                        }
                        if (bVar == null) {
                            arrayList.add(bVar);
                        }
                    }
                    bVar = null;
                    if (bVar == null) {
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    t(linearLayout4, (e6.b) it2.next());
                }
            }
            long apiCheckAt = Prefs.INSTANCE.apiCheckAt(this);
            if (apiCheckAt > 0) {
                String format = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(apiCheckAt));
                TextView textView4 = new TextView(this);
                textView4.setText("上次检测：" + format);
                textView4.setTextSize(11.0f);
                Context context3 = textView4.getContext();
                Object obj2 = z.e.f12568a;
                textView4.setTextColor(a0.c.a(context3, 2131100437));
                textView4.setPadding(0, V(6), 0, 0);
                linearLayout4.addView(textView4);
            }
        }
        linearLayout.addView(e5);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayout5.setPadding(V(14), V(12), V(14), V(14));
        Context context4 = linearLayout5.getContext();
        Object obj3 = z.e.f12568a;
        linearLayout5.setBackground(b.b(context4, 2131230860));
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.bottomMargin = V(10);
        linearLayout5.setLayoutParams(layoutParams7);
        TextView textView5 = new TextView(this);
        textView5.setText("🌌 接口宇宙");
        textView5.setTextSize(15.0f);
        textView5.setTypeface(textView5.getTypeface(), 1);
        textView5.setTextColor(a0.c.a(textView5.getContext(), 2131100436));
        linearLayout5.addView(textView5);
        TextView textView6 = new TextView(this);
        textView6.setText("站长精选聚合页入口，影视 / 小说 / 音乐一站直达");
        textView6.setTextSize(11.0f);
        textView6.setTextColor(a0.c.a(textView6.getContext(), 2131100437));
        textView6.setPadding(0, V(2), 0, 0);
        linearLayout5.addView(textView6);
        TextView textView7 = new TextView(this);
        textView7.setText("大佬同款聚合页，复制接口在对应APP内使用");
        textView7.setTextSize(10.0f);
        textView7.setTextColor(a0.c.a(textView7.getContext(), 2131100437));
        textView7.setPadding(0, V(1), 0, V(10));
        linearLayout5.addView(textView7);
        for (y2 y2Var : this.J0) {
            LinearLayout f9 = android.support.v4.media.c.f(this, 0, 16);
            GradientDrawable d9 = android.support.v4.media.c.d(f9, V(12), V(12), V(12), V(12));
            d9.setCornerRadius(W(14.0f));
            d9.setColor(-1);
            f9.setBackground(d9);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams8.bottomMargin = V(8);
            f9.setLayoutParams(layoutParams8);
            FrameLayout frameLayout = new FrameLayout(this);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(W(12.0f));
            int i10 = y2Var.f3312e;
            gradientDrawable3.setColors(new int[]{i10, i10});
            gradientDrawable3.setOrientation(GradientDrawable.Orientation.TL_BR);
            frameLayout.setBackground(gradientDrawable3);
            ImageView imageView = new ImageView(this);
            e6.x xVar = e6.x.f4223a;
            Context context5 = imageView.getContext();
            t5.j.q(context5, "getContext(...)");
            int e10 = e6.x.e(context5, y2Var.f3311d);
            if (e10 != 0) {
                imageView.setImageResource(e10);
            }
            imageView.setColorFilter(-1);
            imageView.setPadding(V(9), V(9), V(9), V(9));
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(V(34), V(34)));
            f9.addView(frameLayout, new LinearLayout.LayoutParams(V(34), V(34)));
            LinearLayout linearLayout6 = new LinearLayout(this);
            linearLayout6.setOrientation(1);
            TextView textView8 = new TextView(this);
            textView8.setText(y2Var.f3308a);
            textView8.setTextSize(15.0f);
            textView8.setTypeface(textView8.getTypeface(), 1);
            textView8.setTextColor(a0.c.a(textView8.getContext(), 2131100436));
            linearLayout6.addView(textView8);
            TextView textView9 = new TextView(this);
            textView9.setText(y2Var.f3309b);
            textView9.setTextSize(11.0f);
            textView9.setTextColor(a0.c.a(textView9.getContext(), i9));
            textView9.setPadding(0, V(2), 0, 0);
            linearLayout6.addView(textView9);
            TextView textView10 = new TextView(this);
            textView10.setText(a7.n.F1(y2Var.f3310c, "https://", ""));
            textView10.setTextSize(10.0f);
            textView10.setMaxLines(1);
            textView10.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            textView10.setTextColor(-6641502);
            textView10.setPadding(0, V(2), 0, 0);
            linearLayout6.addView(textView10);
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams9.setMarginStart(V(12));
            f9.addView(linearLayout6, layoutParams9);
            TextView g11 = android.support.v4.media.c.g(this, "进入 ›", 12.0f);
            g11.setTextColor(y2Var.f3312e);
            f9.addView(g11);
            f9.setOnClickListener(new d6.c(this, 5, y2Var));
            f9.setOnLongClickListener(new d6.m(this, 6, y2Var));
            linearLayout5.addView(f9);
            i9 = 2131100437;
        }
        linearLayout.addView(linearLayout5);
    }

    public final void y0() {
        LinearLayout linearLayout = this.f2537x0;
        if (linearLayout != null) {
            I(linearLayout);
        }
        LinearLayout linearLayout2 = this.W;
        if (linearLayout2 != null) {
            y(linearLayout2, false);
        }
        LinearLayout linearLayout3 = this.U;
        if (linearLayout3 != null) {
            J(linearLayout3);
        }
        LinearLayout linearLayout4 = this.V;
        if (linearLayout4 != null) {
            F(linearLayout4);
        }
    }

    public final LinearLayout z(List list, s6.a aVar) {
        LinearLayout e5 = android.support.v4.media.c.e(this, 1);
        GradientDrawable d9 = android.support.v4.media.c.d(e5, V(6), V(6), V(6), V(6));
        d9.setCornerRadius(W(18.0f));
        d9.setColor(-1);
        d9.setStroke(V(1), 335544320);
        e5.setBackground(d9);
        e5.setElevation(V(3));
        int i9 = 4;
        int i10 = 0;
        for (Object obj : h6.m.G0(list, new x.g(i9))) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                j5.e.k0();
                throw null;
            }
            c3 c3Var = (c3) obj;
            LinearLayout f9 = android.support.v4.media.c.f(this, 0, 16);
            f9.setPadding(V(10), 0, V(10), 0);
            f9.setLayoutParams(new LinearLayout.LayoutParams(-1, V(42)));
            TypedArray obtainStyledAttributes = obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            f9.setBackground(drawable);
            FrameLayout frameLayout = new FrameLayout(this);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            int[] iArr = this.f2520n0;
            gradientDrawable.setColor(iArr[Math.floorMod(i10, iArr.length)]);
            frameLayout.setBackground(gradientDrawable);
            TextView textView = new TextView(this);
            textView.setText(c3Var.f2780a);
            textView.setTextSize(16.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, new FrameLayout.LayoutParams(V(30), V(30)));
            f9.addView(frameLayout);
            TextView textView2 = new TextView(this);
            textView2.setText(c3Var.f2781b);
            textView2.setTextSize(15.0f);
            textView2.setTextColor(Color.parseColor("#222222"));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(V(12));
            textView2.setLayoutParams(layoutParams);
            f9.addView(textView2);
            f9.setOnClickListener(new k0(aVar, c3Var, this, i9));
            f9.setOnLongClickListener(new d6.m(c3Var, 8, this));
            e5.addView(f9);
            i10 = i11;
        }
        return e5;
    }

    public final void z0(final LinearLayout linearLayout, final LinearLayout linearLayout2, final EditText editText) {
        int i9;
        boolean z8;
        int i10;
        int i11;
        int a9;
        boolean z9;
        int a10;
        String str;
        n7.m mVar = b1.f3998a;
        ArrayList a11 = b1.a(this);
        if (!a11.contains(this.C0)) {
            String str2 = (String) h6.m.x0(a11);
            if (str2 == null) {
                str2 = "搜索";
            }
            this.C0 = str2;
        }
        ArrayList c6 = b1.c(this, this.C0);
        ArrayList arrayList = new ArrayList();
        Iterator it = c6.iterator();
        while (true) {
            i9 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!((d1) next).f4026d) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (t5.j.f(((d1) it2.next()).f4023a, this.D0)) {
                    z8 = false;
                    break;
                }
            }
        }
        z8 = true;
        if (z8) {
            d1 d1Var = (d1) h6.m.x0(arrayList);
            if (d1Var == null || (str = d1Var.f4023a) == null) {
                str = "";
            }
            this.D0 = str;
        }
        linearLayout.removeAllViews();
        Iterator it3 = a11.iterator();
        while (true) {
            i10 = 2131099681;
            i11 = 2131100437;
            if (!it3.hasNext()) {
                break;
            }
            String str3 = (String) it3.next();
            boolean f9 = t5.j.f(str3, this.C0);
            TextView textView = new TextView(this);
            textView.setText(str3);
            textView.setTextSize(f9 ? 14.5f : 12.5f);
            textView.setTypeface(textView.getTypeface(), f9 ? 1 : 0);
            if (f9) {
                Object obj = z.e.f12568a;
                a10 = a0.c.a(this, 2131099681);
            } else {
                Object obj2 = z.e.f12568a;
                a10 = a0.c.a(this, 2131100437);
            }
            textView.setTextColor(a10);
            textView.setPadding(V(9), V(3), V(9), V(3));
            textView.setOnClickListener(new p1(str3, this, linearLayout, linearLayout2, editText));
            linearLayout.addView(textView);
        }
        linearLayout2.removeAllViews();
        Iterator it4 = c6.iterator();
        while (it4.hasNext()) {
            final d1 d1Var2 = (d1) it4.next();
            final boolean z10 = d1Var2.f4026d;
            String str4 = d1Var2.f4023a;
            if (z10 || !t5.j.f(str4, this.D0)) {
                i9 = 0;
            }
            TextView textView2 = new TextView(this);
            textView2.setText(z10 ? p.a.d(str4, " ↗") : str4);
            textView2.setTextSize(i9 != 0 ? 12.5f : 11.5f);
            textView2.setTypeface(textView2.getTypeface(), i9);
            if (i9 != 0) {
                Object obj3 = z.e.f12568a;
                a9 = a0.c.a(this, i10);
            } else {
                Object obj4 = z.e.f12568a;
                a9 = a0.c.a(this, i11);
            }
            textView2.setTextColor(a9);
            textView2.setPadding(V(8), V(3), V(8), V(3));
            textView2.setOnClickListener(new View.OnClickListener() { // from class: d6.s1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z2 z2Var = MainActivity.Companion;
                    MainActivity mainActivity = this;
                    t5.j.r(mainActivity, "this$0");
                    e6.d1 d1Var3 = d1Var2;
                    t5.j.r(d1Var3, "$eng");
                    LinearLayout linearLayout3 = linearLayout;
                    t5.j.r(linearLayout3, "$catRow");
                    LinearLayout linearLayout4 = linearLayout2;
                    t5.j.r(linearLayout4, "$engRow");
                    EditText editText2 = editText;
                    t5.j.r(editText2, "$et");
                    if (z10) {
                        MainActivity.p0(mainActivity, new Site(android.support.v4.media.c.m("home_direct_", System.currentTimeMillis()), d1Var3.f4023a, d1Var3.f4024b, (String) null, (String) null, 0, true, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, 16312, (t6.e) null));
                        return;
                    }
                    mainActivity.D0 = d1Var3.f4023a;
                    mainActivity.s0();
                    mainActivity.z0(linearLayout3, linearLayout4, editText2);
                }
            });
            n7.m mVar2 = b1.f3998a;
            String str5 = this.C0;
            t5.j.r(str5, "cat");
            t5.j.r(str4, "name");
            String a12 = e1.a(str5);
            List<a1> b9 = b1.b(this);
            if (!b9.isEmpty()) {
                for (a1 a1Var : b9) {
                    if (t5.j.f(a1Var.f3985a, a12) && t5.j.f(a1Var.f3986b, str4)) {
                        z9 = true;
                        break;
                    }
                }
            }
            z9 = false;
            if (z9) {
                textView2.setOnLongClickListener(new View.OnLongClickListener() { // from class: d6.t1
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        z2 z2Var = MainActivity.Companion;
                        MainActivity mainActivity = MainActivity.this;
                        t5.j.r(mainActivity, "this$0");
                        e6.d1 d1Var3 = d1Var2;
                        t5.j.r(d1Var3, "$eng");
                        LinearLayout linearLayout3 = linearLayout;
                        t5.j.r(linearLayout3, "$catRow");
                        LinearLayout linearLayout4 = linearLayout2;
                        t5.j.r(linearLayout4, "$engRow");
                        EditText editText2 = editText;
                        t5.j.r(editText2, "$et");
                        f.j title = new f.j(mainActivity).setTitle("删除自定义引擎");
                        title.f4411a.f4338f = android.support.v4.media.c.o(new StringBuilder("确定删除「"), d1Var3.f4023a, "」？");
                        title.d("删除", new q1(mainActivity, d1Var3, linearLayout3, linearLayout4, editText2));
                        title.b("取消", null);
                        title.e();
                        return true;
                    }
                });
            }
            linearLayout2.addView(textView2);
            i9 = 1;
            i10 = 2131099681;
            i11 = 2131100437;
        }
        TextView g9 = android.support.v4.media.c.g(this, "＋", 12.5f);
        g9.setPadding(V(8), V(2), V(8), V(2));
        g9.setTextColor(-1711276033);
        g9.setOnClickListener(new u(this, linearLayout, linearLayout2, editText, 3));
        linearLayout2.addView(g9);
        editText.setHint(arrayList.isEmpty() ? "点击上方站点直达" : android.support.v4.media.c.n("在", this.D0, "中搜索…"));
    }
}
