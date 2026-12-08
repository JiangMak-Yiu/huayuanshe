package com.huayuanshe.app.ui;

import a0.b;
import a0.c;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huayuanshe.app.data.BookmarkStore;
import com.huayuanshe.app.ui.BookmarkActivity;
import d6.a0;
import d6.l0;
import d6.p;
import d6.p1;
import d6.q;
import d6.r;
import d6.v;
import d6.w;
import d6.x;
import d6.y;
import d6.z;
import e6.l;
import f.n;
import h6.m;
import j3.u;
import j5.e;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import s6.a;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class BookmarkActivity extends n {
    public static final w Companion = new w();
    public String L;
    public String M;
    public RecyclerView N;
    public LinearLayout O;
    public LinearLayout P;
    public TextView Q;
    public String R;
    public boolean S;
    public final LinkedHashSet T = new LinkedHashSet();

    public static final void q(BookmarkActivity bookmarkActivity, BookmarkStore.Bookmark bookmark) {
        BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
        String str = bookmarkActivity.L;
        if (str == null) {
            j.L0("category");
            throw null;
        }
        List<String> folders = bookmarkStore.folders(bookmarkActivity, str);
        String[] strArr = (String[]) e.M("置顶 / 取消置顶", "上移", "下移", "移动到文件夹…", "编辑", "📋 复制网址", "⧉ 复制一份", "删除").toArray(new String[0]);
        f.j title = new f.j(bookmarkActivity).setTitle(bookmark.getName());
        title.a(strArr, new r(bookmarkActivity, bookmark, folders, 0));
        title.e();
    }

    public static final TextView t(BookmarkActivity bookmarkActivity, String str, boolean z8, a aVar) {
        int a9;
        Drawable drawable;
        TextView textView = new TextView(bookmarkActivity);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        if (z8) {
            a9 = -1;
        } else {
            Context context = textView.getContext();
            Object obj = z.e.f12568a;
            a9 = c.a(context, 2131099681);
        }
        textView.setTextColor(a9);
        if (z8) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(bookmarkActivity.s(15.0f));
            Context context2 = textView.getContext();
            Object obj2 = z.e.f12568a;
            gradientDrawable.setColor(c.a(context2, 2131099681));
            drawable = gradientDrawable;
        } else {
            Context context3 = textView.getContext();
            Object obj3 = z.e.f12568a;
            drawable = b.b(context3, 2131230869);
        }
        textView.setBackground(drawable);
        textView.setPadding(bookmarkActivity.r(12), bookmarkActivity.r(6), bookmarkActivity.r(12), bookmarkActivity.r(6));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(bookmarkActivity.r(8));
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new p(aVar, 1));
        return textView;
    }

    public static final TextView w(BookmarkActivity bookmarkActivity, String str, boolean z8, a aVar, a aVar2) {
        int a9;
        TextView textView = new TextView(bookmarkActivity);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        int i9 = 0;
        textView.setIncludeFontPadding(false);
        textView.setPadding(bookmarkActivity.r(11), 0, bookmarkActivity.r(11), 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, bookmarkActivity.r(30));
        layoutParams.setMarginEnd(bookmarkActivity.r(6));
        textView.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(bookmarkActivity.s(15.0f));
        if (z8) {
            Context context = textView.getContext();
            Object obj = z.e.f12568a;
            a9 = c.a(context, 2131099681);
        } else {
            Context context2 = textView.getContext();
            Object obj2 = z.e.f12568a;
            a9 = c.a(context2, 2131099684);
        }
        gradientDrawable.setColor(a9);
        gradientDrawable.setStroke(bookmarkActivity.r(1), c.a(textView.getContext(), 2131099742));
        textView.setBackground(gradientDrawable);
        textView.setTextColor(z8 ? -1 : c.a(textView.getContext(), 2131100437));
        textView.setOnClickListener(new p(aVar, i9));
        if (aVar2 != null) {
            textView.setOnLongClickListener(new q(i9, aVar2));
        }
        return textView;
    }

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("category");
        if (stringExtra == null) {
            stringExtra = "video";
        }
        this.L = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("title");
        if (stringExtra2 == null) {
            stringExtra2 = "书签";
        }
        this.M = a7.n.C1("收藏夹", stringExtra2);
        LinearLayout linearLayout = new LinearLayout(this);
        final int i9 = 1;
        linearLayout.setOrientation(1);
        Object obj = z.e.f12568a;
        linearLayout.setBackgroundColor(c.a(this, 2131099684));
        LinearLayout linearLayout2 = new LinearLayout(this);
        final int i10 = 0;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(r(6), r(8), r(10), r(4));
        TextView textView = new TextView(this);
        textView.setText("←");
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(c.a(textView.getContext(), 2131100436));
        textView.setLayoutParams(new LinearLayout.LayoutParams(r(30), r(30)));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d6.o

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookmarkActivity f3097c;

            {
                this.f3097c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                BookmarkActivity bookmarkActivity = this.f3097c;
                switch (i11) {
                    case 0:
                        w wVar = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        bookmarkActivity.finish();
                        return;
                    case 1:
                        w wVar2 = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        bookmarkActivity.y(null);
                        return;
                    default:
                        w wVar3 = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
                        String str = bookmarkActivity.L;
                        if (str == null) {
                            t5.j.L0("category");
                            throw null;
                        }
                        if (bookmarkStore.load(bookmarkActivity, str).isEmpty()) {
                            Toast.makeText(bookmarkActivity, "暂无收藏可删除", 0).show();
                            return;
                        }
                        bookmarkActivity.S = true;
                        bookmarkActivity.T.clear();
                        LinearLayout linearLayout3 = bookmarkActivity.P;
                        if (linearLayout3 == null) {
                            t5.j.L0("toolRow");
                            throw null;
                        }
                        linearLayout3.setVisibility(0);
                        bookmarkActivity.u();
                        bookmarkActivity.x();
                        return;
                }
            }
        });
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        String str = this.M;
        if (str == null) {
            j.L0("titleText");
            throw null;
        }
        textView2.setText(str);
        textView2.setTextSize(15.0f);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setTextColor(c.a(textView2.getContext(), 2131100436));
        final int i11 = 2;
        textView2.setPadding(r(2), 0, r(8), 0);
        linearLayout2.addView(textView2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        this.O = linearLayout3;
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        View view = this.O;
        if (view == null) {
            j.L0("chipRow");
            throw null;
        }
        linearLayout4.addView(view);
        TextView textView3 = new TextView(this);
        textView3.setText("＋ 添加");
        textView3.setTextSize(12.0f);
        textView3.setGravity(17);
        textView3.setIncludeFontPadding(false);
        textView3.setTextColor(c.a(this, R.color.white));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(s(15.0f));
        gradientDrawable.setColor(c.a(textView3.getContext(), 2131099681));
        textView3.setBackground(gradientDrawable);
        textView3.setPadding(r(11), 0, r(11), 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, r(30));
        layoutParams.setMarginEnd(r(6));
        textView3.setLayoutParams(layoutParams);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: d6.o

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookmarkActivity f3097c;

            {
                this.f3097c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i112 = i9;
                BookmarkActivity bookmarkActivity = this.f3097c;
                switch (i112) {
                    case 0:
                        w wVar = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        bookmarkActivity.finish();
                        return;
                    case 1:
                        w wVar2 = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        bookmarkActivity.y(null);
                        return;
                    default:
                        w wVar3 = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
                        String str2 = bookmarkActivity.L;
                        if (str2 == null) {
                            t5.j.L0("category");
                            throw null;
                        }
                        if (bookmarkStore.load(bookmarkActivity, str2).isEmpty()) {
                            Toast.makeText(bookmarkActivity, "暂无收藏可删除", 0).show();
                            return;
                        }
                        bookmarkActivity.S = true;
                        bookmarkActivity.T.clear();
                        LinearLayout linearLayout32 = bookmarkActivity.P;
                        if (linearLayout32 == null) {
                            t5.j.L0("toolRow");
                            throw null;
                        }
                        linearLayout32.setVisibility(0);
                        bookmarkActivity.u();
                        bookmarkActivity.x();
                        return;
                }
            }
        });
        linearLayout4.addView(textView3);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        horizontalScrollView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        horizontalScrollView.addView(linearLayout4);
        linearLayout2.addView(horizontalScrollView);
        TextView textView4 = new TextView(this);
        textView4.setText("🗑");
        textView4.setTextSize(12.0f);
        textView4.setGravity(17);
        textView4.setIncludeFontPadding(false);
        textView4.setContentDescription("批量删除");
        textView4.setTextColor(c.a(textView4.getContext(), 2131099681));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(s(15.0f));
        gradientDrawable2.setColor(c.a(textView4.getContext(), 2131099684));
        gradientDrawable2.setStroke(r(1), c.a(textView4.getContext(), 2131099742));
        textView4.setBackground(gradientDrawable2);
        textView4.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(r(36), r(30));
        layoutParams2.setMarginStart(r(6));
        textView4.setLayoutParams(layoutParams2);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: d6.o

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BookmarkActivity f3097c;

            {
                this.f3097c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i112 = i11;
                BookmarkActivity bookmarkActivity = this.f3097c;
                switch (i112) {
                    case 0:
                        w wVar = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        bookmarkActivity.finish();
                        return;
                    case 1:
                        w wVar2 = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        bookmarkActivity.y(null);
                        return;
                    default:
                        w wVar3 = BookmarkActivity.Companion;
                        t5.j.r(bookmarkActivity, "this$0");
                        BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
                        String str2 = bookmarkActivity.L;
                        if (str2 == null) {
                            t5.j.L0("category");
                            throw null;
                        }
                        if (bookmarkStore.load(bookmarkActivity, str2).isEmpty()) {
                            Toast.makeText(bookmarkActivity, "暂无收藏可删除", 0).show();
                            return;
                        }
                        bookmarkActivity.S = true;
                        bookmarkActivity.T.clear();
                        LinearLayout linearLayout32 = bookmarkActivity.P;
                        if (linearLayout32 == null) {
                            t5.j.L0("toolRow");
                            throw null;
                        }
                        linearLayout32.setVisibility(0);
                        bookmarkActivity.u();
                        bookmarkActivity.x();
                        return;
                }
            }
        });
        linearLayout2.addView(textView4);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.setVisibility(8);
        linearLayout5.setPadding(r(14), r(4), r(14), r(4));
        this.P = linearLayout5;
        TextView textView5 = new TextView(this);
        textView5.setText("已选 0 项");
        textView5.setTextSize(12.0f);
        textView5.setTextColor(c.a(textView5.getContext(), 2131100436));
        textView5.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.Q = textView5;
        LinearLayout linearLayout6 = this.P;
        if (linearLayout6 == null) {
            j.L0("toolRow");
            throw null;
        }
        linearLayout6.addView(textView5);
        LinearLayout linearLayout7 = this.P;
        if (linearLayout7 == null) {
            j.L0("toolRow");
            throw null;
        }
        linearLayout7.addView(t(this, "全选", false, new x(this)));
        LinearLayout linearLayout8 = this.P;
        if (linearLayout8 == null) {
            j.L0("toolRow");
            throw null;
        }
        linearLayout8.addView(t(this, "删除", true, new y(this, i10)));
        LinearLayout linearLayout9 = this.P;
        if (linearLayout9 == null) {
            j.L0("toolRow");
            throw null;
        }
        linearLayout9.addView(t(this, "取消", false, new y(this, i9)));
        View view2 = this.P;
        if (view2 == null) {
            j.L0("toolRow");
            throw null;
        }
        linearLayout.addView(view2);
        RecyclerView recyclerView = new RecyclerView(this, null);
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        recyclerView.setOverScrollMode(2);
        recyclerView.setPadding(r(14), 0, r(14), r(90));
        recyclerView.setClipToPadding(false);
        this.N = recyclerView;
        linearLayout.addView(recyclerView, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        setContentView(linearLayout);
        v();
        x();
    }

    public final int r(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final float s(float f9) {
        return f9 * getResources().getDisplayMetrics().density;
    }

    public final void u() {
        TextView textView = this.Q;
        if (textView != null) {
            textView.setText("已选 " + this.T.size() + " 项");
        }
    }

    public final void v() {
        LinearLayout linearLayout = this.O;
        if (linearLayout == null) {
            j.L0("chipRow");
            throw null;
        }
        linearLayout.removeAllViews();
        BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
        String str = this.L;
        if (str == null) {
            j.L0("category");
            throw null;
        }
        List<String> folders = bookmarkStore.folders(this, str);
        LinearLayout linearLayout2 = this.O;
        if (linearLayout2 == null) {
            j.L0("chipRow");
            throw null;
        }
        int i9 = 0;
        int i10 = 1;
        linearLayout2.addView(w(this, "全部", this.R == null, new y(this, 2), null));
        for (String str2 : folders) {
            LinearLayout linearLayout3 = this.O;
            if (linearLayout3 == null) {
                j.L0("chipRow");
                throw null;
            }
            linearLayout3.addView(w(this, str2, j.f(this.R, str2), new z(this, str2, i9), new z(this, str2, i10)));
        }
        LinearLayout linearLayout4 = this.O;
        if (linearLayout4 == null) {
            j.L0("chipRow");
            throw null;
        }
        linearLayout4.addView(w(this, "＋ 新建文件夹", false, new y(this, 3), null));
    }

    public final void x() {
        BookmarkStore bookmarkStore = BookmarkStore.INSTANCE;
        String str = this.L;
        if (str == null) {
            j.L0("category");
            throw null;
        }
        List<BookmarkStore.Bookmark> load = bookmarkStore.load(this, str);
        if (this.R != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : load) {
                if (j.f(((BookmarkStore.Bookmark) obj).getFolder(), this.R)) {
                    arrayList.add(obj);
                }
            }
            load = arrayList;
        }
        RecyclerView recyclerView = this.N;
        if (recyclerView == null) {
            j.L0("grid");
            throw null;
        }
        recyclerView.setAdapter(new v(this, load));
    }

    public final void y(final BookmarkStore.Bookmark bookmark) {
        String str;
        String str2;
        String str3;
        String str4;
        String icon;
        final String str5 = this.L;
        if (str5 == null) {
            j.L0("category");
            throw null;
        }
        final a0 a0Var = new a0(this);
        final EditText editText = new EditText(this);
        editText.setHint("网址（https://…）");
        editText.setTextSize(13.0f);
        editText.setSingleLine(true);
        String str6 = "";
        if (bookmark == null || (str = bookmark.getUrl()) == null) {
            str = "";
        }
        editText.setText(str);
        final EditText editText2 = new EditText(this);
        editText2.setHint("名称（留空自动识别标题）");
        editText2.setTextSize(13.0f);
        editText2.setSingleLine(true);
        if (bookmark == null || (str2 = bookmark.getName()) == null) {
            str2 = "";
        }
        editText2.setText(str2);
        final EditText editText3 = new EditText(this);
        editText3.setHint("简介（可选）");
        editText3.setTextSize(13.0f);
        editText3.setSingleLine(true);
        if (bookmark == null || (str3 = bookmark.getDesc()) == null) {
            str3 = "";
        }
        editText3.setText(str3);
        final EditText editText4 = new EditText(this);
        editText4.setHint("文件夹（留空=根目录）");
        editText4.setTextSize(13.0f);
        editText4.setSingleLine(true);
        if (bookmark == null || (str4 = bookmark.getFolder()) == null) {
            str4 = "";
        }
        editText4.setText(str4);
        List<String> folders = BookmarkStore.INSTANCE.folders(this, str5);
        if (!folders.isEmpty()) {
            editText4.setHint("文件夹（现有：" + m.B0(folders, "/", null, null, null, 62) + "/根目录）");
        }
        editText4.setOnLongClickListener(new l0(folders, this, editText4, 2));
        final t6.n nVar = new t6.n();
        if (bookmark != null && (icon = bookmark.getIcon()) != null) {
            str6 = icon;
        }
        nVar.f10780b = str6;
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(l.a(this, 34), l.a(this, 34)));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setVisibility(8);
        TextView textView = new TextView(this);
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDisplayMetrics().density * 10.0f);
        Object obj = z.e.f12568a;
        gradientDrawable.setColor(c.a(this, 2131099681));
        textView.setBackground(gradientDrawable);
        textView.setLayoutParams(new LinearLayout.LayoutParams(l.a(this, 34), l.a(this, 34)));
        textView.setText("网");
        TextView textView2 = new TextView(this);
        textView2.setText("图标：自动识别网站 logo");
        textView2.setTextSize(11.5f);
        textView2.setTextColor(c.a(this, 2131100437));
        textView2.setPadding(l.a(this, 10), 0, 0, 0);
        textView2.setGravity(16);
        l.b(this, imageView, textView, textView2, nVar);
        TextView textView3 = new TextView(this);
        textView3.setText("🎨 选择图标");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(getResources().getDisplayMetrics().density * 16.0f);
        gradientDrawable2.setColor(c.a(this, 2131099681));
        textView3.setBackground(gradientDrawable2);
        textView3.setPadding(l.a(this, 12), l.a(this, 6), l.a(this, 12), l.a(this, 6));
        textView3.setOnClickListener(new p1(this, nVar, imageView, textView, textView2, 5));
        TextView textView4 = new TextView(this);
        textView4.setText("🔍 识别标题");
        textView4.setTextSize(12.0f);
        textView4.setTextColor(c.a(this, 2131099681));
        textView4.setPadding(l.a(this, 10), l.a(this, 8), l.a(this, 10), l.a(this, 8));
        textView4.setOnClickListener(new u(editText, this, textView4, editText2, 7));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(l.a(this, 20), l.a(this, 10), l.a(this, 20), 0);
        linearLayout.addView(editText);
        linearLayout.addView(editText2);
        linearLayout.addView(editText3);
        linearLayout.addView(editText4);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, l.a(this, 10), 0, 0);
        linearLayout2.addView(textView);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(textView4);
        f.j view = new f.j(this).setTitle(bookmark == null ? "添加收藏" : "编辑收藏").setView(linearLayout);
        view.d(bookmark == null ? "添加" : "保存", new DialogInterface.OnClickListener() { // from class: e6.i

            /* renamed from: x, reason: collision with root package name */
            public final /* synthetic */ boolean f4077x = false;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                EditText editText5 = editText;
                t5.j.r(editText5, "$etUrl");
                Activity activity = this;
                t5.j.r(activity, "$activity");
                EditText editText6 = editText2;
                t5.j.r(editText6, "$etName");
                EditText editText7 = editText4;
                t5.j.r(editText7, "$etFolder");
                String str7 = str5;
                t5.j.r(str7, "$category");
                EditText editText8 = editText3;
                t5.j.r(editText8, "$etDesc");
                t6.n nVar2 = nVar;
                t5.j.r(nVar2, "$pickedIcon");
                s6.a aVar = a0Var;
                t5.j.r(aVar, "$onDone");
                String o02 = v0.j.o0(editText5.getText().toString());
                if (o02 == null) {
                    Toast.makeText(activity, "网址格式不正确，未保存", 0).show();
                    return;
                }
                String obj2 = a7.n.V1(editText6.getText().toString()).toString();
                if (a7.n.t1(obj2)) {
                    obj2 = a7.o.b2(10, v0.j.r0(o02));
                }
                String str8 = obj2;
                String obj3 = a7.n.V1(editText7.getText().toString()).toString();
                if (obj3.length() > 0) {
                    BookmarkStore.INSTANCE.createFolder(activity, str7, obj3);
                }
                BookmarkStore.Bookmark bookmark2 = bookmark;
                if (bookmark2 != null) {
                    BookmarkStore.INSTANCE.delete(activity, str7, bookmark2.getId());
                }
                BookmarkStore.INSTANCE.add(activity, str7, str8, o02, a7.n.V1(editText8.getText().toString()).toString(), obj3, (String) nVar2.f10780b, bookmark2 != null ? bookmark2.getShowOnHome() : this.f4077x);
                Toast.makeText(activity, "已保存「" + str8 + "」", 0).show();
                aVar.b();
            }
        });
        view.setNegativeButton(R.string.cancel, null).e();
    }
}
