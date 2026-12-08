package com.huayuanshe.app.ui;

import a0.c;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.huayuanshe.app.data.BookSourceStore;
import com.huayuanshe.app.data.Prefs;
import com.huayuanshe.app.ui.OnlineReaderActivity;
import d6.c5;
import d6.d5;
import d6.e5;
import d6.o3;
import d6.p;
import e6.r0;
import e6.s0;
import e6.z;
import f.n;
import f4.i0;
import g6.j;
import h6.o;
import j5.e;
import java.util.Iterator;
import java.util.List;

/* loaded from: /root/hys/unzip/classes.dex */
public final class OnlineReaderActivity extends n {

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f2548c0 = 0;
    public BookSourceStore.Source L;
    public int O;
    public ScrollView R;
    public TextView S;
    public TextView T;
    public LinearLayout U;
    public LinearLayout V;
    public FrameLayout W;
    public boolean X;
    public boolean Y;
    public String M = "";
    public String N = "";
    public List P = o.f5543b;
    public final j Q = new j(o3.f3112n);
    public final List Z = e.I(new int[]{-527901, -13948117}, new int[]{-1, -15065315}, new int[]{-15591916, -4602690});

    /* renamed from: a0, reason: collision with root package name */
    public int f2549a0 = 1;

    /* renamed from: b0, reason: collision with root package name */
    public int f2550b0 = 18;

    public static final void q(OnlineReaderActivity onlineReaderActivity) {
        if (onlineReaderActivity.P.isEmpty()) {
            return;
        }
        if (onlineReaderActivity.O >= onlineReaderActivity.P.size() - 1) {
            Toast.makeText(onlineReaderActivity, "已经是最后一章", 0).show();
        } else {
            onlineReaderActivity.v(onlineReaderActivity.O + 1);
        }
    }

    public static final void r(OnlineReaderActivity onlineReaderActivity) {
        if (onlineReaderActivity.P.isEmpty()) {
            return;
        }
        int i9 = onlineReaderActivity.O;
        if (i9 <= 0) {
            Toast.makeText(onlineReaderActivity, "已经是第一章", 0).show();
        } else {
            onlineReaderActivity.v(i9 - 1);
        }
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        if (this.X) {
            u();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object obj;
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("sourceUrl");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("bookUrl");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.M = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("bookName");
        this.N = stringExtra3 != null ? stringExtra3 : "";
        final int i9 = 0;
        this.O = getIntent().getIntExtra("index", 0);
        Iterator<T> it = BookSourceStore.INSTANCE.list(this).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (t5.j.f(((BookSourceStore.Source) obj).getUrl(), stringExtra)) {
                    break;
                }
            }
        }
        BookSourceStore.Source source = (BookSourceStore.Source) obj;
        final int i10 = 1;
        if (source == null) {
            Toast.makeText(this, "书源不存在", 1).show();
            finish();
            return;
        }
        this.L = source;
        this.f2550b0 = Prefs.INSTANCE.onlineFontSp(this);
        this.W = new FrameLayout(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        this.R = scrollView;
        TextView textView = new TextView(this);
        textView.setTextSize(this.f2550b0);
        textView.setLineSpacing(getResources().getDisplayMetrics().density * 9.0f, 1.0f);
        textView.setPadding(t(20), t(18), t(20), t(60));
        this.S = textView;
        ScrollView scrollView2 = this.R;
        if (scrollView2 == null) {
            t5.j.L0("scroll");
            throw null;
        }
        scrollView2.addView(textView);
        ScrollView scrollView3 = this.R;
        if (scrollView3 == null) {
            t5.j.L0("scroll");
            throw null;
        }
        linearLayout.addView(scrollView3, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            t5.j.L0("root");
            throw null;
        }
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(t(10), t(10), t(12), t(10));
        linearLayout2.setBackgroundColor(-218103809);
        linearLayout2.setVisibility(8);
        TextView textView2 = new TextView(this);
        textView2.setText("‹");
        textView2.setTextSize(26.0f);
        Context context = textView2.getContext();
        Object obj2 = z.e.f12568a;
        textView2.setTextColor(c.a(context, 2131100436));
        textView2.setPadding(t(6), 0, t(12), 0);
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: d6.a5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ OnlineReaderActivity f2740c;

            {
                this.f2740c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                OnlineReaderActivity onlineReaderActivity = this.f2740c;
                switch (i11) {
                    case 0:
                        int i12 = OnlineReaderActivity.f2548c0;
                        t5.j.r(onlineReaderActivity, "this$0");
                        onlineReaderActivity.finish();
                        break;
                    default:
                        int i13 = OnlineReaderActivity.f2548c0;
                        t5.j.r(onlineReaderActivity, "this$0");
                        String[] strArr = {p.a.c("字号 +（当前 ", onlineReaderActivity.f2550b0, "sp）"), p.a.c("字号 -（当前 ", onlineReaderActivity.f2550b0, "sp）"), "背景：米黄", "背景：白", "背景：夜间"};
                        f.j title = new f.j(onlineReaderActivity).setTitle("阅读设置");
                        title.a(strArr, new e(3, onlineReaderActivity));
                        title.b("关闭", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout2.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(this.N);
        textView3.setTextSize(14.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setTextColor(c.a(textView3.getContext(), 2131100436));
        this.T = textView3;
        linearLayout2.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this);
        textView4.setText("Aa");
        textView4.setTextSize(14.0f);
        textView4.setTextColor(c.a(textView4.getContext(), 2131099681));
        textView4.setPadding(t(10), t(4), t(4), t(4));
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: d6.a5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ OnlineReaderActivity f2740c;

            {
                this.f2740c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                OnlineReaderActivity onlineReaderActivity = this.f2740c;
                switch (i11) {
                    case 0:
                        int i12 = OnlineReaderActivity.f2548c0;
                        t5.j.r(onlineReaderActivity, "this$0");
                        onlineReaderActivity.finish();
                        break;
                    default:
                        int i13 = OnlineReaderActivity.f2548c0;
                        t5.j.r(onlineReaderActivity, "this$0");
                        String[] strArr = {p.a.c("字号 +（当前 ", onlineReaderActivity.f2550b0, "sp）"), p.a.c("字号 -（当前 ", onlineReaderActivity.f2550b0, "sp）"), "背景：米黄", "背景：白", "背景：夜间"};
                        f.j title = new f.j(onlineReaderActivity).setTitle("阅读设置");
                        title.a(strArr, new e(3, onlineReaderActivity));
                        title.b("关闭", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout2.addView(textView4);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 48));
        this.U = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        int i11 = 14;
        linearLayout3.setPadding(t(8), t(8), t(8), t(14));
        linearLayout3.setBackgroundColor(-218103809);
        linearLayout3.setVisibility(8);
        linearLayout3.addView(w("上一章", new d5(this, i9)), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(w("目录", new d5(this, i10)), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(w("下一章", new d5(this, 2)), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(w("☾", new d5(this, 3)), new LinearLayout.LayoutParams(0, -2, 0.6f));
        linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        this.V = linearLayout3;
        FrameLayout frameLayout2 = this.W;
        if (frameLayout2 == null) {
            t5.j.L0("root");
            throw null;
        }
        LinearLayout linearLayout4 = this.U;
        if (linearLayout4 == null) {
            t5.j.L0("menuTop");
            throw null;
        }
        frameLayout2.addView(linearLayout4);
        FrameLayout frameLayout3 = this.W;
        if (frameLayout3 == null) {
            t5.j.L0("root");
            throw null;
        }
        LinearLayout linearLayout5 = this.V;
        if (linearLayout5 == null) {
            t5.j.L0("menuBottom");
            throw null;
        }
        frameLayout3.addView(linearLayout5);
        FrameLayout frameLayout4 = this.W;
        if (frameLayout4 == null) {
            t5.j.L0("root");
            throw null;
        }
        setContentView(frameLayout4);
        ScrollView scrollView4 = this.R;
        if (scrollView4 == null) {
            t5.j.L0("scroll");
            throw null;
        }
        scrollView4.setOnTouchListener(new e5(this));
        s();
        u();
        BookSourceStore.Source source2 = this.L;
        if (source2 == null) {
            t5.j.L0("source");
            throw null;
        }
        r0 r0Var = new r0(source2.getUrl(), this.M);
        List list = (List) s0.f4176a.get(r0Var.toString());
        if (list != null && (true ^ list.isEmpty())) {
            this.P = list;
            v(this.O);
            return;
        }
        TextView textView5 = this.S;
        if (textView5 == null) {
            t5.j.L0("contentView");
            throw null;
        }
        textView5.setText("正在加载目录…");
        new Thread(new i0(this, i11, r0Var)).start();
    }

    public final void s() {
        int[] iArr = (int[]) this.Z.get(this.f2549a0);
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            t5.j.L0("root");
            throw null;
        }
        frameLayout.setBackgroundColor(iArr[0]);
        ScrollView scrollView = this.R;
        if (scrollView == null) {
            t5.j.L0("scroll");
            throw null;
        }
        scrollView.setBackgroundColor(iArr[0]);
        TextView textView = this.S;
        if (textView == null) {
            t5.j.L0("contentView");
            throw null;
        }
        textView.setTextColor(iArr[1]);
        TextView textView2 = this.S;
        if (textView2 != null) {
            textView2.setTextSize(this.f2550b0);
        } else {
            t5.j.L0("contentView");
            throw null;
        }
    }

    public final int t(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void u() {
        this.X = false;
        LinearLayout linearLayout = this.U;
        if (linearLayout == null) {
            t5.j.L0("menuTop");
            throw null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.V;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        } else {
            t5.j.L0("menuBottom");
            throw null;
        }
    }

    public final void v(int i9) {
        if ((i9 >= 0 && i9 < this.P.size()) && !this.Y) {
            this.Y = true;
            this.O = i9;
            z zVar = (z) this.P.get(i9);
            TextView textView = this.T;
            if (textView == null) {
                t5.j.L0("chapterLabel");
                throw null;
            }
            textView.setText(zVar.f4239a);
            Prefs.INSTANCE.setOnlineProgress(this, x(), i9);
            LruCache lruCache = s0.f4176a;
            String str = zVar.f4240b;
            t5.j.r(str, "chapterUrl");
            String str2 = (String) s0.f4177b.get(str);
            String str3 = zVar.f4239a;
            if (str2 != null) {
                y(str3, str2);
                this.Y = false;
                return;
            }
            TextView textView2 = this.S;
            if (textView2 == null) {
                t5.j.L0("contentView");
                throw null;
            }
            textView2.setText("正在加载「" + str3 + "」…");
            ScrollView scrollView = this.R;
            if (scrollView == null) {
                t5.j.L0("scroll");
                throw null;
            }
            scrollView.scrollTo(0, 0);
            new Thread(new i0(this, 13, zVar)).start();
        }
    }

    public final TextView w(String str, d5 d5Var) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        Context context = textView.getContext();
        Object obj = z.e.f12568a;
        textView.setTextColor(c.a(context, 2131100436));
        textView.setPadding(t(6), t(10), t(6), t(10));
        textView.setOnClickListener(new p(d5Var, 15));
        return textView;
    }

    public final String x() {
        BookSourceStore.Source source = this.L;
        if (source == null) {
            t5.j.L0("source");
            throw null;
        }
        String hexString = Integer.toHexString((source.getUrl() + "|" + this.M).hashCode());
        t5.j.q(hexString, "toHexString(...)");
        return hexString;
    }

    public final void y(String str, String str2) {
        TextView textView = this.S;
        if (textView == null) {
            t5.j.L0("contentView");
            throw null;
        }
        textView.setText(str + "\n\n" + str2);
        ScrollView scrollView = this.R;
        if (scrollView == null) {
            t5.j.L0("scroll");
            throw null;
        }
        scrollView.post(new c5(this, 1));
        TextView textView2 = this.T;
        if (textView2 == null) {
            t5.j.L0("chapterLabel");
            throw null;
        }
        String str3 = this.N;
        if (a7.n.t1(str3)) {
            str3 = "";
        }
        textView2.setText(((Object) str3) + " · " + str);
    }
}
