package com.huayuanshe.app.ui;

import a0.b;
import a0.c;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import c7.t;
import com.huayuanshe.app.data.Prefs;
import com.huayuanshe.app.ui.WebDavActivity;
import d6.k1;
import d6.q6;
import f.n;
import s6.l;
import t5.j;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class WebDavActivity extends n {
    public static final /* synthetic */ int N = 0;
    public TextView L;
    public TextView M;

    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("WebDAV备份还原");
        ScrollView scrollView = new ScrollView(this);
        setContentView(scrollView);
        Object obj = e.f12568a;
        scrollView.setBackgroundColor(c.a(this, 2131099684));
        LinearLayout linearLayout = new LinearLayout(this);
        final int i9 = 1;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(s(14), s(14), s(14), s(20));
        scrollView.addView(linearLayout);
        linearLayout.addView(v("WebDAV设置"));
        LinearLayout q8 = q();
        final int i10 = 0;
        q8.addView(u(new q6(this, i10)));
        q8.setOnClickListener(new View.OnClickListener(this) { // from class: d6.n6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ WebDavActivity f3095c;

            {
                this.f3095c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                final int i12 = 1;
                final int i13 = 0;
                final WebDavActivity webDavActivity = this.f3095c;
                switch (i11) {
                    case 0:
                        int i14 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        webDavActivity.w();
                        break;
                    case 1:
                        int i15 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在备份到 WebDAV…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i16 = i12;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i16) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 2:
                        int i16 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在获取远端备份列表…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i13;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 3:
                        int i17 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        Prefs prefs = Prefs.INSTANCE;
                        boolean f9 = true ^ t5.j.f(prefs.get(webDavActivity, "webdav_auto", "0"), "1");
                        prefs.set(webDavActivity, "webdav_auto", f9 ? "1" : "0");
                        Toast.makeText(webDavActivity, f9 ? "已开启：退出 App 时自动备份" : "已关闭自动备份", 0).show();
                        webDavActivity.t();
                        break;
                    default:
                        int i18 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        f.j title = new f.j(webDavActivity).setTitle("WebDAV 使用教程");
                        title.f4411a.f4338f = "· 坚果云（推荐）\n1. 登录坚果云客户端\n2. 进入：账户信息 → 安全选项 → 添加应用密码\n3. 填入本应用「WebDAV设置」：\n   地址：https://dav.jianguoyun.com/dav/\n   账号：坚果云邮箱\n   密码：生成的应用专用密码\n\n· NextCloud / OwnCloud\n地址：https://{域名}/remote.php/webdav/\n账号：登录账号\u3000密码：应用密码（设置→安全→应用密码）\n\n· 群晖 Synology\n地址：https://{IP}:5006/{共享文件夹}/\n需先安装 WebDAV Server 套件，端口默认 HTTP 5005 / HTTPS 5006\n\n注意事项\n· 服务器地址必须以 / 结尾\n· 备份文件会上传到 WebDAV 根目录的 HYSCloudBackup 目录\n· 还原操作会重启 App，请确认后继续";
                        title.d("我知道了", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout.addView(q8);
        linearLayout.addView(v("WebDAV备份"));
        LinearLayout q9 = q();
        q9.addView(u(new q6(this, i9)));
        q9.setOnClickListener(new View.OnClickListener(this) { // from class: d6.n6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ WebDavActivity f3095c;

            {
                this.f3095c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                final int i12 = 1;
                final int i13 = 0;
                final WebDavActivity webDavActivity = this.f3095c;
                switch (i11) {
                    case 0:
                        int i14 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        webDavActivity.w();
                        break;
                    case 1:
                        int i15 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在备份到 WebDAV…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i12;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 2:
                        int i16 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在获取远端备份列表…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i13;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 3:
                        int i17 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        Prefs prefs = Prefs.INSTANCE;
                        boolean f9 = true ^ t5.j.f(prefs.get(webDavActivity, "webdav_auto", "0"), "1");
                        prefs.set(webDavActivity, "webdav_auto", f9 ? "1" : "0");
                        Toast.makeText(webDavActivity, f9 ? "已开启：退出 App 时自动备份" : "已关闭自动备份", 0).show();
                        webDavActivity.t();
                        break;
                    default:
                        int i18 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        f.j title = new f.j(webDavActivity).setTitle("WebDAV 使用教程");
                        title.f4411a.f4338f = "· 坚果云（推荐）\n1. 登录坚果云客户端\n2. 进入：账户信息 → 安全选项 → 添加应用密码\n3. 填入本应用「WebDAV设置」：\n   地址：https://dav.jianguoyun.com/dav/\n   账号：坚果云邮箱\n   密码：生成的应用专用密码\n\n· NextCloud / OwnCloud\n地址：https://{域名}/remote.php/webdav/\n账号：登录账号\u3000密码：应用密码（设置→安全→应用密码）\n\n· 群晖 Synology\n地址：https://{IP}:5006/{共享文件夹}/\n需先安装 WebDAV Server 套件，端口默认 HTTP 5005 / HTTPS 5006\n\n注意事项\n· 服务器地址必须以 / 结尾\n· 备份文件会上传到 WebDAV 根目录的 HYSCloudBackup 目录\n· 还原操作会重启 App，请确认后继续";
                        title.d("我知道了", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout.addView(q9);
        linearLayout.addView(v("WebDAV还原"));
        LinearLayout q10 = q();
        final int i11 = 2;
        q10.addView(u(new q6(this, i11)));
        q10.setOnClickListener(new View.OnClickListener(this) { // from class: d6.n6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ WebDavActivity f3095c;

            {
                this.f3095c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i11;
                final int i12 = 1;
                final int i13 = 0;
                final WebDavActivity webDavActivity = this.f3095c;
                switch (i112) {
                    case 0:
                        int i14 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        webDavActivity.w();
                        break;
                    case 1:
                        int i15 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在备份到 WebDAV…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i12;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 2:
                        int i16 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在获取远端备份列表…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i13;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 3:
                        int i17 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        Prefs prefs = Prefs.INSTANCE;
                        boolean f9 = true ^ t5.j.f(prefs.get(webDavActivity, "webdav_auto", "0"), "1");
                        prefs.set(webDavActivity, "webdav_auto", f9 ? "1" : "0");
                        Toast.makeText(webDavActivity, f9 ? "已开启：退出 App 时自动备份" : "已关闭自动备份", 0).show();
                        webDavActivity.t();
                        break;
                    default:
                        int i18 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        f.j title = new f.j(webDavActivity).setTitle("WebDAV 使用教程");
                        title.f4411a.f4338f = "· 坚果云（推荐）\n1. 登录坚果云客户端\n2. 进入：账户信息 → 安全选项 → 添加应用密码\n3. 填入本应用「WebDAV设置」：\n   地址：https://dav.jianguoyun.com/dav/\n   账号：坚果云邮箱\n   密码：生成的应用专用密码\n\n· NextCloud / OwnCloud\n地址：https://{域名}/remote.php/webdav/\n账号：登录账号\u3000密码：应用密码（设置→安全→应用密码）\n\n· 群晖 Synology\n地址：https://{IP}:5006/{共享文件夹}/\n需先安装 WebDAV Server 套件，端口默认 HTTP 5005 / HTTPS 5006\n\n注意事项\n· 服务器地址必须以 / 结尾\n· 备份文件会上传到 WebDAV 根目录的 HYSCloudBackup 目录\n· 还原操作会重启 App，请确认后继续";
                        title.d("我知道了", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout.addView(q10);
        linearLayout.addView(v("备份频率"));
        LinearLayout q11 = q();
        final int i12 = 3;
        q11.addView(u(new q6(this, i12)));
        q11.setOnClickListener(new View.OnClickListener(this) { // from class: d6.n6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ WebDavActivity f3095c;

            {
                this.f3095c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i12;
                final int i122 = 1;
                final int i13 = 0;
                final WebDavActivity webDavActivity = this.f3095c;
                switch (i112) {
                    case 0:
                        int i14 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        webDavActivity.w();
                        break;
                    case 1:
                        int i15 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在备份到 WebDAV…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i122;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 2:
                        int i16 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在获取远端备份列表…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i13;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 3:
                        int i17 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        Prefs prefs = Prefs.INSTANCE;
                        boolean f9 = true ^ t5.j.f(prefs.get(webDavActivity, "webdav_auto", "0"), "1");
                        prefs.set(webDavActivity, "webdav_auto", f9 ? "1" : "0");
                        Toast.makeText(webDavActivity, f9 ? "已开启：退出 App 时自动备份" : "已关闭自动备份", 0).show();
                        webDavActivity.t();
                        break;
                    default:
                        int i18 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        f.j title = new f.j(webDavActivity).setTitle("WebDAV 使用教程");
                        title.f4411a.f4338f = "· 坚果云（推荐）\n1. 登录坚果云客户端\n2. 进入：账户信息 → 安全选项 → 添加应用密码\n3. 填入本应用「WebDAV设置」：\n   地址：https://dav.jianguoyun.com/dav/\n   账号：坚果云邮箱\n   密码：生成的应用专用密码\n\n· NextCloud / OwnCloud\n地址：https://{域名}/remote.php/webdav/\n账号：登录账号\u3000密码：应用密码（设置→安全→应用密码）\n\n· 群晖 Synology\n地址：https://{IP}:5006/{共享文件夹}/\n需先安装 WebDAV Server 套件，端口默认 HTTP 5005 / HTTPS 5006\n\n注意事项\n· 服务器地址必须以 / 结尾\n· 备份文件会上传到 WebDAV 根目录的 HYSCloudBackup 目录\n· 还原操作会重启 App，请确认后继续";
                        title.d("我知道了", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout.addView(q11);
        linearLayout.addView(v("使用教程"));
        LinearLayout q12 = q();
        final int i13 = 4;
        q12.addView(u(new q6(this, i13)));
        q12.setOnClickListener(new View.OnClickListener(this) { // from class: d6.n6

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ WebDavActivity f3095c;

            {
                this.f3095c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i13;
                final int i122 = 1;
                final int i132 = 0;
                final WebDavActivity webDavActivity = this.f3095c;
                switch (i112) {
                    case 0:
                        int i14 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        webDavActivity.w();
                        break;
                    case 1:
                        int i15 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在备份到 WebDAV…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i122;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 2:
                        int i16 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        if (!c7.t.x(webDavActivity)) {
                            Toast.makeText(webDavActivity, "请先在「WebDAV设置」里配置服务器", 0).show();
                            webDavActivity.w();
                            break;
                        } else {
                            Toast.makeText(webDavActivity, "正在获取远端备份列表…", 0).show();
                            new Thread(new Runnable() { // from class: d6.o6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i162 = i132;
                                    WebDavActivity webDavActivity2 = webDavActivity;
                                    switch (i162) {
                                        case 0:
                                            int i17 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.P(webDavActivity2), webDavActivity2, 0));
                                            break;
                                        default:
                                            int i18 = WebDavActivity.N;
                                            t5.j.r(webDavActivity2, "this$0");
                                            webDavActivity2.runOnUiThread(new p6(c7.t.k(webDavActivity2), webDavActivity2, 1));
                                            break;
                                    }
                                }
                            }).start();
                            break;
                        }
                    case 3:
                        int i17 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        Prefs prefs = Prefs.INSTANCE;
                        boolean f9 = true ^ t5.j.f(prefs.get(webDavActivity, "webdav_auto", "0"), "1");
                        prefs.set(webDavActivity, "webdav_auto", f9 ? "1" : "0");
                        Toast.makeText(webDavActivity, f9 ? "已开启：退出 App 时自动备份" : "已关闭自动备份", 0).show();
                        webDavActivity.t();
                        break;
                    default:
                        int i18 = WebDavActivity.N;
                        t5.j.r(webDavActivity, "this$0");
                        f.j title = new f.j(webDavActivity).setTitle("WebDAV 使用教程");
                        title.f4411a.f4338f = "· 坚果云（推荐）\n1. 登录坚果云客户端\n2. 进入：账户信息 → 安全选项 → 添加应用密码\n3. 填入本应用「WebDAV设置」：\n   地址：https://dav.jianguoyun.com/dav/\n   账号：坚果云邮箱\n   密码：生成的应用专用密码\n\n· NextCloud / OwnCloud\n地址：https://{域名}/remote.php/webdav/\n账号：登录账号\u3000密码：应用密码（设置→安全→应用密码）\n\n· 群晖 Synology\n地址：https://{IP}:5006/{共享文件夹}/\n需先安装 WebDAV Server 套件，端口默认 HTTP 5005 / HTTPS 5006\n\n注意事项\n· 服务器地址必须以 / 结尾\n· 备份文件会上传到 WebDAV 根目录的 HYSCloudBackup 目录\n· 还原操作会重启 App，请确认后继续";
                        title.d("我知道了", null);
                        title.e();
                        break;
                }
            }
        });
        linearLayout.addView(q12);
        TextView textView = new TextView(this);
        textView.setText("提示：备份含全部设置、自定义站点/书签/书源、歌单与个性装扮壁纸；不含书籍正文与图片视频缓存。");
        textView.setTextSize(10.0f);
        textView.setTextColor(c.a(this, 2131100437));
        textView.setPadding(s(6), s(10), s(6), 0);
        linearLayout.addView(textView);
        t();
    }

    public final LinearLayout q() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Context context = linearLayout.getContext();
        Object obj = e.f12568a;
        linearLayout.setBackground(b.b(context, 2131230860));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setPadding(s(2), 0, s(2), 0);
        return linearLayout;
    }

    public final String r() {
        if (!t.x(this)) {
            return "设置webDav地址用户名和密码(未登录)";
        }
        return "已配置：" + t.g0(this) + "（" + Prefs.INSTANCE.get(this, "webdav_user", "") + "）";
    }

    public final int s(int i9) {
        return (int) (i9 * getResources().getDisplayMetrics().density);
    }

    public final void t() {
        TextView textView = this.L;
        if (textView == null) {
            j.L0("tvCfg");
            throw null;
        }
        textView.setText(r());
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setText(j.f(Prefs.INSTANCE.get(this, "webdav_auto", "0"), "1") ? "退出App自动备份(已开启)" : "退出App自动备份(已关闭)");
        } else {
            j.L0("tvAuto");
            throw null;
        }
    }

    public final LinearLayout u(l lVar) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(s(12), s(10), s(12), s(10));
        ((q6) lVar).invoke(linearLayout);
        return linearLayout;
    }

    public final TextView v(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        Context context = textView.getContext();
        Object obj = e.f12568a;
        textView.setTextColor(c.a(context, 2131100437));
        textView.setPadding(s(6), s(14), s(6), s(6));
        return textView;
    }

    public final void w() {
        EditText editText = new EditText(this);
        editText.setHint("地址 https://dav.jianguoyun.com/dav/");
        Prefs prefs = Prefs.INSTANCE;
        editText.setText(prefs.get(this, "webdav_url", ""));
        editText.setSingleLine(true);
        EditText editText2 = new EditText(this);
        editText2.setHint("账号（坚果云邮箱）");
        editText2.setText(prefs.get(this, "webdav_user", ""));
        editText2.setSingleLine(true);
        EditText editText3 = new EditText(this);
        editText3.setHint("密码（坚果云应用专用密码）");
        editText3.setText(prefs.get(this, "webdav_pass", ""));
        editText3.setSingleLine(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(s(20), s(10), s(20), 0);
        linearLayout.addView(editText);
        linearLayout.addView(editText2);
        linearLayout.addView(editText3);
        f.j view = new f.j(this).setTitle("WebDAV设置").setView(linearLayout);
        view.d("保存", new k1(this, editText, editText2, editText3, 2));
        view.b("取消", null);
        view.e();
    }
}
