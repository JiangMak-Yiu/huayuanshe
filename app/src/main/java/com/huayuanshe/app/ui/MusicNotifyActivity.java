package com.huayuanshe.app.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.b;
import androidx.activity.result.d;
import com.huayuanshe.app.ui.MusicNotifyActivity;
import d.c;
import d6.p;
import d6.r4;
import d6.s4;
import f.n;
import g6.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import s6.a;
import s6.l;
import t5.j;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class MusicNotifyActivity extends n {
    public static final /* synthetic */ int P = 0;
    public ImageView L;
    public TextView M;
    public final d N;
    public final d O;

    public MusicNotifyActivity() {
        final int i9 = 1;
        final int i10 = 0;
        this.N = l(new b(this) { // from class: d6.q4

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MusicNotifyActivity f3165c;

            {
                this.f3165c = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
            @Override // androidx.activity.result.b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(Object obj) {
                Object S;
                boolean z8;
                BitmapFactory.Options options;
                int i11;
                InputStream openInputStream;
                int i12 = i10;
                MusicNotifyActivity musicNotifyActivity = this.f3165c;
                switch (i12) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i13 = MusicNotifyActivity.P;
                        t5.j.r(musicNotifyActivity, "this$0");
                        t5.j.n(bool);
                        Toast.makeText(musicNotifyActivity, bool.booleanValue() ? "通知权限已授予" : "未授予通知权限，通知将无法显示", 0).show();
                        musicNotifyActivity.t();
                        return;
                    default:
                        Uri uri = (Uri) obj;
                        int i14 = MusicNotifyActivity.P;
                        t5.j.r(musicNotifyActivity, "this$0");
                        if (uri != null) {
                            try {
                                options = new BitmapFactory.Options();
                                i11 = 1;
                                options.inJustDecodeBounds = true;
                                openInputStream = musicNotifyActivity.getContentResolver().openInputStream(uri);
                            } catch (Throwable th) {
                                S = v0.j.S(th);
                            }
                            if (openInputStream != null) {
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    t5.j.y(openInputStream, null);
                                    if (decodeStream != null && options.outWidth > 0 && options.outHeight > 0) {
                                        while (true) {
                                            int i15 = i11 * 2;
                                            if (options.outWidth / i15 < 1600 && options.outHeight / i15 < 1600) {
                                                openInputStream = musicNotifyActivity.getContentResolver().openInputStream(uri);
                                                if (openInputStream != null) {
                                                    try {
                                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                                        options2.inSampleSize = i11;
                                                        Bitmap decodeStream2 = BitmapFactory.decodeStream(openInputStream, null, options2);
                                                        t5.j.y(openInputStream, null);
                                                        if (decodeStream2 != null) {
                                                            float width = decodeStream2.getWidth() / decodeStream2.getHeight();
                                                            if (width > 1.7777778f) {
                                                                int height = (int) (decodeStream2.getHeight() * 1.7777778f);
                                                                decodeStream2 = Bitmap.createBitmap(decodeStream2, (decodeStream2.getWidth() - height) / 2, 0, height, decodeStream2.getHeight());
                                                            } else if (width < 1.7777778f) {
                                                                int width2 = (int) (decodeStream2.getWidth() / 1.7777778f);
                                                                decodeStream2 = Bitmap.createBitmap(decodeStream2, 0, (decodeStream2.getHeight() - width2) / 2, decodeStream2.getWidth(), width2);
                                                            }
                                                            t5.j.n(decodeStream2);
                                                            File file = new File(musicNotifyActivity.getFilesDir(), "skins");
                                                            file.mkdirs();
                                                            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "music_wp.png"));
                                                            try {
                                                                decodeStream2.compress(Bitmap.CompressFormat.PNG, 92, fileOutputStream);
                                                                t5.j.y(fileOutputStream, null);
                                                                S = Boolean.TRUE;
                                                                Object obj2 = Boolean.FALSE;
                                                                if (S instanceof g6.g) {
                                                                    S = obj2;
                                                                }
                                                                z8 = ((Boolean) S).booleanValue();
                                                                if (z8) {
                                                                    Toast.makeText(musicNotifyActivity, "图片导入失败，请换一张试试", 0).show();
                                                                } else {
                                                                    Toast.makeText(musicNotifyActivity, "横屏壁纸已设置", 0).show();
                                                                }
                                                                musicNotifyActivity.t();
                                                                musicNotifyActivity.u();
                                                                return;
                                                            } finally {
                                                            }
                                                        }
                                                    } finally {
                                                        try {
                                                            throw th;
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            }
                                            i11 = i15;
                                        }
                                    }
                                } finally {
                                }
                            }
                            z8 = false;
                            if (z8) {
                            }
                            musicNotifyActivity.t();
                            musicNotifyActivity.u();
                            return;
                        }
                        return;
                }
            }
        }, new c(i9));
        this.O = l(new b(this) { // from class: d6.q4

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MusicNotifyActivity f3165c;

            {
                this.f3165c = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
            @Override // androidx.activity.result.b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(Object obj) {
                Object S;
                boolean z8;
                BitmapFactory.Options options;
                int i11;
                InputStream openInputStream;
                int i12 = i9;
                MusicNotifyActivity musicNotifyActivity = this.f3165c;
                switch (i12) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i13 = MusicNotifyActivity.P;
                        t5.j.r(musicNotifyActivity, "this$0");
                        t5.j.n(bool);
                        Toast.makeText(musicNotifyActivity, bool.booleanValue() ? "通知权限已授予" : "未授予通知权限，通知将无法显示", 0).show();
                        musicNotifyActivity.t();
                        return;
                    default:
                        Uri uri = (Uri) obj;
                        int i14 = MusicNotifyActivity.P;
                        t5.j.r(musicNotifyActivity, "this$0");
                        if (uri != null) {
                            try {
                                options = new BitmapFactory.Options();
                                i11 = 1;
                                options.inJustDecodeBounds = true;
                                openInputStream = musicNotifyActivity.getContentResolver().openInputStream(uri);
                            } catch (Throwable th) {
                                S = v0.j.S(th);
                            }
                            if (openInputStream != null) {
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    t5.j.y(openInputStream, null);
                                    if (decodeStream != null && options.outWidth > 0 && options.outHeight > 0) {
                                        while (true) {
                                            int i15 = i11 * 2;
                                            if (options.outWidth / i15 < 1600 && options.outHeight / i15 < 1600) {
                                                openInputStream = musicNotifyActivity.getContentResolver().openInputStream(uri);
                                                if (openInputStream != null) {
                                                    try {
                                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                                        options2.inSampleSize = i11;
                                                        Bitmap decodeStream2 = BitmapFactory.decodeStream(openInputStream, null, options2);
                                                        t5.j.y(openInputStream, null);
                                                        if (decodeStream2 != null) {
                                                            float width = decodeStream2.getWidth() / decodeStream2.getHeight();
                                                            if (width > 1.7777778f) {
                                                                int height = (int) (decodeStream2.getHeight() * 1.7777778f);
                                                                decodeStream2 = Bitmap.createBitmap(decodeStream2, (decodeStream2.getWidth() - height) / 2, 0, height, decodeStream2.getHeight());
                                                            } else if (width < 1.7777778f) {
                                                                int width2 = (int) (decodeStream2.getWidth() / 1.7777778f);
                                                                decodeStream2 = Bitmap.createBitmap(decodeStream2, 0, (decodeStream2.getHeight() - width2) / 2, decodeStream2.getWidth(), width2);
                                                            }
                                                            t5.j.n(decodeStream2);
                                                            File file = new File(musicNotifyActivity.getFilesDir(), "skins");
                                                            file.mkdirs();
                                                            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "music_wp.png"));
                                                            try {
                                                                decodeStream2.compress(Bitmap.CompressFormat.PNG, 92, fileOutputStream);
                                                                t5.j.y(fileOutputStream, null);
                                                                S = Boolean.TRUE;
                                                                Object obj2 = Boolean.FALSE;
                                                                if (S instanceof g6.g) {
                                                                    S = obj2;
                                                                }
                                                                z8 = ((Boolean) S).booleanValue();
                                                                if (z8) {
                                                                    Toast.makeText(musicNotifyActivity, "图片导入失败，请换一张试试", 0).show();
                                                                } else {
                                                                    Toast.makeText(musicNotifyActivity, "横屏壁纸已设置", 0).show();
                                                                }
                                                                musicNotifyActivity.t();
                                                                musicNotifyActivity.u();
                                                                return;
                                                            } finally {
                                                            }
                                                        }
                                                    } finally {
                                                        try {
                                                            throw th;
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            }
                                            i11 = i15;
                                        }
                                    }
                                } finally {
                                }
                            }
                            z8 = false;
                            if (z8) {
                            }
                            musicNotifyActivity.t();
                            musicNotifyActivity.u();
                            return;
                        }
                        return;
                }
            }
        }, new c(i10));
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("系统通知");
        ScrollView scrollView = new ScrollView(this);
        setContentView(scrollView);
        Object obj = e.f12568a;
        scrollView.setBackgroundColor(a0.c.a(this, 2131099684));
        LinearLayout linearLayout = new LinearLayout(this);
        int i9 = 1;
        linearLayout.setOrientation(1);
        int i10 = 14;
        linearLayout.setPadding(s(14), s(14), s(14), s(20));
        scrollView.addView(linearLayout);
        linearLayout.addView(w("音乐通知栏"));
        LinearLayout q8 = q();
        int i11 = 0;
        q8.addView(v(new r4(this, i11)));
        q8.addView(r());
        q8.addView(v(new r4(this, i9)));
        linearLayout.addView(q8);
        linearLayout.addView(w("通知栏横屏壁纸"));
        LinearLayout q9 = q();
        q9.addView(v(new r4(this, 2)));
        q9.addView(r());
        f[] fVarArr = {new f("添加壁纸", new s4(this, i11)), new f("清除壁纸", new s4(this, i9))};
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        boolean z8 = true;
        int i12 = 0;
        while (i12 < 2) {
            f fVar = fVarArr[i12];
            String str = (String) fVar.f5260b;
            a aVar = (a) fVar.f5261c;
            if (!z8) {
                View view = new View(this);
                view.setLayoutParams(new LinearLayout.LayoutParams(s(8), 1));
                linearLayout2.addView(view);
            }
            TextView textView = new TextView(this);
            textView.setText(str);
            textView.setTextSize(12.0f);
            Context context = textView.getContext();
            Object obj2 = e.f12568a;
            textView.setTextColor(a0.c.a(context, 2131099681));
            textView.setGravity(17);
            textView.setBackground(a0.b.b(textView.getContext(), 2131230869));
            textView.setPadding(s(14), s(8), s(14), s(8));
            textView.setOnClickListener(new p(aVar, i10));
            linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            i12++;
            z8 = false;
        }
        q9.addView(linearLayout2);
        linearLayout.addView(q9);
        TextView textView2 = new TextView(this);
        textView2.setText("提示：音乐通知栏在暂停时仍保留，划掉通知即停止显示；壁纸仅保存在本机。");
        textView2.setTextSize(10.0f);
        textView2.setTextColor(a0.c.a(this, 2131100437));
        textView2.setPadding(s(6), s(10), s(6), 0);
        linearLayout.addView(textView2);
        t();
        u();
    }

    public final LinearLayout q() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Context context = linearLayout.getContext();
        Object obj = e.f12568a;
        linearLayout.setBackground(a0.b.b(context, 2131230860));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public final View r() {
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, s(1)));
        Context context = view.getContext();
        Object obj = e.f12568a;
        view.setBackgroundColor(a0.c.a(context, 2131099742));
        return view;
    }

    public final int s(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void t() {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 33) {
            TextView textView = this.M;
            if (textView != null) {
                textView.setText(i9 < 33 || checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 ? "✅ 通知权限已授予" : "⚠️ 未授予通知权限，点击授权");
                return;
            } else {
                j.L0("permBtn");
                throw null;
            }
        }
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setText("✅ 通知权限已授予");
        } else {
            j.L0("permBtn");
            throw null;
        }
    }

    public final void u() {
        Bitmap o02 = j5.e.o0(this, 800);
        if (o02 != null) {
            ImageView imageView = this.L;
            if (imageView != null) {
                imageView.setImageBitmap(o02);
                return;
            } else {
                j.L0("wpPreview");
                throw null;
            }
        }
        ImageView imageView2 = this.L;
        if (imageView2 != null) {
            imageView2.setImageResource(2131230968);
        } else {
            j.L0("wpPreview");
            throw null;
        }
    }

    public final LinearLayout v(l lVar) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(s(12), s(10), s(12), s(10));
        ((r4) lVar).invoke(linearLayout);
        return linearLayout;
    }

    public final TextView w(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(a0.c.a(context, 2131100437));
        textView.setPadding(s(6), s(14), s(6), s(6));
        return textView;
    }
}
