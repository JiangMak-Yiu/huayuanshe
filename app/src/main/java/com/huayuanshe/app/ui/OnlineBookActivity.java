package com.huayuanshe.app.ui;

import a0.c;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.huayuanshe.app.data.BookSourceStore;
import d6.o3;
import d6.v4;
import d6.w4;
import d6.z4;
import e6.q;
import f.n;
import g6.j;
import java.util.Iterator;
import java.util.List;
import q7.v;
import z.e;
import z5.a;

/* loaded from: /root/hys/unzip/classes.dex */
public final class OnlineBookActivity extends n {
    public static final /* synthetic */ int V = 0;
    public BookSourceStore.Source L;
    public List R;
    public ListView S;
    public TextView T;
    public String M = "";
    public String N = "";
    public String O = "";
    public String P = "";
    public String Q = "";
    public final j U = new j(o3.f3111j);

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
        String stringExtra3 = getIntent().getStringExtra("name");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.N = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("author");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.O = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("cover");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.P = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra("intro");
        this.Q = stringExtra6 != null ? stringExtra6 : "";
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
        int i9 = 1;
        if (source == null) {
            Toast.makeText(this, "书源不存在，请重新导入", 1).show();
            finish();
            return;
        }
        this.L = source;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Object obj2 = e.f12568a;
        linearLayout.setBackgroundColor(c.a(this, 2131099684));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(q(12), q(10), q(12), q(10));
        linearLayout2.setBackgroundColor(-1);
        TextView textView = new TextView(this);
        textView.setText("‹");
        textView.setTextSize(26.0f);
        textView.setTextColor(c.a(textView.getContext(), 2131100436));
        textView.setPadding(q(6), 0, q(14), 0);
        textView.setOnClickListener(new v4(this, 0));
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        String str = this.N;
        if (a7.n.t1(str)) {
            str = "书籍详情";
        }
        textView2.setText(str);
        textView2.setTextSize(16.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTextColor(c.a(textView2.getContext(), 2131100436));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        BookSourceStore.Source source2 = this.L;
        if (source2 == null) {
            t5.j.L0("source");
            throw null;
        }
        textView3.setText(source2.getName());
        textView3.setTextSize(11.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setTextColor(c.a(textView3.getContext(), 2131099681));
        int i10 = 2;
        textView3.setPadding(q(6), 0, q(2), 0);
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        ListView listView = new ListView(this);
        listView.setDivider(null);
        listView.setBackgroundColor(c.a(this, 2131099684));
        this.S = listView;
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(q(14), q(12), q(14), q(6));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        ImageView imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        v vVar = q.f4155a;
        String str2 = this.N;
        imageView.setImageBitmap(q.d(str2, str2));
        linearLayout4.addView(imageView, new LinearLayout.LayoutParams(q(84), q(112)));
        if (!a7.n.t1(this.P)) {
            q.f(this, this.P, new z4(imageView, 0));
        }
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayout5.setPadding(q(12), 0, 0, 0);
        TextView textView4 = new TextView(this);
        textView4.setText(this.N);
        textView4.setTextSize(17.0f);
        textView4.setTypeface(textView4.getTypeface(), 1);
        textView4.setTextColor(c.a(textView4.getContext(), 2131100436));
        linearLayout5.addView(textView4);
        TextView textView5 = new TextView(this);
        String str3 = this.O;
        if (a7.n.t1(str3)) {
            str3 = "佚名";
        }
        textView5.setText(str3);
        textView5.setTextSize(12.0f);
        textView5.setTextColor(c.a(textView5.getContext(), 2131100437));
        textView5.setPadding(0, q(3), 0, 0);
        linearLayout5.addView(textView5);
        TextView textView6 = new TextView(this);
        BookSourceStore.Source source3 = this.L;
        if (source3 == null) {
            t5.j.L0("source");
            throw null;
        }
        textView6.setText("来源：" + source3.getName());
        textView6.setTextSize(11.0f);
        textView6.setTextColor(c.a(textView6.getContext(), 2131099681));
        textView6.setPadding(0, q(3), 0, 0);
        linearLayout5.addView(textView6);
        linearLayout4.addView(linearLayout5, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(linearLayout4);
        if (!a7.n.t1(this.Q)) {
            TextView textView7 = new TextView(this);
            textView7.setText(this.Q);
            textView7.setTextSize(11.0f);
            textView7.setMaxLines(4);
            textView7.setEllipsize(TextUtils.TruncateAt.END);
            textView7.setTextColor(-8746107);
            textView7.setLineSpacing(1.5f * getResources().getDisplayMetrics().density, 1.0f);
            textView7.setPadding(0, q(8), 0, 0);
            textView7.setOnClickListener(new w4(textView7, 0));
            linearLayout3.addView(textView7);
        }
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(0, q(10), 0, q(4));
        TextView textView8 = new TextView(this);
        textView8.setText("▶ 从第一章开始");
        textView8.setTextSize(13.0f);
        textView8.setTextColor(-1);
        textView8.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDisplayMetrics().density * 16.0f);
        gradientDrawable.setColor(c.a(textView8.getContext(), 2131099681));
        textView8.setBackground(gradientDrawable);
        textView8.setPadding(q(14), q(8), q(14), q(8));
        textView8.setOnClickListener(new v4(this, i9));
        linearLayout6.addView(textView8);
        TextView textView9 = new TextView(this);
        textView9.setText("正在加载目录…");
        textView9.setTextSize(13.0f);
        textView9.setTextColor(c.a(textView9.getContext(), 2131099681));
        textView9.setPadding(q(10), 0, 0, 0);
        textView9.setGravity(16);
        textView9.setOnClickListener(new v4(this, i10));
        this.T = textView9;
        linearLayout6.addView(textView9, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(linearLayout6);
        TextView textView10 = new TextView(this);
        textView10.setId(View.generateViewId());
        textView10.setText("目录");
        textView10.setTextSize(14.0f);
        textView10.setTypeface(textView10.getTypeface(), 1);
        textView10.setTextColor(c.a(textView10.getContext(), 2131100436));
        textView10.setPadding(0, q(12), 0, q(4));
        linearLayout3.addView(textView10);
        ListView listView2 = this.S;
        if (listView2 == null) {
            t5.j.L0("listView");
            throw null;
        }
        listView2.addHeaderView(linearLayout3, null, false);
        View view = this.S;
        if (view == null) {
            t5.j.L0("listView");
            throw null;
        }
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayout);
        new Thread(new a(3, this)).start();
    }

    public final int q(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void r(int i9) {
        List list = this.R;
        if (list == null) {
            t5.j.L0("chapters");
            throw null;
        }
        if (list.isEmpty()) {
            Toast.makeText(this, "目录还没加载好", 0).show();
            return;
        }
        if (this.R == null) {
            t5.j.L0("chapters");
            throw null;
        }
        int i10 = j5.e.i(i9, 0, r0.size() - 1);
        Intent intent = new Intent(this, (Class<?>) OnlineReaderActivity.class);
        BookSourceStore.Source source = this.L;
        if (source != null) {
            startActivity(intent.putExtra("sourceUrl", source.getUrl()).putExtra("bookUrl", this.M).putExtra("bookName", this.N).putExtra("index", i10));
        } else {
            t5.j.L0("source");
            throw null;
        }
    }

    public final String s() {
        BookSourceStore.Source source = this.L;
        if (source == null) {
            t5.j.L0("source");
            throw null;
        }
        String hexString = Integer.toHexString((source.getUrl() + "|" + this.M).hashCode());
        t5.j.q(hexString, "toHexString(...)");
        return hexString;
    }
}
