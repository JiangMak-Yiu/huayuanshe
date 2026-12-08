package com.huayuanshe.app.ui;

import a6.b;
import a7.l;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.d;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.j0;
import c7.t;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.huayuanshe.app.data.Prefs;
import com.huayuanshe.app.data.SiteRepository;
import com.huayuanshe.app.ui.SettingsActivity;
import d.c;
import d6.d6;
import d6.w5;
import e4.b0;
import e6.q;
import f.k;
import f.n;
import f4.e0;
import f4.h0;
import f4.o;
import g6.g;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p.a;
import q7.u;
import q7.v;
import r6.i;
import t5.j;
import y4.e;
import z6.f;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SettingsActivity extends n {
    public static final /* synthetic */ int S = 0;
    public b L;
    public SiteRepository M;
    public final d6 N;
    public final d O;
    public final d P;
    public final d Q;
    public final v R;

    public SettingsActivity() {
        final int i9 = 0;
        this.N = new d6(this, i9);
        final int i10 = 1;
        this.O = l(new androidx.activity.result.b(this) { // from class: d6.x5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SettingsActivity f3297c;

            {
                this.f3297c = this;
            }

            @Override // androidx.activity.result.b
            public final void e(Object obj) {
                String str;
                SiteRepository siteRepository;
                String str2;
                a6.b bVar;
                Object obj2 = g6.u.f5284a;
                int i11 = i9;
                SettingsActivity settingsActivity = this.f3297c;
                switch (i11) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i12 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        t5.j.n(bool);
                        if (bool.booleanValue()) {
                            settingsActivity.q(true);
                            return;
                        }
                        return;
                    case 1:
                        Uri uri = (Uri) obj;
                        int i13 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        if (uri != null) {
                            try {
                                OutputStream openOutputStream = settingsActivity.getContentResolver().openOutputStream(uri);
                                if (openOutputStream != null) {
                                    try {
                                        SiteRepository siteRepository2 = settingsActivity.M;
                                        if (siteRepository2 == null) {
                                            t5.j.L0("repo");
                                            throw null;
                                        }
                                        byte[] bytes = siteRepository2.exportJson().getBytes(a7.a.f259a);
                                        t5.j.q(bytes, "getBytes(...)");
                                        openOutputStream.write(bytes);
                                        t5.j.y(openOutputStream, null);
                                    } finally {
                                    }
                                }
                                bVar = settingsActivity.L;
                            } catch (Throwable th) {
                                obj2 = v0.j.S(th);
                            }
                            if (bVar == null) {
                                t5.j.L0("b");
                                throw null;
                            }
                            TextView textView = bVar.J;
                            SiteRepository siteRepository3 = settingsActivity.M;
                            if (siteRepository3 == null) {
                                t5.j.L0("repo");
                                throw null;
                            }
                            textView.setText("已导出 " + siteRepository3.userCount() + " 个站点");
                            Throwable a9 = g6.h.a(obj2);
                            if (a9 != null) {
                                a6.b bVar2 = settingsActivity.L;
                                if (bVar2 == null) {
                                    t5.j.L0("b");
                                    throw null;
                                }
                                bVar2.J.setText(p.a.i("导出失败：", a9.getMessage()));
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        Uri uri2 = (Uri) obj;
                        int i14 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        if (uri2 != null) {
                            try {
                                InputStream openInputStream = settingsActivity.getContentResolver().openInputStream(uri2);
                                if (openInputStream != null) {
                                    try {
                                        str = new String(v0.j.t0(openInputStream), a7.a.f259a);
                                        t5.j.y(openInputStream, null);
                                    } finally {
                                    }
                                } else {
                                    str = "";
                                }
                                siteRepository = settingsActivity.M;
                            } catch (Throwable th2) {
                                obj2 = v0.j.S(th2);
                            }
                            if (siteRepository == null) {
                                t5.j.L0("repo");
                                throw null;
                            }
                            int importJson = siteRepository.importJson(str);
                            a6.b bVar3 = settingsActivity.L;
                            if (bVar3 == null) {
                                t5.j.L0("b");
                                throw null;
                            }
                            TextView textView2 = bVar3.J;
                            if (importJson >= 0) {
                                str2 = "导入完成，新增 " + importJson + " 个站点";
                            } else {
                                str2 = "JSON 解析失败";
                            }
                            textView2.setText(str2);
                            Throwable a10 = g6.h.a(obj2);
                            if (a10 != null) {
                                a6.b bVar4 = settingsActivity.L;
                                if (bVar4 == null) {
                                    t5.j.L0("b");
                                    throw null;
                                }
                                bVar4.J.setText(p.a.i("导入失败：", a10.getMessage()));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new c(i10));
        this.P = l(new androidx.activity.result.b(this) { // from class: d6.x5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SettingsActivity f3297c;

            {
                this.f3297c = this;
            }

            @Override // androidx.activity.result.b
            public final void e(Object obj) {
                String str;
                SiteRepository siteRepository;
                String str2;
                a6.b bVar;
                Object obj2 = g6.u.f5284a;
                int i11 = i10;
                SettingsActivity settingsActivity = this.f3297c;
                switch (i11) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i12 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        t5.j.n(bool);
                        if (bool.booleanValue()) {
                            settingsActivity.q(true);
                            return;
                        }
                        return;
                    case 1:
                        Uri uri = (Uri) obj;
                        int i13 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        if (uri != null) {
                            try {
                                OutputStream openOutputStream = settingsActivity.getContentResolver().openOutputStream(uri);
                                if (openOutputStream != null) {
                                    try {
                                        SiteRepository siteRepository2 = settingsActivity.M;
                                        if (siteRepository2 == null) {
                                            t5.j.L0("repo");
                                            throw null;
                                        }
                                        byte[] bytes = siteRepository2.exportJson().getBytes(a7.a.f259a);
                                        t5.j.q(bytes, "getBytes(...)");
                                        openOutputStream.write(bytes);
                                        t5.j.y(openOutputStream, null);
                                    } finally {
                                    }
                                }
                                bVar = settingsActivity.L;
                            } catch (Throwable th) {
                                obj2 = v0.j.S(th);
                            }
                            if (bVar == null) {
                                t5.j.L0("b");
                                throw null;
                            }
                            TextView textView = bVar.J;
                            SiteRepository siteRepository3 = settingsActivity.M;
                            if (siteRepository3 == null) {
                                t5.j.L0("repo");
                                throw null;
                            }
                            textView.setText("已导出 " + siteRepository3.userCount() + " 个站点");
                            Throwable a9 = g6.h.a(obj2);
                            if (a9 != null) {
                                a6.b bVar2 = settingsActivity.L;
                                if (bVar2 == null) {
                                    t5.j.L0("b");
                                    throw null;
                                }
                                bVar2.J.setText(p.a.i("导出失败：", a9.getMessage()));
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        Uri uri2 = (Uri) obj;
                        int i14 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        if (uri2 != null) {
                            try {
                                InputStream openInputStream = settingsActivity.getContentResolver().openInputStream(uri2);
                                if (openInputStream != null) {
                                    try {
                                        str = new String(v0.j.t0(openInputStream), a7.a.f259a);
                                        t5.j.y(openInputStream, null);
                                    } finally {
                                    }
                                } else {
                                    str = "";
                                }
                                siteRepository = settingsActivity.M;
                            } catch (Throwable th2) {
                                obj2 = v0.j.S(th2);
                            }
                            if (siteRepository == null) {
                                t5.j.L0("repo");
                                throw null;
                            }
                            int importJson = siteRepository.importJson(str);
                            a6.b bVar3 = settingsActivity.L;
                            if (bVar3 == null) {
                                t5.j.L0("b");
                                throw null;
                            }
                            TextView textView2 = bVar3.J;
                            if (importJson >= 0) {
                                str2 = "导入完成，新增 " + importJson + " 个站点";
                            } else {
                                str2 = "JSON 解析失败";
                            }
                            textView2.setText(str2);
                            Throwable a10 = g6.h.a(obj2);
                            if (a10 != null) {
                                a6.b bVar4 = settingsActivity.L;
                                if (bVar4 == null) {
                                    t5.j.L0("b");
                                    throw null;
                                }
                                bVar4.J.setText(p.a.i("导入失败：", a10.getMessage()));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new d.b());
        final int i11 = 2;
        this.Q = l(new androidx.activity.result.b(this) { // from class: d6.x5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SettingsActivity f3297c;

            {
                this.f3297c = this;
            }

            @Override // androidx.activity.result.b
            public final void e(Object obj) {
                String str;
                SiteRepository siteRepository;
                String str2;
                a6.b bVar;
                Object obj2 = g6.u.f5284a;
                int i112 = i11;
                SettingsActivity settingsActivity = this.f3297c;
                switch (i112) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i12 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        t5.j.n(bool);
                        if (bool.booleanValue()) {
                            settingsActivity.q(true);
                            return;
                        }
                        return;
                    case 1:
                        Uri uri = (Uri) obj;
                        int i13 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        if (uri != null) {
                            try {
                                OutputStream openOutputStream = settingsActivity.getContentResolver().openOutputStream(uri);
                                if (openOutputStream != null) {
                                    try {
                                        SiteRepository siteRepository2 = settingsActivity.M;
                                        if (siteRepository2 == null) {
                                            t5.j.L0("repo");
                                            throw null;
                                        }
                                        byte[] bytes = siteRepository2.exportJson().getBytes(a7.a.f259a);
                                        t5.j.q(bytes, "getBytes(...)");
                                        openOutputStream.write(bytes);
                                        t5.j.y(openOutputStream, null);
                                    } finally {
                                    }
                                }
                                bVar = settingsActivity.L;
                            } catch (Throwable th) {
                                obj2 = v0.j.S(th);
                            }
                            if (bVar == null) {
                                t5.j.L0("b");
                                throw null;
                            }
                            TextView textView = bVar.J;
                            SiteRepository siteRepository3 = settingsActivity.M;
                            if (siteRepository3 == null) {
                                t5.j.L0("repo");
                                throw null;
                            }
                            textView.setText("已导出 " + siteRepository3.userCount() + " 个站点");
                            Throwable a9 = g6.h.a(obj2);
                            if (a9 != null) {
                                a6.b bVar2 = settingsActivity.L;
                                if (bVar2 == null) {
                                    t5.j.L0("b");
                                    throw null;
                                }
                                bVar2.J.setText(p.a.i("导出失败：", a9.getMessage()));
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        Uri uri2 = (Uri) obj;
                        int i14 = SettingsActivity.S;
                        t5.j.r(settingsActivity, "this$0");
                        if (uri2 != null) {
                            try {
                                InputStream openInputStream = settingsActivity.getContentResolver().openInputStream(uri2);
                                if (openInputStream != null) {
                                    try {
                                        str = new String(v0.j.t0(openInputStream), a7.a.f259a);
                                        t5.j.y(openInputStream, null);
                                    } finally {
                                    }
                                } else {
                                    str = "";
                                }
                                siteRepository = settingsActivity.M;
                            } catch (Throwable th2) {
                                obj2 = v0.j.S(th2);
                            }
                            if (siteRepository == null) {
                                t5.j.L0("repo");
                                throw null;
                            }
                            int importJson = siteRepository.importJson(str);
                            a6.b bVar3 = settingsActivity.L;
                            if (bVar3 == null) {
                                t5.j.L0("b");
                                throw null;
                            }
                            TextView textView2 = bVar3.J;
                            if (importJson >= 0) {
                                str2 = "导入完成，新增 " + importJson + " 个站点";
                            } else {
                                str2 = "JSON 解析失败";
                            }
                            textView2.setText(str2);
                            Throwable a10 = g6.h.a(obj2);
                            if (a10 != null) {
                                a6.b bVar4 = settingsActivity.L;
                                if (bVar4 == null) {
                                    t5.j.L0("b");
                                    throw null;
                                }
                                bVar4.J.setText(p.a.i("导入失败：", a10.getMessage()));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new c(i9));
        u uVar = new u();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        uVar.a(10L, timeUnit);
        uVar.b(10L, timeUnit);
        this.R = new v(uVar);
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i9 = 0;
        View inflate = getLayoutInflater().inflate(2131558431, (ViewGroup) null, false);
        int i10 = 2131361894;
        TextView textView = (TextView) j.P(inflate, 2131361894);
        if (textView != null) {
            i10 = 2131361895;
            ImageButton imageButton = (ImageButton) j.P(inflate, 2131361895);
            if (imageButton != null) {
                i10 = 2131361898;
                MaterialButton materialButton = (MaterialButton) j.P(inflate, 2131361898);
                if (materialButton != null) {
                    i10 = 2131361899;
                    MaterialButton materialButton2 = (MaterialButton) j.P(inflate, 2131361899);
                    if (materialButton2 != null) {
                        i10 = 2131361900;
                        MaterialButton materialButton3 = (MaterialButton) j.P(inflate, 2131361900);
                        if (materialButton3 != null) {
                            i10 = 2131361901;
                            MaterialButton materialButton4 = (MaterialButton) j.P(inflate, 2131361901);
                            if (materialButton4 != null) {
                                i10 = 2131361902;
                                TextView textView2 = (TextView) j.P(inflate, 2131361902);
                                if (textView2 != null) {
                                    i10 = 2131361905;
                                    TextView textView3 = (TextView) j.P(inflate, 2131361905);
                                    if (textView3 != null) {
                                        i10 = 2131361909;
                                        MaterialButton materialButton5 = (MaterialButton) j.P(inflate, 2131361909);
                                        if (materialButton5 != null) {
                                            i10 = 2131361912;
                                            MaterialButton materialButton6 = (MaterialButton) j.P(inflate, 2131361912);
                                            if (materialButton6 != null) {
                                                i10 = 2131361913;
                                                TextView textView4 = (TextView) j.P(inflate, 2131361913);
                                                if (textView4 != null) {
                                                    i10 = 2131361914;
                                                    TextView textView5 = (TextView) j.P(inflate, 2131361914);
                                                    if (textView5 != null) {
                                                        i10 = 2131361922;
                                                        MaterialButton materialButton7 = (MaterialButton) j.P(inflate, 2131361922);
                                                        if (materialButton7 != null) {
                                                            i10 = 2131361923;
                                                            TextView textView6 = (TextView) j.P(inflate, 2131361923);
                                                            if (textView6 != null) {
                                                                i10 = 2131361924;
                                                                TextView textView7 = (TextView) j.P(inflate, 2131361924);
                                                                if (textView7 != null) {
                                                                    i10 = 2131361933;
                                                                    TextView textView8 = (TextView) j.P(inflate, 2131361933);
                                                                    if (textView8 != null) {
                                                                        i10 = 2131361934;
                                                                        if (((MaterialButton) j.P(inflate, 2131361934)) != null) {
                                                                            i10 = 2131361935;
                                                                            if (((MaterialButton) j.P(inflate, 2131361935)) != null) {
                                                                                if (((MaterialButton) j.P(inflate, 2131361936)) != null) {
                                                                                    int i11 = 2131361940;
                                                                                    MaterialButton materialButton8 = (MaterialButton) j.P(inflate, 2131361940);
                                                                                    if (materialButton8 != null) {
                                                                                        i11 = 2131361942;
                                                                                        MaterialButton materialButton9 = (MaterialButton) j.P(inflate, 2131361942);
                                                                                        if (materialButton9 != null) {
                                                                                            i11 = 2131361944;
                                                                                            MaterialButton materialButton10 = (MaterialButton) j.P(inflate, 2131361944);
                                                                                            if (materialButton10 != null) {
                                                                                                i11 = 2131361948;
                                                                                                if (((MaterialButton) j.P(inflate, 2131361948)) != null) {
                                                                                                    i11 = 2131361949;
                                                                                                    if (((MaterialButton) j.P(inflate, 2131361949)) != null) {
                                                                                                        i11 = 2131361950;
                                                                                                        if (((MaterialButton) j.P(inflate, 2131361950)) != null) {
                                                                                                            i11 = 2131361951;
                                                                                                            TextView textView9 = (TextView) j.P(inflate, 2131361951);
                                                                                                            if (textView9 != null) {
                                                                                                                i11 = 2131361956;
                                                                                                                MaterialButton materialButton11 = (MaterialButton) j.P(inflate, 2131361956);
                                                                                                                if (materialButton11 != null) {
                                                                                                                    i11 = 2131362048;
                                                                                                                    TextInputEditText textInputEditText = (TextInputEditText) j.P(inflate, 2131362048);
                                                                                                                    if (textInputEditText != null) {
                                                                                                                        i11 = 2131362049;
                                                                                                                        TextInputEditText textInputEditText2 = (TextInputEditText) j.P(inflate, 2131362049);
                                                                                                                        if (textInputEditText2 != null) {
                                                                                                                            i11 = 2131362051;
                                                                                                                            TextInputEditText textInputEditText3 = (TextInputEditText) j.P(inflate, 2131362051);
                                                                                                                            if (textInputEditText3 != null) {
                                                                                                                                i11 = 2131362053;
                                                                                                                                TextInputEditText textInputEditText4 = (TextInputEditText) j.P(inflate, 2131362053);
                                                                                                                                if (textInputEditText4 != null) {
                                                                                                                                    i11 = 2131362408;
                                                                                                                                    SwitchCompat switchCompat = (SwitchCompat) j.P(inflate, 2131362408);
                                                                                                                                    if (switchCompat != null) {
                                                                                                                                        i11 = 2131362409;
                                                                                                                                        MaterialSwitch materialSwitch = (MaterialSwitch) j.P(inflate, 2131362409);
                                                                                                                                        if (materialSwitch != null) {
                                                                                                                                            i11 = 2131362410;
                                                                                                                                            MaterialSwitch materialSwitch2 = (MaterialSwitch) j.P(inflate, 2131362410);
                                                                                                                                            if (materialSwitch2 != null) {
                                                                                                                                                i11 = 2131362446;
                                                                                                                                                TextInputLayout textInputLayout = (TextInputLayout) j.P(inflate, 2131362446);
                                                                                                                                                if (textInputLayout != null) {
                                                                                                                                                    i11 = 2131362453;
                                                                                                                                                    MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) j.P(inflate, 2131362453);
                                                                                                                                                    if (materialButtonToggleGroup != null) {
                                                                                                                                                        i11 = 2131362454;
                                                                                                                                                        MaterialButtonToggleGroup materialButtonToggleGroup2 = (MaterialButtonToggleGroup) j.P(inflate, 2131362454);
                                                                                                                                                        if (materialButtonToggleGroup2 != null) {
                                                                                                                                                            i11 = 2131362467;
                                                                                                                                                            TextView textView10 = (TextView) j.P(inflate, 2131362467);
                                                                                                                                                            if (textView10 != null) {
                                                                                                                                                                i11 = 2131362468;
                                                                                                                                                                TextView textView11 = (TextView) j.P(inflate, 2131362468);
                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                    i11 = 2131362469;
                                                                                                                                                                    TextView textView12 = (TextView) j.P(inflate, 2131362469);
                                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                                        i11 = 2131362471;
                                                                                                                                                                        TextView textView13 = (TextView) j.P(inflate, 2131362471);
                                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                                            i11 = 2131362472;
                                                                                                                                                                            TextView textView14 = (TextView) j.P(inflate, 2131362472);
                                                                                                                                                                            if (textView14 != null) {
                                                                                                                                                                                i11 = 2131362473;
                                                                                                                                                                                TextView textView15 = (TextView) j.P(inflate, 2131362473);
                                                                                                                                                                                if (textView15 != null) {
                                                                                                                                                                                    i11 = 2131362484;
                                                                                                                                                                                    TextView textView16 = (TextView) j.P(inflate, 2131362484);
                                                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                                                        i11 = 2131362487;
                                                                                                                                                                                        TextView textView17 = (TextView) j.P(inflate, 2131362487);
                                                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                                                            i11 = 2131362488;
                                                                                                                                                                                            TextView textView18 = (TextView) j.P(inflate, 2131362488);
                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                i11 = 2131362500;
                                                                                                                                                                                                TextView textView19 = (TextView) j.P(inflate, 2131362500);
                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                    i11 = 2131362506;
                                                                                                                                                                                                    TextView textView20 = (TextView) j.P(inflate, 2131362506);
                                                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                                                        LinearLayout linearLayout = (LinearLayout) inflate;
                                                                                                                                                                                                        this.L = new b(linearLayout, textView, imageButton, materialButton, materialButton2, materialButton3, materialButton4, textView2, textView3, materialButton5, materialButton6, textView4, textView5, materialButton7, textView6, textView7, textView8, materialButton8, materialButton9, materialButton10, textView9, materialButton11, textInputEditText, textInputEditText2, textInputEditText3, textInputEditText4, switchCompat, materialSwitch, materialSwitch2, textInputLayout, materialButtonToggleGroup, materialButtonToggleGroup2, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20);
                                                                                                                                                                                                        setContentView(linearLayout);
                                                                                                                                                                                                        this.M = SiteRepository.Companion.get(this);
                                                                                                                                                                                                        b bVar = this.L;
                                                                                                                                                                                                        if (bVar == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar.f200b.setOnClickListener(new w5(this, i9));
                                                                                                                                                                                                        b bVar2 = this.L;
                                                                                                                                                                                                        if (bVar2 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Prefs prefs = Prefs.INSTANCE;
                                                                                                                                                                                                        bVar2.B.setChecked(prefs.notifyEnabled(this));
                                                                                                                                                                                                        b bVar3 = this.L;
                                                                                                                                                                                                        if (bVar3 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        final int i12 = 2;
                                                                                                                                                                                                        bVar3.B.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: d6.z5

                                                                                                                                                                                                            /* renamed from: b, reason: collision with root package name */
                                                                                                                                                                                                            public final /* synthetic */ SettingsActivity f3339b;

                                                                                                                                                                                                            {
                                                                                                                                                                                                                this.f3339b = this;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                                                                                                                                                                                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                                                                                                                                                                                                                switch (i12) {
                                                                                                                                                                                                                    case 0:
                                                                                                                                                                                                                        int i13 = SettingsActivity.S;
                                                                                                                                                                                                                        SettingsActivity settingsActivity = this.f3339b;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        Prefs.INSTANCE.setDesktopUaDefault(settingsActivity, z8);
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    case 1:
                                                                                                                                                                                                                        int i14 = SettingsActivity.S;
                                                                                                                                                                                                                        SettingsActivity settingsActivity2 = this.f3339b;
                                                                                                                                                                                                                        t5.j.r(settingsActivity2, "this$0");
                                                                                                                                                                                                                        Prefs.INSTANCE.set(settingsActivity2, "cache_auto_clean", z8 ? "1" : "0");
                                                                                                                                                                                                                        Toast.makeText(settingsActivity2, z8 ? "已开启：每 7 天启动时自动清理缓存" : "已关闭自动清理", 0).show();
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        SettingsActivity settingsActivity3 = this.f3339b;
                                                                                                                                                                                                                        int i15 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity3, "this$0");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            if (!(d3.g.f2636d && !d3.g.f2637e)) {
                                                                                                                                                                                                                                a6.b bVar4 = settingsActivity3.L;
                                                                                                                                                                                                                                if (bVar4 == null) {
                                                                                                                                                                                                                                    t5.j.L0("b");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                bVar4.B.setChecked(false);
                                                                                                                                                                                                                                Toast.makeText(settingsActivity3, "签名/完整性校验未通过，通知功能已停用", 1).show();
                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        settingsActivity3.q(z8);
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        });
                                                                                                                                                                                                        b bVar4 = this.L;
                                                                                                                                                                                                        if (bVar4 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar4.f220w.setText(prefs.notifyEndpoint(this));
                                                                                                                                                                                                        b bVar5 = this.L;
                                                                                                                                                                                                        if (bVar5 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar5.f222y.setText(prefs.notifyToken(this));
                                                                                                                                                                                                        b bVar6 = this.L;
                                                                                                                                                                                                        if (bVar6 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar6.f221x.setText(String.valueOf(prefs.notifyIntervalMin(this)));
                                                                                                                                                                                                        String notifyProvider = prefs.notifyProvider(this);
                                                                                                                                                                                                        final int i13 = 1;
                                                                                                                                                                                                        if (j.f(notifyProvider, "http_json")) {
                                                                                                                                                                                                            b bVar7 = this.L;
                                                                                                                                                                                                            if (bVar7 == null) {
                                                                                                                                                                                                                j.L0("b");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bVar7.D.b(2131361935, true);
                                                                                                                                                                                                        } else if (j.f(notifyProvider, "weiyun_api")) {
                                                                                                                                                                                                            b bVar8 = this.L;
                                                                                                                                                                                                            if (bVar8 == null) {
                                                                                                                                                                                                                j.L0("b");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bVar8.D.b(2131361934, true);
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            b bVar9 = this.L;
                                                                                                                                                                                                            if (bVar9 == null) {
                                                                                                                                                                                                                j.L0("b");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bVar9.D.b(2131361936, true);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        b bVar10 = this.L;
                                                                                                                                                                                                        if (bVar10 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        boolean f9 = j.f(prefs.notifyProvider(this), "weiyun_api");
                                                                                                                                                                                                        int i14 = 8;
                                                                                                                                                                                                        bVar10.C.setVisibility(f9 ? 0 : 8);
                                                                                                                                                                                                        b bVar11 = this.L;
                                                                                                                                                                                                        if (bVar11 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar11.D.f2280i.add(new e(this) { // from class: d6.y5

                                                                                                                                                                                                            /* renamed from: b, reason: collision with root package name */
                                                                                                                                                                                                            public final /* synthetic */ SettingsActivity f3319b;

                                                                                                                                                                                                            {
                                                                                                                                                                                                                this.f3319b = this;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            @Override // y4.e
                                                                                                                                                                                                            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup3, boolean z8) {
                                                                                                                                                                                                                int i15 = i13;
                                                                                                                                                                                                                SettingsActivity settingsActivity = this.f3319b;
                                                                                                                                                                                                                switch (i15) {
                                                                                                                                                                                                                    case 0:
                                                                                                                                                                                                                        int i16 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            a6.b bVar12 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar12 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            int checkedButtonId = bVar12.E.getCheckedButtonId();
                                                                                                                                                                                                                            int i17 = -1;
                                                                                                                                                                                                                            int i18 = checkedButtonId == 2131361949 ? 1 : checkedButtonId == 2131361948 ? 2 : -1;
                                                                                                                                                                                                                            Prefs.INSTANCE.setThemeMode(settingsActivity, i18);
                                                                                                                                                                                                                            if (i18 == 1) {
                                                                                                                                                                                                                                i17 = 1;
                                                                                                                                                                                                                            } else if (i18 == 2) {
                                                                                                                                                                                                                                i17 = 2;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            f.s.m(i17);
                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        int i19 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        t5.j.r(materialButtonToggleGroup3, "<anonymous parameter 0>");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            a6.b bVar13 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar13 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            int checkedButtonId2 = bVar13.D.getCheckedButtonId();
                                                                                                                                                                                                                            String str = checkedButtonId2 == 2131361935 ? "http_json" : checkedButtonId2 == 2131361934 ? "weiyun_api" : "weiyun_direct";
                                                                                                                                                                                                                            Prefs.INSTANCE.setNotifyProvider(settingsActivity, str);
                                                                                                                                                                                                                            a6.b bVar14 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar14 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            bVar14.C.setVisibility(t5.j.f(str, "weiyun_api") ? 0 : 8);
                                                                                                                                                                                                                            a6.b bVar15 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar15 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            bVar15.f220w.setHint(t5.j.f(str, "http_json") ? "静态 JSON 地址（GitHub raw / Gitee raw / 自建）" : t5.j.f(str, "weiyun_api") ? "微云开放接口地址" : "腾讯微云分享直链");
                                                                                                                                                                                                                            settingsActivity.t();
                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        });
                                                                                                                                                                                                        int i15 = 3;
                                                                                                                                                                                                        TextInputEditText[] textInputEditTextArr = new TextInputEditText[3];
                                                                                                                                                                                                        b bVar12 = this.L;
                                                                                                                                                                                                        if (bVar12 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        textInputEditTextArr[0] = bVar12.f220w;
                                                                                                                                                                                                        textInputEditTextArr[1] = bVar12.f222y;
                                                                                                                                                                                                        textInputEditTextArr[2] = bVar12.f221x;
                                                                                                                                                                                                        Iterator it = j5.e.I(textInputEditTextArr).iterator();
                                                                                                                                                                                                        while (it.hasNext()) {
                                                                                                                                                                                                            ((TextInputEditText) it.next()).setOnFocusChangeListener(new q5.b(i12, this));
                                                                                                                                                                                                        }
                                                                                                                                                                                                        b bVar13 = this.L;
                                                                                                                                                                                                        if (bVar13 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar13.r.setOnClickListener(new w5(this, 16));
                                                                                                                                                                                                        b bVar14 = this.L;
                                                                                                                                                                                                        if (bVar14 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar14.f218u.setOnClickListener(new w5(this, 17));
                                                                                                                                                                                                        b bVar15 = this.L;
                                                                                                                                                                                                        if (bVar15 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar15.f207i.setOnClickListener(new w5(this, 18));
                                                                                                                                                                                                        b bVar16 = this.L;
                                                                                                                                                                                                        if (bVar16 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar16.f215q.setOnClickListener(new w5(this, 19));
                                                                                                                                                                                                        b bVar17 = this.L;
                                                                                                                                                                                                        if (bVar17 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        String b9 = b6.e.f1846a.b();
                                                                                                                                                                                                        if (b9.length() == 0) {
                                                                                                                                                                                                            b9 = "（暂无日志）";
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar17.N.setText(b9);
                                                                                                                                                                                                        b bVar18 = this.L;
                                                                                                                                                                                                        if (bVar18 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Prefs prefs2 = Prefs.INSTANCE;
                                                                                                                                                                                                        bVar18.f219v.setText(prefs2.configUrl(this));
                                                                                                                                                                                                        b bVar19 = this.L;
                                                                                                                                                                                                        if (bVar19 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar19.f201c.setOnClickListener(new w5(this, i13));
                                                                                                                                                                                                        b bVar20 = this.L;
                                                                                                                                                                                                        if (bVar20 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        SiteRepository siteRepository = this.M;
                                                                                                                                                                                                        if (siteRepository == null) {
                                                                                                                                                                                                            j.L0("repo");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar20.I.setText(android.support.v4.media.c.m("本地配置版本：", siteRepository.getBuiltinVersion()));
                                                                                                                                                                                                        int themeMode = prefs2.themeMode(this);
                                                                                                                                                                                                        if (themeMode == 1) {
                                                                                                                                                                                                            b bVar21 = this.L;
                                                                                                                                                                                                            if (bVar21 == null) {
                                                                                                                                                                                                                j.L0("b");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bVar21.E.b(2131361949, true);
                                                                                                                                                                                                        } else if (themeMode != 2) {
                                                                                                                                                                                                            b bVar22 = this.L;
                                                                                                                                                                                                            if (bVar22 == null) {
                                                                                                                                                                                                                j.L0("b");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bVar22.E.b(2131361950, true);
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            b bVar23 = this.L;
                                                                                                                                                                                                            if (bVar23 == null) {
                                                                                                                                                                                                                j.L0("b");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bVar23.E.b(2131361948, true);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        b bVar24 = this.L;
                                                                                                                                                                                                        if (bVar24 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar24.E.f2280i.add(new e(this) { // from class: d6.y5

                                                                                                                                                                                                            /* renamed from: b, reason: collision with root package name */
                                                                                                                                                                                                            public final /* synthetic */ SettingsActivity f3319b;

                                                                                                                                                                                                            {
                                                                                                                                                                                                                this.f3319b = this;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            @Override // y4.e
                                                                                                                                                                                                            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup3, boolean z8) {
                                                                                                                                                                                                                int i152 = i9;
                                                                                                                                                                                                                SettingsActivity settingsActivity = this.f3319b;
                                                                                                                                                                                                                switch (i152) {
                                                                                                                                                                                                                    case 0:
                                                                                                                                                                                                                        int i16 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            a6.b bVar122 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar122 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            int checkedButtonId = bVar122.E.getCheckedButtonId();
                                                                                                                                                                                                                            int i17 = -1;
                                                                                                                                                                                                                            int i18 = checkedButtonId == 2131361949 ? 1 : checkedButtonId == 2131361948 ? 2 : -1;
                                                                                                                                                                                                                            Prefs.INSTANCE.setThemeMode(settingsActivity, i18);
                                                                                                                                                                                                                            if (i18 == 1) {
                                                                                                                                                                                                                                i17 = 1;
                                                                                                                                                                                                                            } else if (i18 == 2) {
                                                                                                                                                                                                                                i17 = 2;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            f.s.m(i17);
                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        int i19 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        t5.j.r(materialButtonToggleGroup3, "<anonymous parameter 0>");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            a6.b bVar132 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar132 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            int checkedButtonId2 = bVar132.D.getCheckedButtonId();
                                                                                                                                                                                                                            String str = checkedButtonId2 == 2131361935 ? "http_json" : checkedButtonId2 == 2131361934 ? "weiyun_api" : "weiyun_direct";
                                                                                                                                                                                                                            Prefs.INSTANCE.setNotifyProvider(settingsActivity, str);
                                                                                                                                                                                                                            a6.b bVar142 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar142 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            bVar142.C.setVisibility(t5.j.f(str, "weiyun_api") ? 0 : 8);
                                                                                                                                                                                                                            a6.b bVar152 = settingsActivity.L;
                                                                                                                                                                                                                            if (bVar152 == null) {
                                                                                                                                                                                                                                t5.j.L0("b");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            bVar152.f220w.setHint(t5.j.f(str, "http_json") ? "静态 JSON 地址（GitHub raw / Gitee raw / 自建）" : t5.j.f(str, "weiyun_api") ? "微云开放接口地址" : "腾讯微云分享直链");
                                                                                                                                                                                                                            settingsActivity.t();
                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        });
                                                                                                                                                                                                        b bVar25 = this.L;
                                                                                                                                                                                                        if (bVar25 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar25.A.setChecked(prefs2.desktopUaDefault(this));
                                                                                                                                                                                                        b bVar26 = this.L;
                                                                                                                                                                                                        if (bVar26 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar26.A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: d6.z5

                                                                                                                                                                                                            /* renamed from: b, reason: collision with root package name */
                                                                                                                                                                                                            public final /* synthetic */ SettingsActivity f3339b;

                                                                                                                                                                                                            {
                                                                                                                                                                                                                this.f3339b = this;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                                                                                                                                                                                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                                                                                                                                                                                                                switch (i9) {
                                                                                                                                                                                                                    case 0:
                                                                                                                                                                                                                        int i132 = SettingsActivity.S;
                                                                                                                                                                                                                        SettingsActivity settingsActivity = this.f3339b;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        Prefs.INSTANCE.setDesktopUaDefault(settingsActivity, z8);
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    case 1:
                                                                                                                                                                                                                        int i142 = SettingsActivity.S;
                                                                                                                                                                                                                        SettingsActivity settingsActivity2 = this.f3339b;
                                                                                                                                                                                                                        t5.j.r(settingsActivity2, "this$0");
                                                                                                                                                                                                                        Prefs.INSTANCE.set(settingsActivity2, "cache_auto_clean", z8 ? "1" : "0");
                                                                                                                                                                                                                        Toast.makeText(settingsActivity2, z8 ? "已开启：每 7 天启动时自动清理缓存" : "已关闭自动清理", 0).show();
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        SettingsActivity settingsActivity3 = this.f3339b;
                                                                                                                                                                                                                        int i152 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity3, "this$0");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            if (!(d3.g.f2636d && !d3.g.f2637e)) {
                                                                                                                                                                                                                                a6.b bVar42 = settingsActivity3.L;
                                                                                                                                                                                                                                if (bVar42 == null) {
                                                                                                                                                                                                                                    t5.j.L0("b");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                bVar42.B.setChecked(false);
                                                                                                                                                                                                                                Toast.makeText(settingsActivity3, "签名/完整性校验未通过，通知功能已停用", 1).show();
                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        settingsActivity3.q(z8);
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        });
                                                                                                                                                                                                        b bVar27 = this.L;
                                                                                                                                                                                                        if (bVar27 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        SiteRepository siteRepository2 = this.M;
                                                                                                                                                                                                        if (siteRepository2 == null) {
                                                                                                                                                                                                            j.L0("repo");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        int userCount = siteRepository2.userCount();
                                                                                                                                                                                                        SiteRepository siteRepository3 = this.M;
                                                                                                                                                                                                        if (siteRepository3 == null) {
                                                                                                                                                                                                            j.L0("repo");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar27.J.setText("本地 " + userCount + " 个站点 · 配置版本 " + siteRepository3.getBuiltinVersion());
                                                                                                                                                                                                        b bVar28 = this.L;
                                                                                                                                                                                                        if (bVar28 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar28.f208j.setOnClickListener(new w5(this, 14));
                                                                                                                                                                                                        b bVar29 = this.L;
                                                                                                                                                                                                        if (bVar29 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar29.f211m.setOnClickListener(new w5(this, 15));
                                                                                                                                                                                                        y();
                                                                                                                                                                                                        b bVar30 = this.L;
                                                                                                                                                                                                        if (bVar30 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar30.f223z.setChecked(j.f(prefs2.get(this, "cache_auto_clean", "0"), "1"));
                                                                                                                                                                                                        b bVar31 = this.L;
                                                                                                                                                                                                        if (bVar31 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar31.F.setText(t.O(this) > 0 ? a.i("定期自动清理缓存（每 7 天，不动登录记录）\n上次清理：", new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(t.O(this)))) : "定期自动清理缓存（每 7 天，不动登录记录）");
                                                                                                                                                                                                        b bVar32 = this.L;
                                                                                                                                                                                                        if (bVar32 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar32.f223z.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: d6.z5

                                                                                                                                                                                                            /* renamed from: b, reason: collision with root package name */
                                                                                                                                                                                                            public final /* synthetic */ SettingsActivity f3339b;

                                                                                                                                                                                                            {
                                                                                                                                                                                                                this.f3339b = this;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                                                                                                                                                                                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                                                                                                                                                                                                                switch (i13) {
                                                                                                                                                                                                                    case 0:
                                                                                                                                                                                                                        int i132 = SettingsActivity.S;
                                                                                                                                                                                                                        SettingsActivity settingsActivity = this.f3339b;
                                                                                                                                                                                                                        t5.j.r(settingsActivity, "this$0");
                                                                                                                                                                                                                        Prefs.INSTANCE.setDesktopUaDefault(settingsActivity, z8);
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    case 1:
                                                                                                                                                                                                                        int i142 = SettingsActivity.S;
                                                                                                                                                                                                                        SettingsActivity settingsActivity2 = this.f3339b;
                                                                                                                                                                                                                        t5.j.r(settingsActivity2, "this$0");
                                                                                                                                                                                                                        Prefs.INSTANCE.set(settingsActivity2, "cache_auto_clean", z8 ? "1" : "0");
                                                                                                                                                                                                                        Toast.makeText(settingsActivity2, z8 ? "已开启：每 7 天启动时自动清理缓存" : "已关闭自动清理", 0).show();
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        SettingsActivity settingsActivity3 = this.f3339b;
                                                                                                                                                                                                                        int i152 = SettingsActivity.S;
                                                                                                                                                                                                                        t5.j.r(settingsActivity3, "this$0");
                                                                                                                                                                                                                        if (z8) {
                                                                                                                                                                                                                            if (!(d3.g.f2636d && !d3.g.f2637e)) {
                                                                                                                                                                                                                                a6.b bVar42 = settingsActivity3.L;
                                                                                                                                                                                                                                if (bVar42 == null) {
                                                                                                                                                                                                                                    t5.j.L0("b");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                bVar42.B.setChecked(false);
                                                                                                                                                                                                                                Toast.makeText(settingsActivity3, "签名/完整性校验未通过，通知功能已停用", 1).show();
                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        settingsActivity3.q(z8);
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        });
                                                                                                                                                                                                        b bVar33 = this.L;
                                                                                                                                                                                                        if (bVar33 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar33.f216s.setOnClickListener(new w5(this, i12));
                                                                                                                                                                                                        b bVar34 = this.L;
                                                                                                                                                                                                        if (bVar34 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar34.f204f.setOnClickListener(new w5(this, i15));
                                                                                                                                                                                                        b bVar35 = this.L;
                                                                                                                                                                                                        if (bVar35 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar35.f202d.setOnClickListener(new w5(this, 4));
                                                                                                                                                                                                        u();
                                                                                                                                                                                                        b bVar36 = this.L;
                                                                                                                                                                                                        if (bVar36 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar36.P.setText("华缘社_4.9.71_焕界Nexus.V3.0版");
                                                                                                                                                                                                        b bVar37 = this.L;
                                                                                                                                                                                                        if (bVar37 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar37.f214p.setOnClickListener(new w5(this, 5));
                                                                                                                                                                                                        b bVar38 = this.L;
                                                                                                                                                                                                        if (bVar38 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar38.f206h.setOnClickListener(new w5(this, 6));
                                                                                                                                                                                                        b bVar39 = this.L;
                                                                                                                                                                                                        if (bVar39 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar39.f209k.setOnClickListener(new w5(this, 7));
                                                                                                                                                                                                        b bVar40 = this.L;
                                                                                                                                                                                                        if (bVar40 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar40.f210l.setOnClickListener(new w5(this, i14));
                                                                                                                                                                                                        b bVar41 = this.L;
                                                                                                                                                                                                        if (bVar41 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar41.f199a.setOnClickListener(new w5(this, 9));
                                                                                                                                                                                                        b bVar42 = this.L;
                                                                                                                                                                                                        if (bVar42 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar42.f212n.setOnClickListener(new w5(this, 10));
                                                                                                                                                                                                        b bVar43 = this.L;
                                                                                                                                                                                                        if (bVar43 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar43.f217t.setOnClickListener(new w5(this, 11));
                                                                                                                                                                                                        b bVar44 = this.L;
                                                                                                                                                                                                        if (bVar44 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar44.f205g.setOnClickListener(new w5(this, 12));
                                                                                                                                                                                                        b bVar45 = this.L;
                                                                                                                                                                                                        if (bVar45 == null) {
                                                                                                                                                                                                            j.L0("b");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bVar45.f213o.setOnClickListener(new w5(this, 13));
                                                                                                                                                                                                        u();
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
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i10 = i11;
                                                                                } else {
                                                                                    i10 = 2131361936;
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onPause() {
        b6.e eVar = b6.e.f1846a;
        d6 d6Var = this.N;
        j.r(d6Var, "l");
        ArrayList arrayList = b6.e.f1849d;
        synchronized (arrayList) {
            arrayList.remove(d6Var);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        b6.e eVar = b6.e.f1846a;
        d6 d6Var = this.N;
        j.r(d6Var, "l");
        ArrayList arrayList = b6.e.f1849d;
        synchronized (arrayList) {
            arrayList.add(d6Var);
        }
        d6Var.invoke(eVar.b());
        u();
    }

    public final void q(boolean z8) {
        Prefs prefs = Prefs.INSTANCE;
        prefs.setNotifyEnabled(this, z8);
        t();
        if (!z8) {
            e0 e5 = e0.e(this);
            e5.f4610n.a(new o4.c(e5, "hy_notify_poll", true));
            Toast.makeText(this, "已关闭轮询", 0).show();
            return;
        }
        if (Build.VERSION.SDK_INT < 33 || z.e.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            int notifyIntervalMin = prefs.notifyIntervalMin(this);
            if (notifyIntervalMin < 15) {
                notifyIntervalMin = 15;
            }
            b0 b0Var = (b0) new e4.v(notifyIntervalMin, TimeUnit.MINUTES).a();
            e0 e9 = e0.e(this);
            o oVar = new o();
            e9.f4610n.f9873a.execute(new n1.e0(e9, "hy_notify_poll", oVar, new h0(b0Var, e9, oVar), b0Var, 4));
        } else {
            this.O.c("android.permission.POST_NOTIFICATIONS");
        }
        Toast.makeText(this, "已开启，每 " + prefs.notifyIntervalMin(this) + " 分钟轮询一次", 0).show();
    }

    public final int r(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final String s(int i9) {
        Object S2;
        try {
            InputStream openRawResource = getResources().openRawResource(i9);
            j.q(openRawResource, "openRawResource(...)");
            Reader inputStreamReader = new InputStreamReader(openRawResource, a7.a.f259a);
            S2 = j.w0(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        } catch (Throwable th) {
            S2 = v0.j.S(th);
        }
        if (S2 instanceof g) {
            S2 = "";
        }
        return (String) S2;
    }

    public final void t() {
        int i9;
        Prefs prefs = Prefs.INSTANCE;
        b bVar = this.L;
        if (bVar == null) {
            j.L0("b");
            throw null;
        }
        prefs.setNotifyEndpoint(this, a7.n.V1(String.valueOf(bVar.f220w.getText())).toString());
        b bVar2 = this.L;
        if (bVar2 == null) {
            j.L0("b");
            throw null;
        }
        prefs.setNotifyToken(this, a7.n.V1(String.valueOf(bVar2.f222y.getText())).toString());
        b bVar3 = this.L;
        if (bVar3 == null) {
            j.L0("b");
            throw null;
        }
        Integer g12 = l.g1(String.valueOf(bVar3.f221x.getText()));
        if (g12 == null || (i9 = g12.intValue()) < 15) {
            i9 = 15;
        }
        prefs.setNotifyIntervalMin(this, i9);
        if (prefs.notifyEnabled(this)) {
            b0 b0Var = (b0) new e4.v(i9 >= 15 ? i9 : 15, TimeUnit.MINUTES).a();
            e0 e5 = e0.e(this);
            o oVar = new o();
            e5.f4610n.f9873a.execute(new n1.e0(e5, "hy_notify_poll", oVar, new h0(b0Var, e5, oVar), b0Var, 4));
        }
    }

    public final void u() {
        b bVar = this.L;
        if (bVar == null) {
            j.L0("b");
            throw null;
        }
        bVar.O.setText(!d3.g.f2637e ? "✔ ".concat("运行环境：正常") : "⚠ ".concat("调试器：已检测到（远程功能已停用）"));
        b bVar2 = this.L;
        if (bVar2 == null) {
            j.L0("b");
            throw null;
        }
        bVar2.L.setText(d3.g.f2636d ? "✔ 内置配置完整性：通过" : "⚠ 内置配置完整性：校验失败，内置站点未加载");
        b bVar3 = this.L;
        if (bVar3 == null) {
            j.L0("b");
            throw null;
        }
        TextView textView = bVar3.K;
        StringBuilder sb = new StringBuilder("✔ debuggable：false（release 包）");
        if (d3.g.f2638f) {
            sb.append(" · 注入框架：已检测到");
        }
        String sb2 = sb.toString();
        j.q(sb2, "toString(...)");
        textView.setText(sb2);
        b bVar4 = this.L;
        if (bVar4 != null) {
            bVar4.G.setText("✔ allowBackup：false");
        } else {
            j.L0("b");
            throw null;
        }
    }

    public final void v() {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", "华缘社 反馈/举报");
            intent.putExtra("android.intent.extra.TEXT", "问题描述：\n\n（应用版本 华缘社_4.9.71_焕界Nexus.V3.0版）");
            startActivity(Intent.createChooser(intent, "举报 / 反馈"));
        } catch (Throwable unused) {
            Toast.makeText(this, "未找到可分享的应用", 0).show();
        }
    }

    public final void w(boolean z8) {
        NestedScrollView nestedScrollView = new NestedScrollView(this, null);
        if (!z8) {
            final EditText editText = new EditText(this);
            editText.setText(d3.g.Q(this));
            editText.setTextSize(12.0f);
            editText.setTypeface(Typeface.MONOSPACE);
            editText.setMinLines(14);
            Context context = editText.getContext();
            Object obj = z.e.f12568a;
            editText.setTextColor(a0.c.a(context, 2131100436));
            editText.setPadding(r(12), r(12), r(12), r(12));
            nestedScrollView.addView(editText);
            f.j view = new f.j(this).setTitle("编辑 push_service.lua").setView(nestedScrollView);
            view.d("保存", null);
            view.b(getString(2131886125), null);
            final k create = view.create();
            j.q(create, "create(...)");
            create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: d6.a6
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int i9 = SettingsActivity.S;
                    f.k kVar = f.k.this;
                    t5.j.r(kVar, "$dialog");
                    SettingsActivity settingsActivity = this;
                    t5.j.r(settingsActivity, "this$0");
                    EditText editText2 = editText;
                    t5.j.r(editText2, "$editor");
                    kVar.r.f4394k.setOnClickListener(new k0(settingsActivity, editText2, kVar, 11));
                }
            });
            create.show();
            return;
        }
        TextView textView = new TextView(this);
        textView.setPadding(r(20), r(16), r(20), r(16));
        textView.setTextSize(12.0f);
        textView.setTypeface(Typeface.MONOSPACE);
        Context context2 = textView.getContext();
        Object obj2 = z.e.f12568a;
        textView.setTextColor(a0.c.a(context2, 2131100436));
        String Q = d3.g.Q(this);
        SpannableString spannableString = new SpannableString(Q);
        int a9 = a0.c.a(this, 2131099681);
        int a10 = a0.c.a(this, 2131099755);
        int a11 = a0.c.a(this, 2131100437);
        List I = j5.e.I("local", "function", "end", "if", "then", "else", "elseif", "return", "for", "while", "do", "true", "false", "nil", "and", "or", "not", "pairs", "ipairs", "tostring", "type", "pcall");
        Iterator it = a7.g.b(new a7.g("[A-Za-z_][A-Za-z0-9_]*"), Q).iterator();
        while (it.hasNext()) {
            a7.e eVar = (a7.e) it.next();
            String group = eVar.f273a.group();
            j.q(group, "group(...)");
            if (I.contains(group)) {
                spannableString.setSpan(new StyleSpan(1), eVar.b().f12106b, eVar.b().f12107c + 1, 0);
                spannableString.setSpan(new ForegroundColorSpan(a9), eVar.b().f12106b, eVar.b().f12107c + 1, 0);
            }
        }
        Iterator it2 = a7.g.b(new a7.g("--\\[\\[[\\s\\S]*?\\]\\]|--[^\n]*"), Q).iterator();
        while (it2.hasNext()) {
            a7.e eVar2 = (a7.e) it2.next();
            spannableString.setSpan(new ForegroundColorSpan(a11), eVar2.b().f12106b, eVar2.b().f12107c + 1, 0);
        }
        Iterator it3 = a7.g.b(new a7.g("\"(\\\\.|[^\"\\\\])*\""), Q).iterator();
        while (it3.hasNext()) {
            a7.e eVar3 = (a7.e) it3.next();
            spannableString.setSpan(new ForegroundColorSpan(a10), eVar3.b().f12106b, eVar3.b().f12107c + 1, 0);
        }
        textView.setText(spannableString);
        nestedScrollView.addView(textView);
        f.j view2 = new f.j(this).setTitle("push_service.lua（当前生效版本）").setView(nestedScrollView);
        view2.d("关闭", null);
        view2.e();
    }

    public final void x(String str, String str2) {
        NestedScrollView nestedScrollView = new NestedScrollView(this, null);
        TextView textView = new TextView(this);
        textView.setPadding(r(20), r(16), r(20), r(16));
        textView.setTextSize(13.0f);
        textView.setText(str2);
        Context context = textView.getContext();
        Object obj = z.e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100436));
        nestedScrollView.addView(textView);
        f.j view = new f.j(this).setTitle(str).setView(nestedScrollView);
        view.d("我知道了", null);
        view.e();
    }

    public final void y() {
        String str;
        long j9;
        Iterator it = t.i0(this).iterator();
        long j10 = 0;
        while (it.hasNext()) {
            j10 += t.y((File) it.next());
        }
        long a9 = q.a(this) + j10;
        Iterator it2 = t.Y(this).iterator();
        long j11 = 0;
        while (it2.hasNext()) {
            j11 += t.y((File) it2.next());
        }
        long j12 = a9 + j11;
        b bVar = this.L;
        if (bVar == null) {
            j.L0("b");
            throw null;
        }
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((j12 / 1024.0f) / 1024.0f)}, 1));
        j.q(format, "format(...)");
        bVar.H.setText(android.support.v4.media.c.n("缓存占用：", format, " MB（登录记录不受清理影响）"));
        ArrayList arrayList = new ArrayList();
        File file = new File(getApplicationInfo().dataDir, "app_webview");
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            arrayList.add(file);
        }
        File file2 = new File(getCacheDir(), "WebView");
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 != null) {
            arrayList.add(file2);
        }
        Iterator it3 = arrayList.iterator();
        long j13 = 0;
        while (it3.hasNext()) {
            File file3 = (File) it3.next();
            if (file3 == null || !file3.exists()) {
                j9 = 0;
            } else {
                z6.e eVar = new z6.e(new f(a7.j.c1(file3, i.f10246b), j0.G));
                j9 = 0;
                while (eVar.hasNext()) {
                    j9 += ((File) eVar.next()).length();
                }
            }
            j13 += j9;
        }
        float f9 = j13 / 1024.0f;
        if (f9 >= 1.0f) {
            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Float.valueOf(f9)}, 1));
            j.q(str, "format(...)");
        } else {
            str = "极小";
        }
        b bVar2 = this.L;
        if (bVar2 == null) {
            j.L0("b");
            throw null;
        }
        bVar2.M.setText(android.support.v4.media.c.n("网站登录信息（Cookie / 网页存储）：约 ", str, "，单独保存在手机本地。\n「清除网页缓存」和自动清理都不会删除它；只有点下方按钮才会清除，清除后各网站需重新登录。"));
        b bVar3 = this.L;
        if (bVar3 == null) {
            j.L0("b");
            throw null;
        }
        bVar3.f203e.setOnClickListener(new w5(this, 20));
    }
}
