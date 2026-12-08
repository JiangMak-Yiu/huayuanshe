package com.huayuanshe.app.ui;

import a7.j;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.d;
import com.huayuanshe.app.ui.VideoDetailActivity;
import d.e;
import d6.w4;
import d6.z4;
import e6.q;
import f.n;
import h6.m;
import h6.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.b;

/* loaded from: /root/hys/unzip/classes.dex */
public final class VideoDetailActivity extends n {
    public static final /* synthetic */ int S = 0;
    public List L;
    public List M;
    public boolean O;
    public LinearLayout P;
    public TextView Q;
    public int N = -1;
    public final d R = l(new b(29, this), new e());

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final int i9;
        super.onCreate(bundle);
        setContentView(2131558433);
        String stringExtra = getIntent().getStringExtra("pic");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String[] stringArrayExtra = getIntent().getStringArrayExtra("titles");
        List list = o.f5543b;
        this.L = stringArrayExtra != null ? j.Z0(stringArrayExtra) : list;
        String[] stringArrayExtra2 = getIntent().getStringArrayExtra("urls");
        if (stringArrayExtra2 != null) {
            list = j.Z0(stringArrayExtra2);
        }
        this.M = list;
        final int i10 = 0;
        ((ImageButton) findViewById(2131361895)).setOnClickListener(new View.OnClickListener(this) { // from class: d6.m6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ VideoDetailActivity f3063c;

            {
                this.f3063c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                VideoDetailActivity videoDetailActivity = this.f3063c;
                switch (i11) {
                    case 0:
                        int i12 = VideoDetailActivity.S;
                        t5.j.r(videoDetailActivity, "this$0");
                        videoDetailActivity.finish();
                        break;
                    default:
                        int i13 = VideoDetailActivity.S;
                        t5.j.r(videoDetailActivity, "this$0");
                        videoDetailActivity.O = !videoDetailActivity.O;
                        videoDetailActivity.r();
                        break;
                }
            }
        });
        TextView textView = (TextView) findViewById(2131362503);
        String stringExtra2 = getIntent().getStringExtra("name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        textView.setText(stringExtra2);
        TextView textView2 = (TextView) findViewById(2131362498);
        String stringExtra3 = getIntent().getStringExtra("remark");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        textView2.setText(stringExtra3);
        List I = j5.e.I(getIntent().getStringExtra("year"), getIntent().getStringExtra("area"), getIntent().getStringExtra("cls"));
        ArrayList arrayList = new ArrayList();
        Iterator it = I.iterator();
        while (true) {
            i9 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (!(str == null || a7.n.t1(str))) {
                arrayList.add(next);
            }
        }
        String B0 = m.B0(arrayList, " · ", null, null, null, 62);
        ((TextView) findViewById(2131362489)).setText(B0);
        ((TextView) findViewById(2131362489)).setVisibility(a7.n.t1(B0) ? 8 : 0);
        String stringExtra4 = getIntent().getStringExtra("actor");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = getIntent().getStringExtra("content");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        if (a7.n.t1(stringExtra5)) {
            stringExtra5 = a7.n.t1(stringExtra4) ^ true ? "主演：".concat(stringExtra4) : "";
        }
        t5.j.q(stringExtra5, "ifBlank(...)");
        TextView textView3 = (TextView) findViewById(2131362485);
        textView3.setText(a7.n.t1(stringExtra5) ? "暂无简介" : stringExtra5);
        if (!a7.n.t1(stringExtra5)) {
            textView3.setOnClickListener(new w4(textView3, 1));
        }
        String stringExtra6 = getIntent().getStringExtra("time");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        ((TextView) findViewById(2131362504)).setText(a7.n.t1(stringExtra6) ^ true ? "数据源更新于 ".concat(stringExtra6) : "");
        TextView textView4 = (TextView) findViewById(2131362480);
        List list2 = this.L;
        if (list2 == null) {
            t5.j.L0("titles");
            throw null;
        }
        textView4.setText("共 " + list2.size() + " 集 · 点选集即可播放");
        View findViewById = findViewById(2131362135);
        t5.j.q(findViewById, "findViewById(...)");
        this.P = (LinearLayout) findViewById;
        View findViewById2 = findViewById(2131361910);
        t5.j.q(findViewById2, "findViewById(...)");
        TextView textView5 = (TextView) findViewById2;
        this.Q = textView5;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: d6.m6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ VideoDetailActivity f3063c;

            {
                this.f3063c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                VideoDetailActivity videoDetailActivity = this.f3063c;
                switch (i11) {
                    case 0:
                        int i12 = VideoDetailActivity.S;
                        t5.j.r(videoDetailActivity, "this$0");
                        videoDetailActivity.finish();
                        break;
                    default:
                        int i13 = VideoDetailActivity.S;
                        t5.j.r(videoDetailActivity, "this$0");
                        videoDetailActivity.O = !videoDetailActivity.O;
                        videoDetailActivity.r();
                        break;
                }
            }
        });
        TextView textView6 = this.Q;
        if (textView6 == null) {
            t5.j.L0("btnExpand");
            throw null;
        }
        List list3 = this.L;
        if (list3 == null) {
            t5.j.L0("titles");
            throw null;
        }
        textView6.setVisibility(list3.size() > 24 ? 0 : 8);
        List list4 = this.M;
        if (list4 == null) {
            t5.j.L0("urls");
            throw null;
        }
        if (list4.isEmpty()) {
            Toast.makeText(this, "暂无可用播放地址", 0).show();
        }
        r();
        int intExtra = getIntent().getIntExtra("resumeEp", -1);
        if (intExtra >= 0) {
            List list5 = this.L;
            if (list5 == null) {
                t5.j.L0("titles");
                throw null;
            }
            if (intExtra < list5.size()) {
                i10 = 1;
            }
        }
        if (i10 != 0) {
            q(intExtra);
        }
        ImageView imageView = (ImageView) findViewById(2131362171);
        if (!a7.n.t1(stringExtra)) {
            q.f(this, stringExtra, new z4(imageView, 2));
        }
    }

    public final void q(int i9) {
        String str;
        this.N = i9;
        r();
        Intent putExtra = new Intent(this, (Class<?>) PlayerActivity.class).putExtra("video", true);
        List list = this.L;
        if (list == null) {
            t5.j.L0("titles");
            throw null;
        }
        int i10 = 0;
        Intent putExtra2 = putExtra.putExtra("titles", (String[]) list.toArray(new String[0]));
        List list2 = this.M;
        if (list2 == null) {
            t5.j.L0("urls");
            throw null;
        }
        Intent putExtra3 = putExtra2.putExtra("urls", (String[]) list2.toArray(new String[0]));
        List list3 = this.L;
        if (list3 == null) {
            t5.j.L0("titles");
            throw null;
        }
        int size = list3.size();
        String[] strArr = new String[size];
        while (true) {
            str = "";
            if (i10 >= size) {
                break;
            }
            String stringExtra = getIntent().getStringExtra("pic");
            if (stringExtra != null) {
                str = stringExtra;
            }
            strArr[i10] = str;
            i10++;
        }
        Intent putExtra4 = putExtra3.putExtra("pics", strArr).putExtra("index", i9);
        t5.j.q(putExtra4, "putExtra(...)");
        String stringExtra2 = getIntent().getStringExtra("histSourceApi");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = getIntent().getStringExtra("histVodId");
        str = stringExtra3 != null ? stringExtra3 : "";
        if ((!a7.n.t1(stringExtra2)) && (true ^ a7.n.t1(str))) {
            putExtra4.putExtra("histSourceApi", stringExtra2).putExtra("histVodId", str);
        }
        this.R.c(putExtra4);
    }

    public final void r() {
        int min;
        if (this.P != null) {
            List list = this.L;
            if (list == null) {
                t5.j.L0("titles");
                throw null;
            }
            if (list.isEmpty()) {
                return;
            }
            LinearLayout linearLayout = this.P;
            if (linearLayout == null) {
                t5.j.L0("glEpisodes");
                throw null;
            }
            linearLayout.removeAllViews();
            if (this.O) {
                List list2 = this.L;
                if (list2 == null) {
                    t5.j.L0("titles");
                    throw null;
                }
                min = list2.size();
            } else {
                List list3 = this.L;
                if (list3 == null) {
                    t5.j.L0("titles");
                    throw null;
                }
                min = Math.min(list3.size(), 24);
            }
            TextView textView = this.Q;
            if (textView == null) {
                t5.j.L0("btnExpand");
                throw null;
            }
            textView.setText(this.O ? "收起选集 ‹" : "展开选集 ›");
            float f9 = getResources().getDisplayMetrics().density;
            int i9 = (int) (4 * f9);
            int i10 = 0;
            int i11 = 0;
            while (i11 < min) {
                LinearLayout linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(i10);
                int i12 = i10;
                while (i12 < 4) {
                    int i13 = i11 + i12;
                    TextView textView2 = new TextView(this);
                    textView2.setTextSize(12.0f);
                    textView2.setGravity(17);
                    textView2.setMaxLines(1);
                    int i14 = (int) (9 * f9);
                    textView2.setPadding(i9, i14, i9, i14);
                    if (i13 < min) {
                        List list4 = this.L;
                        if (list4 == null) {
                            t5.j.L0("titles");
                            throw null;
                        }
                        textView2.setText((CharSequence) list4.get(i13));
                        textView2.setBackground(i13 == this.N ? textView2.getResources().getDrawable(2131230851, getTheme()) : textView2.getResources().getDrawable(2131230852, getTheme()));
                        textView2.setTextColor(i13 == this.N ? -14540254 : -1644826);
                        textView2.setOnClickListener(new j3.n(this, i13, 2));
                    } else {
                        textView2.setVisibility(4);
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams.setMargins(i9, i9, i9, i9);
                    textView2.setLayoutParams(layoutParams);
                    linearLayout2.addView(textView2);
                    i12++;
                    i10 = 0;
                }
                int i15 = i10;
                LinearLayout linearLayout3 = this.P;
                if (linearLayout3 == null) {
                    t5.j.L0("glEpisodes");
                    throw null;
                }
                linearLayout3.addView(linearLayout2);
                i11 += 4;
                i10 = i15;
            }
        }
    }
}
