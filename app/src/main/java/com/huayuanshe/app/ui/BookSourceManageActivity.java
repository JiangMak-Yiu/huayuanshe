package com.huayuanshe.app.ui;

import a0.c;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.huayuanshe.app.data.BookSourceStore;
import com.huayuanshe.app.ui.BookSourceManageActivity;
import d6.m;
import e6.b0;
import f.n;
import g6.f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import t5.j;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class BookSourceManageActivity extends n {
    public static final /* synthetic */ int M = 0;
    public LinearLayout L;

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
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d6.k

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookSourceManageActivity f2989c;

            {
                this.f2989c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                BookSourceManageActivity bookSourceManageActivity = this.f2989c;
                switch (i11) {
                    case 0:
                        int i12 = BookSourceManageActivity.M;
                        t5.j.r(bookSourceManageActivity, "this$0");
                        bookSourceManageActivity.finish();
                        break;
                    default:
                        int i13 = BookSourceManageActivity.M;
                        t5.j.r(bookSourceManageActivity, "this$0");
                        EditText editText = new EditText(bookSourceManageActivity);
                        editText.setHint("粘贴书源 JSON 链接（http/https）或直接粘贴 JSON 内容");
                        editText.setTextSize(12.0f);
                        editText.setMinLines(3);
                        editText.setMaxLines(6);
                        editText.setGravity(48);
                        editText.setPadding(bookSourceManageActivity.q(10), bookSourceManageActivity.q(8), bookSourceManageActivity.q(10), bookSourceManageActivity.q(8));
                        LinearLayout linearLayout3 = new LinearLayout(bookSourceManageActivity);
                        linearLayout3.setOrientation(1);
                        linearLayout3.setPadding(bookSourceManageActivity.q(20), bookSourceManageActivity.q(8), bookSourceManageActivity.q(20), 0);
                        linearLayout3.addView(editText);
                        f.j view2 = new f.j(bookSourceManageActivity).setTitle("导入书源").setView(linearLayout3);
                        view2.d("导入", new d(editText, 1, bookSourceManageActivity));
                        view2.b("取消", null);
                        view2.e();
                        break;
                }
            }
        });
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("书源管理");
        textView2.setTextSize(17.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setTextColor(c.a(textView2.getContext(), 2131100436));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("＋ 导入");
        textView3.setTextSize(13.0f);
        textView3.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(14.0f * getResources().getDisplayMetrics().density);
        gradientDrawable.setColor(c.a(textView3.getContext(), 2131099681));
        textView3.setBackground(gradientDrawable);
        textView3.setPadding(q(12), q(7), q(12), q(7));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: d6.k

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookSourceManageActivity f2989c;

            {
                this.f2989c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                BookSourceManageActivity bookSourceManageActivity = this.f2989c;
                switch (i11) {
                    case 0:
                        int i12 = BookSourceManageActivity.M;
                        t5.j.r(bookSourceManageActivity, "this$0");
                        bookSourceManageActivity.finish();
                        break;
                    default:
                        int i13 = BookSourceManageActivity.M;
                        t5.j.r(bookSourceManageActivity, "this$0");
                        EditText editText = new EditText(bookSourceManageActivity);
                        editText.setHint("粘贴书源 JSON 链接（http/https）或直接粘贴 JSON 内容");
                        editText.setTextSize(12.0f);
                        editText.setMinLines(3);
                        editText.setMaxLines(6);
                        editText.setGravity(48);
                        editText.setPadding(bookSourceManageActivity.q(10), bookSourceManageActivity.q(8), bookSourceManageActivity.q(10), bookSourceManageActivity.q(8));
                        LinearLayout linearLayout3 = new LinearLayout(bookSourceManageActivity);
                        linearLayout3.setOrientation(1);
                        linearLayout3.setPadding(bookSourceManageActivity.q(20), bookSourceManageActivity.q(8), bookSourceManageActivity.q(20), 0);
                        linearLayout3.addView(editText);
                        f.j view2 = new f.j(bookSourceManageActivity).setTitle("导入书源").setView(linearLayout3);
                        view2.d("导入", new d(editText, 1, bookSourceManageActivity));
                        view2.b("取消", null);
                        view2.e();
                        break;
                }
            }
        });
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        ScrollView scrollView = new ScrollView(this);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(q(14), q(10), q(14), q(24));
        this.L = linearLayout3;
        scrollView.addView(linearLayout3);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayout);
        s();
    }

    public final int q(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void r(String str) {
        f m0import = BookSourceStore.INSTANCE.m0import(this, str);
        int intValue = ((Number) m0import.f5260b).intValue();
        int intValue2 = ((Number) m0import.f5261c).intValue();
        if (intValue == 0 && intValue2 == 0) {
            Toast.makeText(this, "未识别到有效书源，请检查 JSON", 1).show();
            return;
        }
        s();
        Toast.makeText(this, "导入完成：新增 " + intValue + " 个，更新 " + intValue2 + " 个", 0).show();
    }

    public final void s() {
        int i9;
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            j.L0("listBox");
            throw null;
        }
        linearLayout.removeAllViews();
        List<BookSourceStore.Source> list = BookSourceStore.INSTANCE.list(this);
        int i10 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            i9 = 0;
        } else {
            Iterator<T> it = list.iterator();
            i9 = 0;
            while (it.hasNext()) {
                if (b0.l((BookSourceStore.Source) it.next()) && (i9 = i9 + 1) < 0) {
                    j5.e.j0();
                    throw null;
                }
            }
        }
        TextView textView = new TextView(this);
        textView.setText("共 " + list.size() + " 个书源 · " + i9 + " 个可在线搜索阅读\n支持阅读（Legado）书源：CSS / XPath / JSON 规则；含 JS 的书源会自动跳过");
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(c.a(context, 2131100437));
        textView.setLineSpacing(getResources().getDisplayMetrics().density * 2.0f, 1.0f);
        int i11 = 8;
        textView.setPadding(0, 0, 0, q(8));
        LinearLayout linearLayout2 = this.L;
        if (linearLayout2 == null) {
            j.L0("listBox");
            throw null;
        }
        linearLayout2.addView(textView);
        int i12 = 10;
        if (list.isEmpty()) {
            LinearLayout linearLayout3 = this.L;
            if (linearLayout3 == null) {
                j.L0("listBox");
                throw null;
            }
            TextView textView2 = new TextView(this);
            textView2.setText("还没有书源。点右上角「＋ 导入」，粘贴阅读书源 JSON 链接或内容。");
            textView2.setTextSize(12.0f);
            textView2.setTextColor(c.a(textView2.getContext(), 2131100437));
            textView2.setPadding(q(4), q(10), q(4), q(10));
            linearLayout3.addView(textView2);
        }
        for (final BookSourceStore.Source source : list) {
            boolean l8 = b0.l(source);
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(1);
            GradientDrawable d9 = android.support.v4.media.c.d(linearLayout4, q(12), q(i12), q(12), q(i12));
            d9.setCornerRadius(getResources().getDisplayMetrics().density * 10.0f);
            d9.setColor(-1);
            linearLayout4.setBackground(d9);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = q(i11);
            linearLayout4.setLayoutParams(layoutParams);
            LinearLayout linearLayout5 = new LinearLayout(this);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(16);
            TextView textView3 = new TextView(this);
            textView3.setText(source.getName());
            textView3.setTextSize(14.0f);
            textView3.setTypeface(textView3.getTypeface(), 1);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            textView3.setTextColor(c.a(textView3.getContext(), 2131100436));
            linearLayout5.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            Switch r8 = new Switch(this);
            r8.setChecked(source.getEnabled());
            r8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: d6.l
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                    int i13 = BookSourceManageActivity.M;
                    BookSourceManageActivity bookSourceManageActivity = BookSourceManageActivity.this;
                    t5.j.r(bookSourceManageActivity, "this$0");
                    BookSourceStore.Source source2 = source;
                    t5.j.r(source2, "$src");
                    BookSourceStore.INSTANCE.setEnabled(bookSourceManageActivity, source2.getUrl(), z8);
                    bookSourceManageActivity.s();
                }
            });
            linearLayout5.addView(r8);
            linearLayout4.addView(linearLayout5);
            TextView textView4 = new TextView(this);
            StringBuilder sb = new StringBuilder();
            if (!a7.n.t1(source.getGroup())) {
                sb.append(source.getGroup() + " · ");
            }
            sb.append(l8 ? "可在线搜索" : "含 JS 规则，暂不支持");
            sb.append(" · " + source.getUrl());
            String sb2 = sb.toString();
            j.q(sb2, "toString(...)");
            textView4.setText(sb2);
            textView4.setTextSize(10.0f);
            textView4.setMaxLines(1);
            textView4.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            textView4.setTextColor(l8 ? c.a(textView4.getContext(), 2131100437) : -3705088);
            textView4.setPadding(0, q(2), 0, 0);
            linearLayout4.addView(textView4);
            linearLayout4.setOnLongClickListener(new m(this, i10, source));
            LinearLayout linearLayout6 = this.L;
            if (linearLayout6 == null) {
                j.L0("listBox");
                throw null;
            }
            linearLayout6.addView(linearLayout4);
            i11 = 8;
            i12 = 10;
        }
    }
}
