package com.huayuanshe.app.ui;

import a7.a;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.d;
import androidx.core.widget.NestedScrollView;
import com.huayuanshe.app.data.Prefs;
import d.c;
import d6.f6;
import d6.p;
import f.n;
import g6.g;
import g6.h;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import n0.b;
import t5.j;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SettingsHomeActivity extends n {
    public static final /* synthetic */ int N = 0;
    public LinearLayout L;
    public final d M = l(new b(28, this), new c(1));

    public static final void q(SettingsHomeActivity settingsHomeActivity, String str) {
        settingsHomeActivity.getClass();
        try {
            settingsHomeActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Throwable unused) {
            Toast.makeText(settingsHomeActivity, "未找到可打开该链接的应用", 0).show();
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("设置");
        setContentView(2131558432);
        View findViewById = findViewById(2131362364);
        j.q(findViewById, "findViewById(...)");
        this.L = (LinearLayout) findViewById;
        ScrollView scrollView = (ScrollView) findViewById(2131362365);
        Object obj = e.f12568a;
        scrollView.setBackgroundColor(a0.c.a(this, 2131099684));
        LinearLayout r = r();
        int i9 = 1;
        r.setGravity(1);
        r.setPadding(u(16), u(20), u(16), u(20));
        r.setOrientation(1);
        ImageView imageView = new ImageView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(u(52), u(52));
        layoutParams.gravity = 1;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(2131230887);
        imageView.setContentDescription(getString(2131886109));
        r.addView(imageView);
        TextView textView = new TextView(this);
        textView.setText("华缘社_4.9.71_焕界Nexus.V3.0版");
        textView.setTextSize(15.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(a0.c.a(textView.getContext(), 2131100436));
        textView.setGravity(17);
        int i10 = 10;
        int i11 = 2;
        int i12 = 0;
        textView.setPadding(0, u(10), 0, u(2));
        r.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("极简网址聚合 · 为热爱网络分享的你而来");
        textView2.setTextSize(11.0f);
        textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100437));
        textView2.setGravity(17);
        r.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText("本应用由 WorkBuddy 制作完成。\n第三方站点内容责任由相应网站承担，\n请遵守所在地区法律法规合理使用。");
        textView3.setTextSize(11.0f);
        textView3.setLineSpacing(u(2), 1.0f);
        textView3.setTextColor(a0.c.a(textView3.getContext(), 2131100437));
        textView3.setGravity(17);
        int i13 = 12;
        textView3.setPadding(0, u(12), 0, 0);
        r.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText("开源许可 · 内容免责声明");
        textView4.setTextSize(12.0f);
        textView4.setTextColor(a0.c.a(textView4.getContext(), 2131099681));
        textView4.setGravity(17);
        textView4.setBackground(a0.b.b(textView4.getContext(), 2131230869));
        int i14 = 14;
        int i15 = 8;
        textView4.setPadding(u(14), u(8), u(14), u(8));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = u(10);
        textView4.setLayoutParams(layoutParams2);
        int i16 = 9;
        textView4.setOnClickListener(new j3.j(9, this));
        r.addView(textView4);
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            j.L0("col");
            throw null;
        }
        linearLayout.addView(r);
        LinearLayout linearLayout2 = this.L;
        if (linearLayout2 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout2.addView(new View(this), new LinearLayout.LayoutParams(0, u(8)));
        LinearLayout linearLayout3 = this.L;
        if (linearLayout3 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout3.addView(x("通用"));
        LinearLayout r8 = r();
        int themeMode = Prefs.INSTANCE.themeMode(this);
        r8.addView(v("🌙", "夜间模式", themeMode != 1 ? themeMode != 2 ? "跟随系统" : "夜间" : "日间", new f6(this, 11)));
        r8.addView(s());
        r8.addView(v("🧹", "清理缓存", "网页缓存 / Cookie / 图标", new f6(this, i13)));
        LinearLayout linearLayout4 = this.L;
        if (linearLayout4 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout4.addView(r8);
        LinearLayout linearLayout5 = this.L;
        if (linearLayout5 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout5.addView(x("软件"));
        LinearLayout r9 = r();
        r9.addView(v("📝", "更新日志", "历次更新点一览", new f6(this, 13)));
        r9.addView(s());
        r9.addView(v("🎨", "个性装扮", "主页壁纸 · 侧滑栏壁纸", new f6(this, i14)));
        r9.addView(s());
        r9.addView(v("🔔", "系统通知", "音乐通知栏 · 横屏壁纸", new f6(this, i12)));
        r9.addView(s());
        r9.addView(v("☁️", "备份还原", "坚果云 · 数据备份与恢复", new f6(this, i9)));
        r9.addView(s());
        r9.addView(v("🔐", "软件权限", "权限状态 · 自主开关", new f6(this, i11)));
        r9.addView(s());
        r9.addView(v("⬆️", "检查更新", "", new f6(this, 3)));
        r9.addView(s());
        r9.addView(v("🏠", "官方网站", "", new f6(this, 4)));
        r9.addView(s());
        r9.addView(v("📖", "使用教程", "", new f6(this, 5)));
        r9.addView(s());
        r9.addView(v("💬", "官方频道", "", new f6(this, 6)));
        LinearLayout linearLayout6 = this.L;
        if (linearLayout6 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout6.addView(r9);
        LinearLayout linearLayout7 = this.L;
        if (linearLayout7 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout7.addView(x("支持"));
        LinearLayout r10 = r();
        r10.addView(v("❤️", "赞赏支持", "", new f6(this, 7)));
        r10.addView(s());
        r10.addView(v("⚖️", "法律声明", "", new f6(this, i15)));
        r10.addView(s());
        r10.addView(v("🛡", "隐私政策", "", new f6(this, i16)));
        r10.addView(s());
        r10.addView(v("✉️", "问题反馈", "", new f6(this, i10)));
        LinearLayout linearLayout8 = this.L;
        if (linearLayout8 != null) {
            linearLayout8.addView(r10);
        } else {
            j.L0("col");
            throw null;
        }
    }

    public final LinearLayout r() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Context context = linearLayout.getContext();
        Object obj = e.f12568a;
        linearLayout.setBackground(a0.b.b(context, 2131230860));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public final View s() {
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, u(1));
        layoutParams.setMarginStart(u(46));
        layoutParams.setMarginEnd(u(12));
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(338307624);
        return view;
    }

    public final void t() {
        Object S;
        Bitmap decodeResource;
        Uri insert;
        try {
            decodeResource = BitmapFactory.decodeResource(getResources(), 2131231273);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", "huayuanshe_reward_qr.png");
            contentValues.put("mime_type", "image/png");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Pictures/华缘社");
            }
            insert = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (insert == null) {
            throw new IllegalStateException("insert failed".toString());
        }
        OutputStream openOutputStream = getContentResolver().openOutputStream(insert);
        S = null;
        if (openOutputStream != null) {
            try {
                Object valueOf = Boolean.valueOf(decodeResource.compress(Bitmap.CompressFormat.PNG, 100, openOutputStream));
                j.y(openOutputStream, null);
                S = valueOf;
            } finally {
            }
        }
        if (!(S instanceof g)) {
            Toast.makeText(this, "赞赏码已保存到相册 Pictures/华缘社", 1).show();
        }
        if (h.a(S) != null) {
            Toast.makeText(this, "保存失败，请截图保存赞赏码", 1).show();
        }
    }

    public final int u(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final LinearLayout v(String str, String str2, String str3, f6 f6Var) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(u(14), u(13), u(14), u(13));
        Context context = linearLayout.getContext();
        Object obj = e.f12568a;
        linearLayout.setBackground(a0.b.b(context, 2131230869));
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(17.0f);
        textView.setLayoutParams(new LinearLayout.LayoutParams(u(28), -2));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(str2);
        textView2.setTextSize(14.0f);
        textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100436));
        textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView2);
        if (!a7.n.t1(str3)) {
            TextView textView3 = new TextView(this);
            textView3.setText(str3);
            textView3.setTextSize(11.0f);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            textView3.setMaxWidth(u(140));
            textView3.setTextColor(a0.c.a(textView3.getContext(), 2131100437));
            linearLayout.addView(textView3);
        }
        TextView textView4 = new TextView(this);
        textView4.setText("›");
        textView4.setTextSize(18.0f);
        textView4.setTextColor(a0.c.a(textView4.getContext(), 2131100437));
        textView4.setPadding(u(8), 0, 0, 0);
        linearLayout.addView(textView4);
        linearLayout.setOnClickListener(new p(f6Var, 19));
        return linearLayout;
    }

    public final String w(int i9) {
        Object S;
        try {
            InputStream openRawResource = getResources().openRawResource(i9);
            j.q(openRawResource, "openRawResource(...)");
            Reader inputStreamReader = new InputStreamReader(openRawResource, a.f259a);
            S = j.w0(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (S instanceof g) {
            S = "";
        }
        return (String) S;
    }

    public final TextView x(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100437));
        textView.setPadding(u(6), u(14), u(6), u(6));
        return textView;
    }

    public final void y(String str, String str2) {
        NestedScrollView nestedScrollView = new NestedScrollView(this, null);
        TextView textView = new TextView(this);
        textView.setPadding(u(20), u(16), u(20), u(16));
        textView.setTextSize(13.0f);
        textView.setText(str2);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100436));
        nestedScrollView.addView(textView);
        f.j view = new f.j(this).setTitle(str).setView(nestedScrollView);
        view.d("我知道了", null);
        view.e();
    }
}
