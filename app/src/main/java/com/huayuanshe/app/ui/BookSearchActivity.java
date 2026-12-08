package com.huayuanshe.app.ui;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.huayuanshe.app.ui.BookSearchActivity;
import d6.b;
import f.n;
import f4.i0;
import g6.f;
import j5.e;
import java.util.Iterator;
import java.util.List;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class BookSearchActivity extends n {
    public static final /* synthetic */ int Q = 0;
    public EditText L;
    public TextView M;
    public LinearLayout N;
    public boolean O;
    public final int P = Color.parseColor("#FF1F6F5C");

    public static int s(List list) {
        int i9 = 0;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((!a7.n.t1((CharSequence) ((f) it.next()).f5261c)) && (i9 = i9 + 1) < 0) {
                    e.j0();
                    throw null;
                }
            }
        }
        return i9;
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this);
        final int i9 = 1;
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#FFF7F9F8"));
        LinearLayout linearLayout2 = new LinearLayout(this);
        final int i10 = 0;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        int i11 = this.P;
        linearLayout2.setBackgroundColor(i11);
        linearLayout2.setPadding(r(12), r(12), r(12), r(12));
        TextView textView = new TextView(this);
        textView.setText("‹");
        textView.setTextSize(24.0f);
        textView.setTextColor(-1);
        textView.setPadding(r(4), 0, r(10), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d6.a

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookSearchActivity f2719c;

            {
                this.f2719c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i10;
                BookSearchActivity bookSearchActivity = this.f2719c;
                switch (i12) {
                    case 0:
                        int i13 = BookSearchActivity.Q;
                        t5.j.r(bookSearchActivity, "this$0");
                        bookSearchActivity.finish();
                        break;
                    default:
                        int i14 = BookSearchActivity.Q;
                        t5.j.r(bookSearchActivity, "this$0");
                        bookSearchActivity.q();
                        break;
                }
            }
        });
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("网络搜书");
        textView2.setTextSize(17.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(textView2.getTypeface(), 1);
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("书源：AU文学");
        textView3.setTextSize(11.0f);
        textView3.setTextColor(-855638017);
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(r(12), r(10), r(12), r(6));
        EditText editText = new EditText(this);
        editText.setHint("输入书名，如：斗破苍穹");
        editText.setTextSize(14.0f);
        editText.setSingleLine(true);
        editText.setPadding(r(12), r(8), r(12), r(8));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(r(18));
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(r(1), -2563362);
        editText.setBackground(gradientDrawable);
        this.L = editText;
        linearLayout3.addView(editText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this);
        textView4.setText("搜索");
        textView4.setTextSize(14.0f);
        textView4.setTextColor(-1);
        textView4.setGravity(17);
        textView4.setPadding(r(18), r(9), r(18), r(9));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(r(18));
        gradientDrawable2.setColor(i11);
        textView4.setBackground(gradientDrawable2);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: d6.a

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookSearchActivity f2719c;

            {
                this.f2719c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i9;
                BookSearchActivity bookSearchActivity = this.f2719c;
                switch (i12) {
                    case 0:
                        int i13 = BookSearchActivity.Q;
                        t5.j.r(bookSearchActivity, "this$0");
                        bookSearchActivity.finish();
                        break;
                    default:
                        int i14 = BookSearchActivity.Q;
                        t5.j.r(bookSearchActivity, "this$0");
                        bookSearchActivity.q();
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(r(8));
        linearLayout3.addView(textView4, layoutParams);
        linearLayout.addView(linearLayout3);
        TextView textView5 = new TextView(this);
        textView5.setText("支持按书名搜索三方书站，找到后可直接抓取全本，用书苑阅读器纯净阅读");
        textView5.setTextSize(12.0f);
        textView5.setTextColor(-8746107);
        textView5.setPadding(r(16), r(2), r(16), r(8));
        this.M = textView5;
        linearLayout.addView(textView5);
        ScrollView scrollView = new ScrollView(this);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(r(12), 0, r(12), r(24));
        this.N = linearLayout4;
        scrollView.addView(linearLayout4);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayout);
        EditText editText2 = this.L;
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new b(i10, this));
        } else {
            j.L0("etKeyword");
            throw null;
        }
    }

    public final void q() {
        if (this.O) {
            return;
        }
        EditText editText = this.L;
        if (editText == null) {
            j.L0("etKeyword");
            throw null;
        }
        String obj = a7.n.V1(editText.getText().toString()).toString();
        if (obj.length() == 0) {
            Toast.makeText(this, "请输入书名", 0).show();
            return;
        }
        this.O = true;
        LinearLayout linearLayout = this.N;
        if (linearLayout == null) {
            j.L0("listBox");
            throw null;
        }
        linearLayout.removeAllViews();
        TextView textView = this.M;
        if (textView == null) {
            j.L0("tvStatus");
            throw null;
        }
        textView.setText("正在搜索「" + obj + "」…");
        new Thread(new i0(this, 6, obj)).start();
    }

    public final int r(int i9) {
        return (int) (getResources().getDisplayMetrics().density * i9);
    }
}
