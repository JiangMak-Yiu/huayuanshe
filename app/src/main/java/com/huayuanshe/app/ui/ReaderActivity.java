package com.huayuanshe.app.ui;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.huayuanshe.app.data.Bookshelf;
import com.huayuanshe.app.ui.ReaderActivity;
import d6.g3;
import d6.p;
import d6.p5;
import d6.s5;
import d6.t5;
import d6.u5;
import d6.v5;
import d6.y4;
import f.n;
import f4.i0;
import h6.m;
import h6.o;
import j5.e;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class ReaderActivity extends n {
    public static final t5 Companion = new t5();
    public u5 L;
    public TextView M;
    public LinearLayout N;
    public LinearLayout O;
    public View P;
    public SeekBar Q;
    public TextView R;
    public boolean S;
    public View T;
    public LinearLayout U;
    public ListView V;
    public y4 W;
    public TextView X;
    public boolean Y;
    public boolean Z;

    /* renamed from: d0, reason: collision with root package name */
    public float f2554d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f2555e0;

    /* renamed from: h0, reason: collision with root package name */
    public int f2558h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f2559i0;

    /* renamed from: n0, reason: collision with root package name */
    public int f2564n0;

    /* renamed from: a0, reason: collision with root package name */
    public String f2551a0 = "";

    /* renamed from: b0, reason: collision with root package name */
    public String f2552b0 = "";

    /* renamed from: c0, reason: collision with root package name */
    public boolean f2553c0 = true;

    /* renamed from: f0, reason: collision with root package name */
    public String f2556f0 = "";

    /* renamed from: g0, reason: collision with root package name */
    public final ArrayList f2557g0 = new ArrayList();

    /* renamed from: j0, reason: collision with root package name */
    public List f2560j0 = o.f5543b;

    /* renamed from: k0, reason: collision with root package name */
    public String f2561k0 = "";

    /* renamed from: l0, reason: collision with root package name */
    public float f2562l0 = 44.0f;

    /* renamed from: m0, reason: collision with root package name */
    public float f2563m0 = 1.5f;

    /* renamed from: o0, reason: collision with root package name */
    public final List f2565o0 = e.I("米黄", "白", "竹青夜", "夜间");

    /* renamed from: p0, reason: collision with root package name */
    public final List f2566p0 = e.I(new int[]{Color.parseColor("#FFF7EFD9"), Color.parseColor("#FF3B3B35"), 0, 0}, new int[]{Color.parseColor("#FFFFFFFF"), Color.parseColor("#FF222222"), 0, 0}, new int[]{Color.parseColor("#FF0F2A23"), Color.parseColor("#FFCFE3D8"), 0, 0}, new int[]{Color.parseColor("#FF121212"), Color.parseColor("#FFB9B9B9"), 0, 0});

    /* renamed from: q0, reason: collision with root package name */
    public final int f2567q0 = Color.parseColor("#FF1F6F5C");

    public static final TextView q(LinearLayout linearLayout, ReaderActivity readerActivity, String str, v5 v5Var) {
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, readerActivity.u(10), 0, readerActivity.u(4));
        textView.setOnClickListener(new p(v5Var, 18));
        return textView;
    }

    public final void A() {
        int i9;
        if ((this.f2551a0.length() == 0) || this.f2560j0.isEmpty()) {
            return;
        }
        int length = (int) ((this.f2554d0 * this.f2551a0.length()) - r());
        List list = this.f2560j0;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                i9 = -1;
                break;
            } else {
                if (((Number) listIterator.previous()).intValue() <= length) {
                    i9 = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (i9 < 0) {
            i9 = 0;
        }
        this.f2559i0 = e.i(i9, 0, this.f2560j0.size() - 1);
        u5 u5Var = this.L;
        if (u5Var != null) {
            u5Var.invalidate();
        } else {
            j.L0("pageView");
            throw null;
        }
    }

    public final void B() {
        if (this.f2551a0.length() == 0) {
            return;
        }
        int r = r();
        Integer num = (Integer) m.y0(this.f2559i0, this.f2560j0);
        int intValue = r + (num != null ? num.intValue() : 0);
        Bookshelf.INSTANCE.setProgress(this, this.f2552b0, intValue / (this.f2551a0.length() >= 1 ? r4 : 1), this.f2558h0);
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        if (this.Z) {
            s();
        } else if (this.S) {
            w();
        } else {
            B();
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("bookId");
        if (stringExtra == null) {
            return;
        }
        this.f2552b0 = stringExtra;
        Bookshelf bookshelf = Bookshelf.INSTANCE;
        Bookshelf.Book find = bookshelf.find(this, stringExtra);
        final int i9 = 0;
        if (find == null) {
            Toast.makeText(this, "书籍不存在", 0).show();
            finish();
            return;
        }
        this.f2556f0 = find.getTitle();
        this.f2554d0 = find.getProgress();
        this.f2555e0 = find.getLastChapter();
        bookshelf.touch(this, this.f2552b0);
        this.f2562l0 = getResources().getDisplayMetrics().density * 18.0f;
        this.L = new u5(this, this);
        TextView textView = new TextView(this);
        textView.setId(2131362325);
        textView.setText("正在载入…");
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setTextColor(Color.parseColor("#FF3B3B35"));
        textView.setBackgroundColor(Color.parseColor("#FFF7EFD9"));
        this.M = textView;
        FrameLayout frameLayout = new FrameLayout(this);
        View view = this.L;
        if (view == null) {
            j.L0("pageView");
            throw null;
        }
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        View view2 = new View(this);
        view2.setBackgroundColor(855638016);
        view2.setVisibility(8);
        view2.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i10;
                int i11 = i9;
                ReaderActivity readerActivity = this.f3167c;
                switch (i11) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i10 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i10 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        this.P = view2;
        frameLayout.addView(view2, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#F21F2830"));
        linearLayout.setPadding(u(14), u(10), u(14), u(10));
        linearLayout.setVisibility(8);
        TextView textView2 = new TextView(this);
        textView2.setText("‹  返回");
        textView2.setTextSize(15.0f);
        textView2.setTextColor(-1);
        final int i10 = 1;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i102;
                int i11 = i10;
                ReaderActivity readerActivity = this.f3167c;
                switch (i11) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i102 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i102 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(this.f2556f0);
        textView3.setTextSize(16.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        textView3.setHorizontallyScrolling(false);
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this);
        textView4.setText(" ");
        textView4.setTextSize(15.0f);
        linearLayout.addView(textView4);
        this.N = linearLayout;
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(Color.parseColor("#F21F2830"));
        linearLayout2.setPadding(u(16), u(12), u(16), u(14));
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView5 = new TextView(linearLayout3.getContext());
        textView5.setText("上一章");
        textView5.setTextSize(13.0f);
        textView5.setTextColor(-1);
        textView5.setPadding(u(4), u(10), u(8), u(10));
        final int i11 = 2;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i102;
                int i112 = i11;
                ReaderActivity readerActivity = this.f3167c;
                switch (i112) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i102 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i102 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        linearLayout3.addView(textView5);
        TextView textView6 = new TextView(linearLayout3.getContext());
        textView6.setTextSize(11.0f);
        textView6.setTextColor(-1275068417);
        textView6.setGravity(17);
        this.R = textView6;
        linearLayout3.addView(textView6, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView7 = new TextView(linearLayout3.getContext());
        textView7.setText("下一章");
        textView7.setTextSize(13.0f);
        textView7.setTextColor(-1);
        textView7.setPadding(u(8), u(10), u(4), u(10));
        final int i12 = 3;
        textView7.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i102;
                int i112 = i12;
                ReaderActivity readerActivity = this.f3167c;
                switch (i112) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i102 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i102 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        linearLayout3.addView(textView7);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        SeekBar seekBar = new SeekBar(this);
        seekBar.setMax(0);
        int i13 = this.f2567q0;
        seekBar.setProgressTintList(ColorStateList.valueOf(i13));
        seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        seekBar.setOnSeekBarChangeListener(new g3(this, i11));
        this.Q = seekBar;
        linearLayout2.addView(seekBar, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.addView(q(linearLayout4, this, "☰ 目录", new v5(this, i9)), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView(q(linearLayout4, this, this.f2564n0 == 3 ? "☀ 日间" : "☾ 夜间", new v5(this, 1)), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView(q(linearLayout4, this, "⚙ 设置", new v5(this, i11)), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        this.O = linearLayout2;
        frameLayout.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2, 80));
        View view3 = new View(this);
        view3.setBackgroundColor(1711276032);
        view3.setVisibility(8);
        final int i14 = 4;
        view3.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                int i102;
                int i112 = i14;
                ReaderActivity readerActivity = this.f3167c;
                switch (i112) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i102 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i102 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        this.T = view3;
        frameLayout.addView(view3, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayout5.setBackgroundColor(Color.parseColor("#FFF8F8F5"));
        linearLayout5.setVisibility(8);
        this.U = linearLayout5;
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(1);
        linearLayout6.setPadding(u(16), u(14), u(16), u(10));
        TextView textView8 = new TextView(this);
        textView8.setText(this.f2556f0);
        textView8.setTextSize(17.0f);
        textView8.setTextColor(Color.parseColor("#FF222222"));
        textView8.setTypeface(textView8.getTypeface(), 1);
        linearLayout6.addView(textView8);
        TextView textView9 = new TextView(this);
        textView9.setTextSize(12.0f);
        textView9.setTextColor(Color.parseColor("#FF888888"));
        textView9.setPadding(0, u(4), 0, 0);
        this.X = textView9;
        linearLayout6.addView(textView9);
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(0, u(10), 0, 0);
        TextView textView10 = new TextView(linearLayout7.getContext());
        textView10.setText("⌖ 当前章");
        textView10.setTextSize(13.0f);
        textView10.setTextColor(i13);
        final int i15 = 6;
        textView10.setPadding(0, u(6), u(18), u(6));
        final int i16 = 5;
        textView10.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                int i102;
                int i112 = i16;
                ReaderActivity readerActivity = this.f3167c;
                switch (i112) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i102 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i102 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        linearLayout7.addView(textView10);
        TextView textView11 = new TextView(linearLayout7.getContext());
        textView11.setText("⇅ 逆序");
        textView11.setTextSize(13.0f);
        textView11.setTextColor(i13);
        textView11.setPadding(0, u(6), 0, u(6));
        textView11.setOnClickListener(new View.OnClickListener(this) { // from class: d6.q5

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ReaderActivity f3167c;

            {
                this.f3167c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                int i102;
                int i112 = i15;
                ReaderActivity readerActivity = this.f3167c;
                switch (i112) {
                    case 0:
                        t5 t5Var = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.w();
                        return;
                    case 1:
                        t5 t5Var2 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.finish();
                        return;
                    case 2:
                        t5 t5Var3 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || (i102 = readerActivity.f2558h0) <= 0) {
                            Toast.makeText(readerActivity, "已是第一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(i102 - 1);
                            return;
                        }
                    case 3:
                        t5 t5Var4 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.f2553c0 || readerActivity.f2558h0 >= readerActivity.f2557g0.size() - 1) {
                            Toast.makeText(readerActivity, "已是最后一章", 0).show();
                            return;
                        } else {
                            readerActivity.v(readerActivity.f2558h0 + 1);
                            return;
                        }
                    case 4:
                        t5 t5Var5 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.s();
                        return;
                    case 5:
                        t5 t5Var6 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        if (readerActivity.Y) {
                            readerActivity.Y = false;
                            y4 y4Var = readerActivity.W;
                            if (y4Var == null) {
                                t5.j.L0("tocAdapter");
                                throw null;
                            }
                            y4Var.notifyDataSetChanged();
                        }
                        ListView listView = readerActivity.V;
                        if (listView == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        listView.smoothScrollToPosition(readerActivity.t());
                        ListView listView2 = readerActivity.V;
                        if (listView2 != null) {
                            listView2.setSelection(readerActivity.t());
                            return;
                        } else {
                            t5.j.L0("tocList");
                            throw null;
                        }
                    default:
                        t5 t5Var7 = ReaderActivity.Companion;
                        t5.j.r(readerActivity, "this$0");
                        readerActivity.Y = !readerActivity.Y;
                        y4 y4Var2 = readerActivity.W;
                        if (y4Var2 == null) {
                            t5.j.L0("tocAdapter");
                            throw null;
                        }
                        y4Var2.notifyDataSetChanged();
                        ListView listView3 = readerActivity.V;
                        if (listView3 == null) {
                            t5.j.L0("tocList");
                            throw null;
                        }
                        int t8 = readerActivity.t();
                        listView3.setSelection(t8 >= 0 ? t8 : 0);
                        return;
                }
            }
        });
        linearLayout7.addView(textView11);
        linearLayout6.addView(linearLayout7);
        LinearLayout linearLayout8 = this.U;
        if (linearLayout8 == null) {
            j.L0("tocDrawer");
            throw null;
        }
        linearLayout8.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
        ListView listView = new ListView(this);
        listView.setDivider(null);
        y4 y4Var = new y4(this, i11);
        this.W = y4Var;
        listView.setAdapter((ListAdapter) y4Var);
        this.V = listView;
        LinearLayout linearLayout9 = this.U;
        if (linearLayout9 == null) {
            j.L0("tocDrawer");
            throw null;
        }
        linearLayout9.addView(listView, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        View view4 = this.U;
        if (view4 == null) {
            j.L0("tocDrawer");
            throw null;
        }
        frameLayout.addView(view4, new FrameLayout.LayoutParams((int) (getResources().getDisplayMetrics().widthPixels * 0.82f), -1, 3));
        LinearLayout linearLayout10 = this.U;
        if (linearLayout10 == null) {
            j.L0("tocDrawer");
            throw null;
        }
        linearLayout10.setTranslationX(-linearLayout10.getLayoutParams().width);
        View view5 = this.M;
        if (view5 == null) {
            j.L0("loadingView");
            throw null;
        }
        frameLayout.addView(view5, new FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        new Thread(new i0(this, 15, find)).start();
    }

    public final int r() {
        s5 s5Var = (s5) m.y0(this.f2558h0, this.f2557g0);
        if (s5Var != null) {
            return s5Var.f3210b;
        }
        return 0;
    }

    public final void s() {
        if (this.Z) {
            this.Z = false;
            View view = this.T;
            if (view == null) {
                j.L0("tocScrim");
                throw null;
            }
            view.animate().alpha(0.0f).setDuration(180L).withEndAction(new p5(this, 0)).start();
            LinearLayout linearLayout = this.U;
            if (linearLayout == null) {
                j.L0("tocDrawer");
                throw null;
            }
            ViewPropertyAnimator animate = linearLayout.animate();
            if (this.U != null) {
                animate.translationX(-r5.getLayoutParams().width).setDuration(180L).withEndAction(new p5(this, 1)).start();
            } else {
                j.L0("tocDrawer");
                throw null;
            }
        }
    }

    public final int t() {
        return this.Y ? (this.f2557g0.size() - 1) - this.f2558h0 : this.f2558h0;
    }

    public final int u(int i9) {
        return (int) (getResources().getDisplayMetrics().density * i9);
    }

    public final void v(int i9) {
        int size = this.f2557g0.size() - 1;
        if (size < 0) {
            size = 0;
        }
        this.f2558h0 = e.i(i9, 0, size);
        this.f2559i0 = 0;
        x();
        B();
        z();
        y4 y4Var = this.W;
        if (y4Var == null) {
            j.L0("tocAdapter");
            throw null;
        }
        y4Var.notifyDataSetChanged();
        u5 u5Var = this.L;
        if (u5Var != null) {
            u5Var.invalidate();
        } else {
            j.L0("pageView");
            throw null;
        }
    }

    public final void w() {
        this.S = false;
        View view = this.P;
        if (view == null) {
            j.L0("menuScrim");
            throw null;
        }
        view.setVisibility(8);
        LinearLayout linearLayout = this.N;
        if (linearLayout == null) {
            j.L0("menuTop");
            throw null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.O;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        } else {
            j.L0("menuBottom");
            throw null;
        }
    }

    public final void x() {
        List H;
        if (this.f2551a0.length() == 0) {
            return;
        }
        int r = r();
        s5 s5Var = (s5) m.y0(this.f2558h0 + 1, this.f2557g0);
        int length = s5Var != null ? s5Var.f3210b : this.f2551a0.length();
        String str = this.f2551a0;
        if (length < r) {
            length = r;
        }
        String substring = str.substring(r, length);
        j.q(substring, "substring(...)");
        this.f2561k0 = substring;
        if (a7.n.t1(substring)) {
            H = e.H(0);
        } else {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(this.f2562l0);
            textPaint.setTypeface(Typeface.SERIF);
            u5 u5Var = this.L;
            if (u5Var == null) {
                j.L0("pageView");
                throw null;
            }
            int contentWidth = u5Var.getContentWidth();
            u5 u5Var2 = this.L;
            if (u5Var2 == null) {
                j.L0("pageView");
                throw null;
            }
            int contentHeight = u5Var2.getContentHeight();
            if (contentWidth <= 0 || contentHeight <= 0) {
                H = e.H(0);
            } else {
                StaticLayout build = StaticLayout.Builder.obtain(substring, 0, substring.length(), textPaint, contentWidth).setLineSpacing((this.f2563m0 - 1) * this.f2562l0, 1.0f).setIncludePad(false).build();
                j.q(build, "build(...)");
                int floor = (int) Math.floor(contentHeight / ((this.f2562l0 * this.f2563m0) + 4.0f));
                if (floor < 1) {
                    floor = 1;
                }
                ArrayList M = e.M(0);
                for (int i9 = floor; i9 < build.getLineCount(); i9 += floor) {
                    M.add(Integer.valueOf(build.getLineStart(i9)));
                }
                H = M;
            }
        }
        this.f2560j0 = H;
        int i10 = this.f2559i0;
        int size = H.size() - 1;
        if (size < 0) {
            size = 0;
        }
        this.f2559i0 = e.i(i10, 0, size);
        u5 u5Var3 = this.L;
        if (u5Var3 == null) {
            j.L0("pageView");
            throw null;
        }
        u5Var3.invalidate();
    }

    public final void y() {
        if (this.f2553c0) {
            return;
        }
        ArrayList arrayList = this.f2557g0;
        if (arrayList.isEmpty()) {
            return;
        }
        w();
        this.Z = true;
        TextView textView = this.X;
        if (textView == null) {
            j.L0("tocMeta");
            throw null;
        }
        textView.setText("共 " + arrayList.size() + " 章 · 当前第 " + (this.f2558h0 + 1) + " 章");
        y4 y4Var = this.W;
        if (y4Var == null) {
            j.L0("tocAdapter");
            throw null;
        }
        y4Var.notifyDataSetChanged();
        View view = this.T;
        if (view == null) {
            j.L0("tocScrim");
            throw null;
        }
        view.setVisibility(0);
        LinearLayout linearLayout = this.U;
        if (linearLayout == null) {
            j.L0("tocDrawer");
            throw null;
        }
        linearLayout.setVisibility(0);
        ListView listView = this.V;
        if (listView != null) {
            listView.post(new p5(this, 2));
        } else {
            j.L0("tocList");
            throw null;
        }
    }

    public final void z() {
        String str;
        ArrayList arrayList = this.f2557g0;
        int size = arrayList.size();
        SeekBar seekBar = this.Q;
        if (seekBar == null) {
            j.L0("seekBar");
            throw null;
        }
        int i9 = size - 1;
        if (i9 < 0) {
            i9 = 0;
        }
        seekBar.setMax(i9);
        SeekBar seekBar2 = this.Q;
        if (seekBar2 == null) {
            j.L0("seekBar");
            throw null;
        }
        seekBar2.setProgress(this.f2558h0);
        TextView textView = this.R;
        if (textView == null) {
            j.L0("seekLabel");
            throw null;
        }
        if (size > 0) {
            int i10 = this.f2558h0;
            int i11 = i10 + 1;
            String str2 = ((s5) arrayList.get(i10)).f3209a;
            if (str2.length() > 10) {
                str2 = a7.o.b2(10, str2).concat("…");
            }
            str = i11 + "/" + size + " · " + str2;
        } else {
            str = "";
        }
        textView.setText(str);
    }
}
