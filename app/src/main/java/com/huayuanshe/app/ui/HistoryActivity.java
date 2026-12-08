package com.huayuanshe.app.ui;

import a0.c;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.huayuanshe.app.ui.HistoryActivity;
import d6.k0;
import d6.l0;
import d6.m0;
import d6.n0;
import d6.o0;
import d6.p;
import e6.s;
import e6.t;
import f.n;
import g6.f;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import k4.b;
import s6.a;
import t5.j;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class HistoryActivity extends n {
    public static final m0 Companion = new m0();
    public LinearLayout L;
    public LinearLayout M;
    public TextView N;
    public boolean O;
    public final LinkedHashSet P = new LinkedHashSet();

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this);
        final int i9 = 1;
        linearLayout.setOrientation(1);
        Object obj = e.f12568a;
        linearLayout.setBackgroundColor(c.a(this, 2131099684));
        LinearLayout linearLayout2 = new LinearLayout(this);
        final int i10 = 0;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(r(6), r(8), r(10), r(4));
        TextView textView = new TextView(this);
        textView.setText("←");
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(c.a(textView.getContext(), 2131100436));
        textView.setLayoutParams(new LinearLayout.LayoutParams(r(30), r(30)));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d6.j0

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ HistoryActivity f2963c;

            {
                this.f2963c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                HistoryActivity historyActivity = this.f2963c;
                switch (i11) {
                    case 0:
                        m0 m0Var = HistoryActivity.Companion;
                        t5.j.r(historyActivity, "this$0");
                        historyActivity.finish();
                        break;
                    default:
                        m0 m0Var2 = HistoryActivity.Companion;
                        t5.j.r(historyActivity, "this$0");
                        historyActivity.w();
                        break;
                }
            }
        });
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("历史纪录");
        textView2.setTextSize(16.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setTextColor(c.a(textView2.getContext(), 2131100436));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(r(6));
        textView2.setLayoutParams(layoutParams);
        linearLayout2.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setTextSize(11.0f);
        textView3.setTextColor(c.a(textView3.getContext(), 2131100437));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(r(10));
        textView3.setLayoutParams(layoutParams2);
        this.N = textView3;
        linearLayout2.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText("批量删除");
        textView4.setTextSize(12.0f);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        textView4.setBackground(v(-13655189, s(15.0f)));
        textView4.setLayoutParams(new LinearLayout.LayoutParams(r(72), r(30)));
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: d6.j0

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ HistoryActivity f2963c;

            {
                this.f2963c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                HistoryActivity historyActivity = this.f2963c;
                switch (i11) {
                    case 0:
                        m0 m0Var = HistoryActivity.Companion;
                        t5.j.r(historyActivity, "this$0");
                        historyActivity.finish();
                        break;
                    default:
                        m0 m0Var2 = HistoryActivity.Companion;
                        t5.j.r(historyActivity, "this$0");
                        historyActivity.w();
                        break;
                }
            }
        });
        linearLayout2.addView(textView4);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(r(10), r(4), r(10), r(4));
        linearLayout3.setVisibility(8);
        this.M = linearLayout3;
        linearLayout.addView(linearLayout3);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(r(8), r(4), r(8), r(20));
        this.L = linearLayout4;
        scrollView.addView(linearLayout4);
        linearLayout.addView(scrollView);
        setContentView(linearLayout);
        u();
    }

    public final TextView q(String str, b bVar) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        textView.setGravity(17);
        Object obj = e.f12568a;
        textView.setTextColor(c.a(this, 2131100437));
        textView.setBackground(v(335544320, s(12.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r(42), r(26));
        layoutParams.setMarginStart(r(6));
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new p(bVar, 3));
        return textView;
    }

    public final int r(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final float s(float f9) {
        return f9 * getResources().getDisplayMetrics().density;
    }

    public final void t() {
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            j.L0("toolBar");
            throw null;
        }
        linearLayout.removeAllViews();
        if (!this.O) {
            LinearLayout linearLayout2 = this.M;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                return;
            } else {
                j.L0("toolBar");
                throw null;
            }
        }
        LinearLayout linearLayout3 = this.M;
        if (linearLayout3 == null) {
            j.L0("toolBar");
            throw null;
        }
        int i9 = 0;
        linearLayout3.setVisibility(0);
        List b9 = t.b(this);
        LinearLayout linearLayout4 = this.M;
        if (linearLayout4 == null) {
            j.L0("toolBar");
            throw null;
        }
        linearLayout4.addView(x("全选", false, new n0(this, b9, i9)));
        LinearLayout linearLayout5 = this.M;
        if (linearLayout5 == null) {
            j.L0("toolBar");
            throw null;
        }
        int i10 = 1;
        linearLayout5.addView(x("清空全部", false, new n0(this, b9, i10)));
        LinearLayout linearLayout6 = this.M;
        if (linearLayout6 == null) {
            j.L0("toolBar");
            throw null;
        }
        TextView textView = new TextView(this);
        textView.setText("已选 " + this.P.size() + " 条");
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(c.a(context, 2131100437));
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textView.setGravity(17);
        linearLayout6.addView(textView);
        LinearLayout linearLayout7 = this.M;
        if (linearLayout7 == null) {
            j.L0("toolBar");
            throw null;
        }
        linearLayout7.addView(x("删除所选", true, new o0(this, i9)));
        LinearLayout linearLayout8 = this.M;
        if (linearLayout8 != null) {
            linearLayout8.addView(x("取消", false, new o0(this, i10)));
        } else {
            j.L0("toolBar");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0227, code lost:
    
        if (r4 == null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        int i9;
        int i10;
        SimpleDateFormat simpleDateFormat;
        String format;
        String format2;
        Iterator it;
        s sVar;
        LinearLayout linearLayout;
        String str;
        LinearLayout linearLayout2 = this.L;
        if (linearLayout2 == null) {
            j.L0("listWrap");
            throw null;
        }
        linearLayout2.removeAllViews();
        List b9 = t.b(this);
        TextView textView = this.N;
        if (textView == null) {
            j.L0("countText");
            throw null;
        }
        textView.setText("共 " + b9.size() + " 条");
        i9 = 17;
        i10 = 2131100437;
        if (b9.isEmpty()) {
            LinearLayout linearLayout3 = this.L;
            if (linearLayout3 == null) {
                j.L0("listWrap");
                throw null;
            }
            TextView textView2 = new TextView(this);
            textView2.setText("暂无历史纪录\n去浏览网页后这里会自动记录");
            textView2.setTextSize(13.0f);
            textView2.setGravity(17);
            Context context = textView2.getContext();
            Object obj = e.f12568a;
            textView2.setTextColor(c.a(context, 2131100437));
            textView2.setPadding(r(20), r(60), r(20), r(20));
            linearLayout3.addView(textView2);
            return;
        }
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        Calendar calendar = Calendar.getInstance();
        format = simpleDateFormat.format(new Date());
        calendar.add(6, -1);
        format2 = simpleDateFormat.format(calendar.getTime());
        it = b9.iterator();
        String str2 = "";
        while (it.hasNext()) {
            sVar = (s) it.next();
            String format3 = simpleDateFormat.format(new Date(sVar.f4175c));
            String str3 = j.f(format3, format) ? "今天" : j.f(format3, format2) ? "昨天" : "更早";
            if (!j.f(str3, str2)) {
                LinearLayout linearLayout4 = this.L;
                if (linearLayout4 == null) {
                    j.L0("listWrap");
                    throw null;
                }
                TextView textView3 = new TextView(this);
                textView3.setText("— " + str3 + " —");
                textView3.setTextSize(11.0f);
                Context context2 = textView3.getContext();
                Object obj2 = e.f12568a;
                textView3.setTextColor(c.a(context2, i10));
                textView3.setGravity(i9);
                textView3.setPadding(0, r(14), 0, r(4));
                linearLayout4.addView(textView3);
                str2 = str3;
            }
            linearLayout = this.L;
            if (linearLayout == null) {
                j.L0("listWrap");
                throw null;
            }
            long j9 = sVar.f4175c;
            Long valueOf = Long.valueOf(j9);
            String str4 = sVar.f4173a;
            f fVar = new f(str4, valueOf);
            LinearLayout linearLayout5 = new LinearLayout(this);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(16);
            Iterator it2 = it;
            SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
            String str5 = format2;
            String str6 = format;
            GradientDrawable d9 = android.support.v4.media.c.d(linearLayout5, r(8), r(8), r(8), r(8));
            d9.setCornerRadius(s(10.0f));
            Context context3 = linearLayout5.getContext();
            Object obj3 = e.f12568a;
            d9.setColor(c.a(context3, 2131100428));
            linearLayout5.setBackground(d9);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = r(4);
            linearLayout5.setLayoutParams(layoutParams);
            TextView textView4 = new TextView(this);
            LinkedHashSet linkedHashSet = this.P;
            textView4.setText(linkedHashSet.contains(fVar) ? "✓" : "");
            textView4.setTextSize(13.0f);
            textView4.setGravity(17);
            textView4.setTextColor(-1);
            textView4.setBackground(linkedHashSet.contains(fVar) ? v(-13655189, s(11.0f)) : v(570425344, s(11.0f)));
            textView4.setVisibility(this.O ? 0 : 8);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(r(22), r(22));
            layoutParams2.setMarginEnd(r(8));
            textView4.setLayoutParams(layoutParams2);
            linearLayout5.addView(textView4);
            LinearLayout linearLayout6 = new LinearLayout(this);
            linearLayout6.setOrientation(1);
            linearLayout6.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView5 = new TextView(this);
            str = sVar.f4174b;
            if (a7.n.t1(str)) {
                j.r(str4, "url");
                try {
                    str = Uri.parse(str4).getHost();
                } catch (Throwable unused) {
                }
            }
            textView5.setText(str);
            textView5.setTextSize(13.0f);
            textView5.setMaxLines(1);
            textView5.setEllipsize(TextUtils.TruncateAt.END);
            textView5.setTextColor(c.a(textView5.getContext(), 2131100436));
            linearLayout6.addView(textView5);
            TextView textView6 = new TextView(this);
            textView6.setText(new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(j9)) + " · " + str4);
            textView6.setTextSize(10.0f);
            textView6.setMaxLines(1);
            textView6.setEllipsize(TextUtils.TruncateAt.END);
            textView6.setTextColor(c.a(textView6.getContext(), 2131100437));
            textView6.setPadding(0, r(2), 0, 0);
            linearLayout6.addView(textView6);
            linearLayout5.addView(linearLayout6);
            linearLayout5.addView(q("复制", new b(this, 1, sVar)));
            linearLayout5.addView(q("删除", new b(this, 2, fVar)));
            int i11 = 0;
            linearLayout5.setOnClickListener(new k0(this, fVar, sVar, i11));
            linearLayout5.setOnLongClickListener(new l0(this, sVar, fVar, i11));
            linearLayout.addView(linearLayout5);
            i9 = 17;
            i10 = 2131100437;
            it = it2;
            simpleDateFormat = simpleDateFormat2;
            format2 = str5;
            format = str6;
        }
        return;
        str = "";
        if (a7.n.t1(str)) {
            str = "网页";
        }
        textView5.setText(str);
        textView5.setTextSize(13.0f);
        textView5.setMaxLines(1);
        textView5.setEllipsize(TextUtils.TruncateAt.END);
        textView5.setTextColor(c.a(textView5.getContext(), 2131100436));
        linearLayout6.addView(textView5);
        TextView textView62 = new TextView(this);
        textView62.setText(new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(j9)) + " · " + str4);
        textView62.setTextSize(10.0f);
        textView62.setMaxLines(1);
        textView62.setEllipsize(TextUtils.TruncateAt.END);
        textView62.setTextColor(c.a(textView62.getContext(), 2131100437));
        textView62.setPadding(0, r(2), 0, 0);
        linearLayout6.addView(textView62);
        linearLayout5.addView(linearLayout6);
        linearLayout5.addView(q("复制", new b(this, 1, sVar)));
        linearLayout5.addView(q("删除", new b(this, 2, fVar)));
        int i112 = 0;
        linearLayout5.setOnClickListener(new k0(this, fVar, sVar, i112));
        linearLayout5.setOnLongClickListener(new l0(this, sVar, fVar, i112));
        linearLayout.addView(linearLayout5);
        i9 = 17;
        i10 = 2131100437;
        it = it2;
        simpleDateFormat = simpleDateFormat2;
        format2 = str5;
        format = str6;
    }

    public final GradientDrawable v(int i9, float f9) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f9);
        gradientDrawable.setColor(i9);
        return gradientDrawable;
    }

    public final void w() {
        boolean z8 = !this.O;
        this.O = z8;
        if (!z8) {
            this.P.clear();
        }
        u();
        t();
    }

    public final TextView x(String str, boolean z8, a aVar) {
        int a9;
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        if (z8) {
            a9 = -1;
        } else {
            Context context = textView.getContext();
            Object obj = e.f12568a;
            a9 = c.a(context, 2131100436);
        }
        textView.setTextColor(a9);
        textView.setBackground(v(z8 ? -2534577 : 335544320, s(14.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, r(28));
        layoutParams.setMarginEnd(r(8));
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new p(aVar, 2));
        return textView;
    }
}
