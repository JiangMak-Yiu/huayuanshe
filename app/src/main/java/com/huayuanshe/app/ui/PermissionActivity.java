package com.huayuanshe.app.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.d;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.huayuanshe.app.ui.PermissionActivity;
import d.c;
import d6.h5;
import f.n;
import j5.e;
import java.util.List;
import n0.b;
import p.a;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class PermissionActivity extends n {
    public static final /* synthetic */ int O = 0;
    public LinearLayout L;
    public final d M = l(new b(26, this), new c(1));
    public final List N = e.I(new h5("🌐", "网络权限", "加载网页、搜索、音视频与书源数据（系统自动授予，无需手动开关）", null), new h5("🔔", "通知权限", "音乐播放通知栏控制、远程通知与提醒（Android 13+ 可自主关闭）", "android.permission.POST_NOTIFICATIONS"), new h5("🎵", "后台播放服务", "音沸后台播放不被系统终止（系统自动授予，关闭将影响后台音乐）", null), new h5("🔋", "保持唤醒", "后台播放与下载时防止设备休眠断流（系统自动授予）", null), new h5("💾", "存储权限", "Android 9 及以下保存图片/文件时使用（Android 10+ 无需申请）", "android.permission.WRITE_EXTERNAL_STORAGE", 28));

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("软件权限");
        ScrollView scrollView = new ScrollView(this);
        Object obj = z.e.f12568a;
        scrollView.setBackgroundColor(a0.c.a(this, 2131099684));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(q(16), q(14), q(16), q(24));
        this.L = linearLayout;
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        setContentView(scrollView);
        LinearLayout linearLayout2 = this.L;
        if (linearLayout2 == null) {
            j.L0("col");
            throw null;
        }
        TextView textView = new TextView(this);
        textView.setText("以下为华缘社运行所需的全部手机权限及用途。开关打开即发起授权，关闭将跳转系统设置页，可自主管理。");
        textView.setTextSize(11.0f);
        textView.setTextColor(a0.c.a(this, 2131100437));
        textView.setPadding(q(6), q(2), q(6), q(8));
        linearLayout2.addView(textView);
        r();
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        r();
    }

    public final int q(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void r() {
        while (true) {
            LinearLayout linearLayout = this.L;
            if (linearLayout == null) {
                j.L0("col");
                throw null;
            }
            if (linearLayout.getChildCount() <= 1) {
                int i9 = 0;
                for (Object obj : this.N) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        e.k0();
                        throw null;
                    }
                    final h5 h5Var = (h5) obj;
                    if (i9 > 0) {
                        LinearLayout linearLayout2 = this.L;
                        if (linearLayout2 == null) {
                            j.L0("col");
                            throw null;
                        }
                        View view = new View(this);
                        view.setLayoutParams(new LinearLayout.LayoutParams(-1, q(6)));
                        linearLayout2.addView(view);
                    }
                    LinearLayout linearLayout3 = new LinearLayout(this);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(16);
                    linearLayout3.setPadding(q(14), q(12), q(14), q(12));
                    Object obj2 = z.e.f12568a;
                    linearLayout3.setBackground(a0.b.b(this, 2131230860));
                    TextView textView = new TextView(this);
                    textView.setText(h5Var.f2912a);
                    textView.setTextSize(17.0f);
                    textView.setLayoutParams(new LinearLayout.LayoutParams(q(28), -2));
                    linearLayout3.addView(textView);
                    LinearLayout linearLayout4 = new LinearLayout(this);
                    linearLayout4.setOrientation(1);
                    TextView textView2 = new TextView(this);
                    Integer num = h5Var.f2916e;
                    boolean z8 = num == null || Build.VERSION.SDK_INT <= num.intValue();
                    String str = h5Var.f2913b;
                    if (!z8) {
                        str = a.d(str, "（当前系统不适用）");
                    }
                    textView2.setText(str);
                    textView2.setTextSize(14.0f);
                    textView2.setTextColor(a0.c.a(textView2.getContext(), 2131100436));
                    linearLayout4.addView(textView2);
                    TextView textView3 = new TextView(this);
                    textView3.setText(h5Var.f2914c);
                    textView3.setTextSize(11.0f);
                    textView3.setTextColor(a0.c.a(textView3.getContext(), 2131100437));
                    textView3.setPadding(0, q(3), 0, 0);
                    linearLayout4.addView(textView3);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams.setMarginEnd(q(10));
                    linearLayout3.addView(linearLayout4, layoutParams);
                    String str2 = h5Var.f2915d;
                    if (str2 == null) {
                        TextView textView4 = new TextView(this);
                        textView4.setText("已启用");
                        textView4.setTextSize(12.0f);
                        textView4.setTextColor(a0.c.a(textView4.getContext(), 2131099681));
                        linearLayout3.addView(textView4);
                    } else {
                        final MaterialSwitch materialSwitch = new MaterialSwitch(this, null);
                        boolean z9 = z.e.a(this, str2) == 0;
                        materialSwitch.setChecked(z9);
                        materialSwitch.setText(z9 ? "已开启" : "已关闭");
                        materialSwitch.setTextSize(12.0f);
                        materialSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: d6.g5
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                                int i11 = PermissionActivity.O;
                                PermissionActivity permissionActivity = PermissionActivity.this;
                                t5.j.r(permissionActivity, "this$0");
                                h5 h5Var2 = h5Var;
                                t5.j.r(h5Var2, "$item");
                                MaterialSwitch materialSwitch2 = materialSwitch;
                                t5.j.r(materialSwitch2, "$this_apply");
                                if (!z10) {
                                    Toast.makeText(permissionActivity, "请在系统设置中关闭该权限", 0).show();
                                    try {
                                        try {
                                            permissionActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + permissionActivity.getPackageName())));
                                            return;
                                        } catch (Throwable unused) {
                                            Toast.makeText(permissionActivity, "无法打开系统设置", 0).show();
                                            return;
                                        }
                                    } catch (Throwable unused2) {
                                        permissionActivity.startActivity(new Intent("android.settings.APPLICATION_SETTINGS"));
                                        return;
                                    }
                                }
                                String str3 = h5Var2.f2915d;
                                boolean z11 = true;
                                if (z.e.a(permissionActivity, str3) == 0) {
                                    permissionActivity.r();
                                    return;
                                }
                                Integer num2 = h5Var2.f2916e;
                                if (num2 != null && Build.VERSION.SDK_INT > num2.intValue()) {
                                    z11 = false;
                                }
                                if (!z11) {
                                    materialSwitch2.setChecked(false);
                                    Toast.makeText(permissionActivity, "当前系统版本无需此权限", 0).show();
                                    return;
                                }
                                permissionActivity.M.c(str3);
                                Toast.makeText(permissionActivity, "请在弹窗中允许「" + h5Var2.f2913b + "」", 0).show();
                            }
                        });
                        linearLayout3.addView(materialSwitch);
                    }
                    LinearLayout linearLayout5 = this.L;
                    if (linearLayout5 == null) {
                        j.L0("col");
                        throw null;
                    }
                    linearLayout5.addView(linearLayout3);
                    i9 = i10;
                }
                return;
            }
            LinearLayout linearLayout6 = this.L;
            if (linearLayout6 == null) {
                j.L0("col");
                throw null;
            }
            linearLayout6.removeViewAt(linearLayout6.getChildCount() - 1);
        }
    }
}
