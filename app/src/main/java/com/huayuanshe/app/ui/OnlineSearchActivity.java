package com.huayuanshe.app.ui;

import a0.c;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.huayuanshe.app.data.BookSourceStore;
import com.huayuanshe.app.ui.BookSourceManageActivity;
import com.huayuanshe.app.ui.OnlineSearchActivity;
import d6.o3;
import e6.b0;
import f.n;
import g6.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import p.a;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class OnlineSearchActivity extends n {
    public static final /* synthetic */ int Q = 0;
    public EditText L;
    public LinearLayout M;
    public TextView N;
    public final j O = new j(o3.r);
    public boolean P;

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
        linearLayout2.setPadding(q(12), q(10), q(12), q(10));
        linearLayout2.setBackgroundColor(-1);
        TextView textView = new TextView(this);
        textView.setText("‹");
        textView.setTextSize(26.0f);
        textView.setTextColor(c.a(textView.getContext(), 2131100436));
        textView.setPadding(q(6), 0, q(14), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d6.f5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ OnlineSearchActivity f2856c;

            {
                this.f2856c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                OnlineSearchActivity onlineSearchActivity = this.f2856c;
                switch (i11) {
                    case 0:
                        int i12 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        onlineSearchActivity.finish();
                        return;
                    case 1:
                        int i13 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        onlineSearchActivity.startActivity(new Intent(onlineSearchActivity, (Class<?>) BookSourceManageActivity.class));
                        return;
                    default:
                        int i14 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        if (onlineSearchActivity.P) {
                            return;
                        }
                        EditText editText = onlineSearchActivity.L;
                        if (editText == null) {
                            t5.j.L0("etKw");
                            throw null;
                        }
                        String obj2 = a7.n.V1(editText.getText().toString()).toString();
                        if (obj2.length() == 0) {
                            Toast.makeText(onlineSearchActivity, "请输入书名或作者", 0).show();
                            return;
                        }
                        List<BookSourceStore.Source> enabled = BookSourceStore.INSTANCE.enabled(onlineSearchActivity);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : enabled) {
                            if (e6.b0.l((BookSourceStore.Source) obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            TextView textView2 = onlineSearchActivity.N;
                            if (textView2 == null) {
                                t5.j.L0("status");
                                throw null;
                            }
                            textView2.setText("没有可用书源，请先导入书源");
                            Toast.makeText(onlineSearchActivity, "请先在「书源管理」导入书源", 0).show();
                            return;
                        }
                        onlineSearchActivity.P = true;
                        LinearLayout linearLayout3 = onlineSearchActivity.M;
                        if (linearLayout3 == null) {
                            t5.j.L0("resultBox");
                            throw null;
                        }
                        linearLayout3.removeAllViews();
                        TextView textView3 = onlineSearchActivity.N;
                        if (textView3 == null) {
                            t5.j.L0("status");
                            throw null;
                        }
                        textView3.setText("正在搜索 0/" + arrayList.size() + " 个书源…");
                        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(6);
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        List synchronizedList = Collections.synchronizedList(new ArrayList());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            newFixedThreadPool.execute(new y1(onlineSearchActivity, synchronizedList, atomicInteger, (BookSourceStore.Source) it.next(), obj2, arrayList));
                        }
                        newFixedThreadPool.shutdown();
                        return;
                }
            }
        });
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("书源搜索");
        textView2.setTextSize(17.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setTextColor(c.a(textView2.getContext(), 2131100436));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("书源管理");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(c.a(textView3.getContext(), 2131099681));
        textView3.setPadding(q(10), q(6), q(2), q(6));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: d6.f5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ OnlineSearchActivity f2856c;

            {
                this.f2856c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                OnlineSearchActivity onlineSearchActivity = this.f2856c;
                switch (i11) {
                    case 0:
                        int i12 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        onlineSearchActivity.finish();
                        return;
                    case 1:
                        int i13 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        onlineSearchActivity.startActivity(new Intent(onlineSearchActivity, (Class<?>) BookSourceManageActivity.class));
                        return;
                    default:
                        int i14 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        if (onlineSearchActivity.P) {
                            return;
                        }
                        EditText editText = onlineSearchActivity.L;
                        if (editText == null) {
                            t5.j.L0("etKw");
                            throw null;
                        }
                        String obj2 = a7.n.V1(editText.getText().toString()).toString();
                        if (obj2.length() == 0) {
                            Toast.makeText(onlineSearchActivity, "请输入书名或作者", 0).show();
                            return;
                        }
                        List<BookSourceStore.Source> enabled = BookSourceStore.INSTANCE.enabled(onlineSearchActivity);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : enabled) {
                            if (e6.b0.l((BookSourceStore.Source) obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            TextView textView22 = onlineSearchActivity.N;
                            if (textView22 == null) {
                                t5.j.L0("status");
                                throw null;
                            }
                            textView22.setText("没有可用书源，请先导入书源");
                            Toast.makeText(onlineSearchActivity, "请先在「书源管理」导入书源", 0).show();
                            return;
                        }
                        onlineSearchActivity.P = true;
                        LinearLayout linearLayout3 = onlineSearchActivity.M;
                        if (linearLayout3 == null) {
                            t5.j.L0("resultBox");
                            throw null;
                        }
                        linearLayout3.removeAllViews();
                        TextView textView32 = onlineSearchActivity.N;
                        if (textView32 == null) {
                            t5.j.L0("status");
                            throw null;
                        }
                        textView32.setText("正在搜索 0/" + arrayList.size() + " 个书源…");
                        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(6);
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        List synchronizedList = Collections.synchronizedList(new ArrayList());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            newFixedThreadPool.execute(new y1(onlineSearchActivity, synchronizedList, atomicInteger, (BookSourceStore.Source) it.next(), obj2, arrayList));
                        }
                        newFixedThreadPool.shutdown();
                        return;
                }
            }
        });
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(q(14), q(8), q(14), q(10));
        EditText editText = new EditText(this);
        editText.setHint("输入书名 / 作者");
        editText.setTextSize(14.0f);
        editText.setSingleLine(true);
        editText.setPadding(q(12), q(9), q(12), q(9));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDisplayMetrics().density * 18.0f);
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(q(1), -2563362);
        editText.setBackground(gradientDrawable);
        this.L = editText;
        linearLayout3.addView(editText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this);
        textView4.setText("搜索");
        textView4.setTextSize(14.0f);
        textView4.setTextColor(-1);
        textView4.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(getResources().getDisplayMetrics().density * 16.0f);
        gradientDrawable2.setColor(c.a(textView4.getContext(), 2131099681));
        textView4.setBackground(gradientDrawable2);
        textView4.setPadding(q(18), q(9), q(18), q(9));
        final int i11 = 2;
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: d6.f5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ OnlineSearchActivity f2856c;

            {
                this.f2856c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i11;
                OnlineSearchActivity onlineSearchActivity = this.f2856c;
                switch (i112) {
                    case 0:
                        int i12 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        onlineSearchActivity.finish();
                        return;
                    case 1:
                        int i13 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        onlineSearchActivity.startActivity(new Intent(onlineSearchActivity, (Class<?>) BookSourceManageActivity.class));
                        return;
                    default:
                        int i14 = OnlineSearchActivity.Q;
                        t5.j.r(onlineSearchActivity, "this$0");
                        if (onlineSearchActivity.P) {
                            return;
                        }
                        EditText editText2 = onlineSearchActivity.L;
                        if (editText2 == null) {
                            t5.j.L0("etKw");
                            throw null;
                        }
                        String obj2 = a7.n.V1(editText2.getText().toString()).toString();
                        if (obj2.length() == 0) {
                            Toast.makeText(onlineSearchActivity, "请输入书名或作者", 0).show();
                            return;
                        }
                        List<BookSourceStore.Source> enabled = BookSourceStore.INSTANCE.enabled(onlineSearchActivity);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : enabled) {
                            if (e6.b0.l((BookSourceStore.Source) obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            TextView textView22 = onlineSearchActivity.N;
                            if (textView22 == null) {
                                t5.j.L0("status");
                                throw null;
                            }
                            textView22.setText("没有可用书源，请先导入书源");
                            Toast.makeText(onlineSearchActivity, "请先在「书源管理」导入书源", 0).show();
                            return;
                        }
                        onlineSearchActivity.P = true;
                        LinearLayout linearLayout32 = onlineSearchActivity.M;
                        if (linearLayout32 == null) {
                            t5.j.L0("resultBox");
                            throw null;
                        }
                        linearLayout32.removeAllViews();
                        TextView textView32 = onlineSearchActivity.N;
                        if (textView32 == null) {
                            t5.j.L0("status");
                            throw null;
                        }
                        textView32.setText("正在搜索 0/" + arrayList.size() + " 个书源…");
                        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(6);
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        List synchronizedList = Collections.synchronizedList(new ArrayList());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            newFixedThreadPool.execute(new y1(onlineSearchActivity, synchronizedList, atomicInteger, (BookSourceStore.Source) it.next(), obj2, arrayList));
                        }
                        newFixedThreadPool.shutdown();
                        return;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(q(8));
        textView4.setLayoutParams(layoutParams);
        linearLayout3.addView(textView4);
        linearLayout.addView(linearLayout3);
        TextView textView5 = new TextView(this);
        textView5.setText("");
        textView5.setTextSize(11.0f);
        textView5.setTextColor(c.a(textView5.getContext(), 2131100437));
        textView5.setPadding(q(16), q(6), q(16), q(2));
        this.N = textView5;
        linearLayout.addView(textView5);
        ScrollView scrollView = new ScrollView(this);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(q(14), q(6), q(14), q(24));
        this.M = linearLayout4;
        scrollView.addView(linearLayout4);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayout);
        List<BookSourceStore.Source> enabled = BookSourceStore.INSTANCE.enabled(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : enabled) {
            if (b0.l((BookSourceStore.Source) obj2)) {
                arrayList.add(obj2);
            }
        }
        TextView textView6 = this.N;
        if (textView6 == null) {
            t5.j.L0("status");
            throw null;
        }
        textView6.setText(arrayList.isEmpty() ? "还没有可用书源，请先到「书源管理」导入" : a.c("已就绪：", arrayList.size(), " 个书源可搜索"));
    }

    public final int q(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }
}
