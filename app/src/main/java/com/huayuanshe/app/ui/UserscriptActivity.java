package com.huayuanshe.app.ui;

import a0.c;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import c7.d;
import d6.k6;
import d6.l6;
import d6.p;
import e6.i1;
import e6.j1;
import e6.k1;
import f.n;
import g6.h;
import g6.u;
import h6.m;
import j3.j;
import java.util.List;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class UserscriptActivity extends n {
    public static final /* synthetic */ int N = 0;
    public LinearLayout L;
    public TextView M;

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Object obj = e.f12568a;
        linearLayout.setBackgroundColor(c.a(this, 2131099684));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(q(6), q(8), q(10), q(4));
        TextView textView = new TextView(this);
        textView.setText("←");
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(c.a(textView.getContext(), 2131100436));
        textView.setLayoutParams(new LinearLayout.LayoutParams(q(30), q(30)));
        textView.setOnClickListener(new j(10, this));
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("🐵 油猴脚本");
        textView2.setTextSize(16.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setTextColor(c.a(textView2.getContext(), 2131100436));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(q(6));
        textView2.setLayoutParams(layoutParams);
        linearLayout2.addView(textView2);
        linearLayout2.addView(u("获取脚本", new k6(this, 0)));
        linearLayout2.addView(u("＋ 安装", new k6(this, 1)));
        linearLayout.addView(linearLayout2);
        TextView textView3 = new TextView(this);
        textView3.setText("脚本按 @match/@include 匹配网址后自动注入；支持 GM_addStyle / GM_getValue / GM_xmlhttpRequest 等常用 API。");
        textView3.setTextSize(10.0f);
        textView3.setTextColor(c.a(textView3.getContext(), 2131100437));
        textView3.setPadding(q(12), q(6), q(12), q(2));
        linearLayout.addView(textView3);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(q(8), q(4), q(8), q(20));
        this.L = linearLayout3;
        scrollView.addView(linearLayout3);
        linearLayout.addView(scrollView);
        TextView textView4 = new TextView(this);
        textView4.setText("还没有安装脚本\n点右上「获取脚本」去脚本站挑选，\n或「＋ 安装」粘贴脚本代码");
        textView4.setTextSize(13.0f);
        textView4.setGravity(17);
        textView4.setTextColor(c.a(textView4.getContext(), 2131100437));
        textView4.setPadding(q(20), q(60), q(20), q(20));
        this.M = textView4;
        LinearLayout linearLayout4 = this.L;
        if (linearLayout4 == null) {
            t5.j.L0("listWrap");
            throw null;
        }
        linearLayout4.addView(textView4);
        setContentView(linearLayout);
        s();
    }

    public final int q(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void r(String str) {
        Object S;
        try {
            j1 a9 = k1.a(this, str);
            s();
            Toast.makeText(this, "已安装「" + a9.f4095a + "」", 0).show();
            S = u.f5284a;
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (h.a(S) != null) {
            Toast.makeText(this, "脚本解析失败，请检查代码", 0).show();
        }
    }

    public final void s() {
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            t5.j.L0("listWrap");
            throw null;
        }
        linearLayout.removeAllViews();
        List<j1> b9 = k1.b(this);
        TextView textView = this.M;
        if (textView == null) {
            t5.j.L0("emptyHint");
            throw null;
        }
        int i9 = 8;
        int i10 = 0;
        textView.setVisibility(b9.isEmpty() ? 0 : 8);
        for (j1 j1Var : b9) {
            LinearLayout linearLayout2 = this.L;
            if (linearLayout2 == null) {
                t5.j.L0("listWrap");
                throw null;
            }
            i1 u02 = d.u0(j1Var.f4096b);
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(1);
            GradientDrawable d9 = android.support.v4.media.c.d(linearLayout3, q(10), q(i9), q(10), q(i9));
            d9.setCornerRadius(getResources().getDisplayMetrics().density * 10.0f);
            Context context = linearLayout3.getContext();
            Object obj = e.f12568a;
            d9.setColor(c.a(context, 2131100428));
            linearLayout3.setBackground(d9);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = q(6);
            linearLayout3.setLayoutParams(layoutParams);
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(16);
            TextView textView2 = new TextView(this);
            textView2.setText(j1Var.f4095a);
            textView2.setTextSize(13.0f);
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setTypeface(textView2.getTypeface(), 1);
            boolean z8 = j1Var.f4097c;
            textView2.setTextColor(z8 ? c.a(textView2.getContext(), 2131100436) : c.a(textView2.getContext(), 2131100437));
            textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout4.addView(textView2);
            TextView textView3 = new TextView(this);
            textView3.setText(z8 ? "已启用" : "已停用");
            textView3.setTextSize(11.0f);
            textView3.setGravity(17);
            textView3.setTextColor(-1);
            int i11 = z8 ? -13655189 : 1719700101;
            float f9 = getResources().getDisplayMetrics().density * 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(f9);
            gradientDrawable.setColor(i11);
            textView3.setBackground(gradientDrawable);
            textView3.setLayoutParams(new LinearLayout.LayoutParams(q(56), q(24)));
            textView3.setOnClickListener(new d6.c(this, 15, j1Var));
            linearLayout4.addView(textView3);
            linearLayout3.addView(linearLayout4);
            TextView textView4 = new TextView(this);
            StringBuilder sb = new StringBuilder();
            String str = u02.f4082b;
            if (!a7.n.t1(str)) {
                sb.append(str);
            }
            if (!u02.f4084d.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append("匹配：".concat(m.B0(u02.f4084d, "、", null, null, null, 62)));
            }
            String sb2 = sb.toString();
            t5.j.q(sb2, "toString(...)");
            if (a7.n.t1(sb2)) {
                sb2 = "（无元数据，将全站注入）";
            }
            textView4.setText(sb2);
            textView4.setTextSize(10.0f);
            textView4.setTextColor(c.a(textView4.getContext(), 2131100437));
            textView4.setPadding(0, q(4), 0, 0);
            linearLayout3.addView(textView4);
            LinearLayout linearLayout5 = new LinearLayout(this);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(8388629);
            linearLayout5.addView(t("编辑", false, new l6(this, j1Var, i10)));
            linearLayout5.addView(t("删除", true, new l6(this, j1Var, 1)));
            linearLayout3.addView(linearLayout5);
            linearLayout2.addView(linearLayout3);
            i9 = 8;
        }
    }

    public final TextView t(String str, boolean z8, l6 l6Var) {
        int a9;
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        textView.setGravity(17);
        if (z8) {
            a9 = -1;
        } else {
            Context context = textView.getContext();
            Object obj = e.f12568a;
            a9 = c.a(context, 2131100437);
        }
        textView.setTextColor(a9);
        int i9 = z8 ? -2534577 : 335544320;
        float f9 = 12.0f * getResources().getDisplayMetrics().density;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f9);
        gradientDrawable.setColor(i9);
        textView.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(q(48), q(24));
        layoutParams.setMarginStart(q(6));
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new p(l6Var, 21));
        return textView;
    }

    public final TextView u(String str, k6 k6Var) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(-1);
        float f9 = 15.0f * getResources().getDisplayMetrics().density;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f9);
        gradientDrawable.setColor(-14717092);
        textView.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, q(30));
        layoutParams.setMarginStart(q(8));
        textView.setLayoutParams(layoutParams);
        textView.setPadding(q(10), 0, q(10), 0);
        textView.setOnClickListener(new p(k6Var, 20));
        return textView;
    }
}
