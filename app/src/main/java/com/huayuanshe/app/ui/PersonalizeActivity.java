package com.huayuanshe.app.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.b;
import androidx.activity.result.d;
import com.huayuanshe.app.data.Prefs;
import com.huayuanshe.app.ui.PersonalizeActivity;
import d.c;
import d6.j5;
import d6.k5;
import d6.l5;
import d6.m5;
import d6.n5;
import d6.p;
import f.n;
import f4.f0;
import g6.f;
import h6.m;
import h6.o;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import s6.a;
import s6.l;
import t5.j;
import x.g;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class PersonalizeActivity extends n {
    public static final /* synthetic */ int S = 0;
    public LinearLayout L;
    public ImageView M;
    public LinearLayout N;
    public ImageView O;
    public LinearLayout P;
    public final d Q;
    public final d R;

    public PersonalizeActivity() {
        final int i9 = 0;
        this.Q = l(new b(this) { // from class: d6.i5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PersonalizeActivity f2948c;

            {
                this.f2948c = this;
            }

            @Override // androidx.activity.result.b
            public final void e(Object obj) {
                int i10 = i9;
                PersonalizeActivity personalizeActivity = this.f2948c;
                switch (i10) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i11 = PersonalizeActivity.S;
                        t5.j.r(personalizeActivity, "this$0");
                        if (uri != null) {
                            personalizeActivity.w(true, uri);
                            break;
                        }
                        break;
                    default:
                        Uri uri2 = (Uri) obj;
                        int i12 = PersonalizeActivity.S;
                        t5.j.r(personalizeActivity, "this$0");
                        if (uri2 != null) {
                            personalizeActivity.w(false, uri2);
                            break;
                        }
                        break;
                }
            }
        }, new c(i9));
        final int i10 = 1;
        this.R = l(new b(this) { // from class: d6.i5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PersonalizeActivity f2948c;

            {
                this.f2948c = this;
            }

            @Override // androidx.activity.result.b
            public final void e(Object obj) {
                int i102 = i10;
                PersonalizeActivity personalizeActivity = this.f2948c;
                switch (i102) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i11 = PersonalizeActivity.S;
                        t5.j.r(personalizeActivity, "this$0");
                        if (uri != null) {
                            personalizeActivity.w(true, uri);
                            break;
                        }
                        break;
                    default:
                        Uri uri2 = (Uri) obj;
                        int i12 = PersonalizeActivity.S;
                        t5.j.r(personalizeActivity, "this$0");
                        if (uri2 != null) {
                            personalizeActivity.w(false, uri2);
                            break;
                        }
                        break;
                }
            }
        }, new c(i9));
    }

    public static final TextView q(PersonalizeActivity personalizeActivity, String str, m5 m5Var) {
        personalizeActivity.getClass();
        TextView textView = new TextView(personalizeActivity);
        textView.setText(str);
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131099681));
        textView.setPadding(personalizeActivity.v(8), personalizeActivity.v(4), personalizeActivity.v(8), personalizeActivity.v(4));
        textView.setOnClickListener(new p(m5Var, 17));
        textView.setBackground(a0.b.b(textView.getContext(), 2131230869));
        return textView;
    }

    public final TextView A(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100437));
        textView.setPadding(v(6), v(14), v(6), v(6));
        return textView;
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("个性装扮");
        ScrollView scrollView = new ScrollView(this);
        setContentView(scrollView);
        Object obj = e.f12568a;
        scrollView.setBackgroundColor(a0.c.a(this, 2131099684));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(v(14), v(14), v(14), v(20));
        this.L = linearLayout;
        scrollView.addView(linearLayout);
        LinearLayout linearLayout2 = this.L;
        if (linearLayout2 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout2.addView(A("主页壁纸"));
        LinearLayout t8 = t();
        t8.addView(z(new l5(this, 2)));
        t8.addView(u());
        t8.addView(r(new f("添加壁纸", new k5(this, 1)), new f("复原默认", new k5(this, 2))));
        t8.addView(u());
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        this.N = linearLayout3;
        t8.addView(linearLayout3);
        t8.addView(u());
        t8.addView(s(j.a0(this), "主页壁纸虚化", new l5(this, 3), new l5(this, 4)));
        LinearLayout linearLayout4 = this.L;
        if (linearLayout4 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout4.addView(t8);
        LinearLayout linearLayout5 = this.L;
        if (linearLayout5 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout5.addView(A("侧滑栏顶部壁纸"));
        LinearLayout t9 = t();
        t9.addView(z(new l5(this, 5)));
        t9.addView(u());
        t9.addView(r(new f("添加壁纸", new k5(this, 3)), new f("复原默认", new k5(this, 0))));
        t9.addView(u());
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(1);
        this.P = linearLayout6;
        t9.addView(linearLayout6);
        t9.addView(u());
        t9.addView(s(j.K(this), "侧滑栏顶部壁纸虚化", new l5(this, 0), new l5(this, 1)));
        LinearLayout linearLayout7 = this.L;
        if (linearLayout7 == null) {
            j.L0("col");
            throw null;
        }
        linearLayout7.addView(t9);
        LinearLayout linearLayout8 = this.L;
        if (linearLayout8 == null) {
            j.L0("col");
            throw null;
        }
        TextView textView = new TextView(this);
        textView.setText("提示：壁纸仅保存在本机；复原默认不会删除已添加的壁纸文件。");
        textView.setTextSize(10.0f);
        textView.setTextColor(a0.c.a(textView.getContext(), 2131100437));
        textView.setPadding(v(6), v(10), v(6), 0);
        linearLayout8.addView(textView);
        x();
    }

    public final LinearLayout r(f... fVarArr) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        int length = fVarArr.length;
        int i9 = 0;
        boolean z8 = true;
        while (i9 < length) {
            f fVar = fVarArr[i9];
            String str = (String) fVar.f5260b;
            a aVar = (a) fVar.f5261c;
            if (!z8) {
                View view = new View(this);
                view.setLayoutParams(new LinearLayout.LayoutParams(v(8), 1));
                linearLayout.addView(view);
            }
            TextView textView = new TextView(this);
            textView.setText(str);
            textView.setTextSize(12.0f);
            Context context = textView.getContext();
            Object obj = e.f12568a;
            textView.setTextColor(a0.c.a(context, 2131099681));
            textView.setGravity(17);
            textView.setBackground(a0.b.b(textView.getContext(), 2131230869));
            textView.setPadding(v(14), v(8), v(14), v(8));
            textView.setOnClickListener(new p(aVar, 16));
            linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            i9++;
            z8 = false;
        }
        return linearLayout;
    }

    public final LinearLayout s(int i9, String str, l5 l5Var, l5 l5Var2) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(v(4), v(6), v(4), v(4));
        TextView textView = new TextView(this);
        textView.setText(str + "：虚化饱和度 " + i9 + "%");
        textView.setTextSize(12.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100436));
        linearLayout.addView(textView);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setMax(100);
        seekBar.setProgress(i9);
        seekBar.setProgressTintList(ColorStateList.valueOf(a0.c.a(seekBar.getContext(), 2131099681)));
        seekBar.setThumbTintList(ColorStateList.valueOf(a0.c.a(seekBar.getContext(), 2131099681)));
        seekBar.setBackgroundTintList(ColorStateList.valueOf(a0.c.a(seekBar.getContext(), 2131099681)));
        seekBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        seekBar.setOnSeekBarChangeListener(new j5(textView, str, l5Var, l5Var2));
        linearLayout.addView(seekBar);
        return linearLayout;
    }

    public final LinearLayout t() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Context context = linearLayout.getContext();
        Object obj = e.f12568a;
        linearLayout.setBackground(a0.b.b(context, 2131230860));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public final View u() {
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, v(1)));
        Context context = view.getContext();
        Object obj = e.f12568a;
        view.setBackgroundColor(a0.c.a(context, 2131099742));
        return view;
    }

    public final int v(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void w(boolean z8, Uri uri) {
        String str = z8 ? "home" : "drawer";
        j.r(uri, "uri");
        String str2 = null;
        try {
            Bitmap G = j.G(this, uri);
            if (G != null) {
                String str3 = "wp_" + System.currentTimeMillis() + ".png";
                FileOutputStream fileOutputStream = new FileOutputStream(new File(j.H(this), str3));
                try {
                    G.compress(Bitmap.CompressFormat.PNG, 92, fileOutputStream);
                    j.y(fileOutputStream, null);
                    ArrayList E0 = j.E0(this, str);
                    E0.add(str3);
                    j.D0(this, str, E0);
                    str2 = str3;
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        if (str2 != null) {
            if (z8) {
                Prefs.INSTANCE.set(this, "skin_wp_home", str2);
            } else {
                Prefs.INSTANCE.set(this, "skin_wp_drawer", str2);
            }
            Toast.makeText(this, z8 ? "主页壁纸已添加并启用" : "侧滑栏壁纸已添加并启用", 0).show();
        } else {
            Toast.makeText(this, "壁纸导入失败，请换一张试试", 0).show();
        }
        x();
    }

    public final void x() {
        int a02 = j.a0(this);
        Bitmap b02 = j.b0(this, a02 > 0 ? 480 : 800);
        if (b02 == null) {
            b02 = null;
        } else if (a02 > 0) {
            b02 = f0.U(b02, f0.M(a02));
        }
        if (b02 != null) {
            ImageView imageView = this.M;
            if (imageView == null) {
                j.L0("wpPreview");
                throw null;
            }
            imageView.setImageBitmap(b02);
        } else {
            ImageView imageView2 = this.M;
            if (imageView2 == null) {
                j.L0("wpPreview");
                throw null;
            }
            imageView2.setImageResource(2131230968);
        }
        LinearLayout linearLayout = this.N;
        if (linearLayout == null) {
            j.L0("wpListBox");
            throw null;
        }
        y(linearLayout, false);
        int K = j.K(this);
        Bitmap L = j.L(this, K <= 0 ? 800 : 480);
        if (L == null) {
            L = null;
        } else if (K > 0) {
            L = f0.U(L, f0.M(K));
        }
        if (L != null) {
            ImageView imageView3 = this.O;
            if (imageView3 == null) {
                j.L0("dwpPreview");
                throw null;
            }
            imageView3.setImageBitmap(L);
        } else {
            ImageView imageView4 = this.O;
            if (imageView4 == null) {
                j.L0("dwpPreview");
                throw null;
            }
            imageView4.setImageResource(2131230968);
        }
        LinearLayout linearLayout2 = this.P;
        if (linearLayout2 != null) {
            y(linearLayout2, true);
        } else {
            j.L0("dwpListBox");
            throw null;
        }
    }

    public final void y(LinearLayout linearLayout, boolean z8) {
        List<File> list;
        String str = "";
        final int i9 = 1;
        if (z8) {
            str = Prefs.INSTANCE.get(this, "skin_wp_drawer", "");
        } else {
            Prefs prefs = Prefs.INSTANCE;
            String str2 = prefs.get(this, "skin_wp_home", "");
            if (!(!a7.n.t1(str2))) {
                str2 = prefs.get(this, "skin_wp_active", "");
                if (!a7.n.t1(str2)) {
                    prefs.set(this, "skin_wp_home", str2);
                }
            }
            str = str2;
        }
        linearLayout.removeAllViews();
        String str3 = z8 ? "drawer" : "home";
        File[] listFiles = j.H(this).listFiles(new FileFilter() { // from class: e6.f1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                switch (i9) {
                    case 0:
                        String name = file.getName();
                        t5.j.q(name, "getName(...)");
                        if (a7.n.L1(name, "wp_", false)) {
                            String name2 = file.getName();
                            t5.j.q(name2, "getName(...)");
                            if (a7.n.l1(name2, ".png")) {
                            }
                        }
                        break;
                    default:
                        String name3 = file.getName();
                        t5.j.q(name3, "getName(...)");
                        if (a7.n.L1(name3, "wp_", false)) {
                            String name4 = file.getName();
                            t5.j.q(name4, "getName(...)");
                            if (a7.n.l1(name4, ".png")) {
                            }
                        }
                        break;
                }
                return false;
            }
        });
        final int i10 = 0;
        if (listFiles != null) {
            ArrayList E0 = j.E0(this, "home");
            ArrayList E02 = j.E0(this, "drawer");
            boolean z9 = false;
            for (File file : listFiles) {
                if (!E0.contains(file.getName()) && !E02.contains(file.getName())) {
                    String name = file.getName();
                    j.q(name, "getName(...)");
                    E0.add(name);
                    String name2 = file.getName();
                    j.q(name2, "getName(...)");
                    E02.add(name2);
                    z9 = true;
                }
            }
            if (z9) {
                j.D0(this, "home", E0);
                j.D0(this, "drawer", E02);
            }
        }
        Set M0 = m.M0(j.E0(this, str3));
        File[] listFiles2 = j.H(this).listFiles(new FileFilter() { // from class: e6.f1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                switch (i10) {
                    case 0:
                        String name3 = file2.getName();
                        t5.j.q(name3, "getName(...)");
                        if (a7.n.L1(name3, "wp_", false)) {
                            String name22 = file2.getName();
                            t5.j.q(name22, "getName(...)");
                            if (a7.n.l1(name22, ".png")) {
                            }
                        }
                        break;
                    default:
                        String name32 = file2.getName();
                        t5.j.q(name32, "getName(...)");
                        if (a7.n.L1(name32, "wp_", false)) {
                            String name4 = file2.getName();
                            t5.j.q(name4, "getName(...)");
                            if (a7.n.l1(name4, ".png")) {
                            }
                        }
                        break;
                }
                return false;
            }
        });
        if (listFiles2 != null) {
            ArrayList arrayList = new ArrayList();
            int length = listFiles2.length;
            while (i10 < length) {
                File file2 = listFiles2[i10];
                if (M0.contains(file2.getName())) {
                    arrayList.add(file2);
                }
                i10++;
            }
            list = m.G0(arrayList, new g(7));
        } else {
            list = o.f5543b;
        }
        if (list.isEmpty()) {
            TextView textView = new TextView(this);
            textView.setText("还没有添加壁纸");
            textView.setTextSize(11.0f);
            Context context = textView.getContext();
            Object obj = e.f12568a;
            textView.setTextColor(a0.c.a(context, 2131100437));
            textView.setPadding(v(4), v(6), v(4), v(6));
            linearLayout.addView(textView);
            return;
        }
        for (File file3 : list) {
            linearLayout.addView(z(new n5(this, j.f(file3.getName(), str), file3, z8)));
            LinearLayout linearLayout2 = this.N;
            if (linearLayout2 == null) {
                j.L0("wpListBox");
                throw null;
            }
            linearLayout2.addView(u());
        }
    }

    public final LinearLayout z(l lVar) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(v(12), v(10), v(12), v(10));
        lVar.invoke(linearLayout);
        return linearLayout;
    }
}
