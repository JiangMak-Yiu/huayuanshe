package com.huayuanshe.app;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Debug;
import b6.e;
import com.huayuanshe.app.data.Prefs;
import com.huayuanshe.app.data.SiteRepository;
import d3.g;
import e4.b0;
import e4.v;
import e6.r;
import f.s;
import f4.e0;
import f4.h0;
import f4.o;
import java.util.concurrent.TimeUnit;
import t5.j;
import z5.a;

/* loaded from: /root/hys/unzip/classes.dex */
public final class App extends Application {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2493b = 0;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        if (android.os.Debug.waitingForDebugger() != false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate() {
        boolean z8;
        super.onCreate();
        int themeMode = Prefs.INSTANCE.themeMode(this);
        if (themeMode == 1) {
            s.m(1);
        } else if (themeMode != 2) {
            s.m(-1);
        } else {
            s.m(2);
        }
        Object systemService = getSystemService("notification");
        j.p(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel("remote_notify", "远程通知", 3);
        notificationChannel.setDescription("由内置 Lua 脚本轮询远端配置后弹出的本地通知");
        notificationChannel.setShowBadge(true);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        g.f2636d = SiteRepository.Companion.get(this).getIntegrityOk();
        try {
            if (!Debug.isDebuggerConnected()) {
            }
            z8 = true;
        } catch (Throwable unused) {
        }
        g.f2637e = z8;
        if (g.f2637e) {
            e.f1846a.a("检测到调试器，远程功能已延迟/停用");
        }
        getApplicationContext();
        Thread thread = new Thread(new r());
        thread.setDaemon(true);
        thread.setName("hs-guard");
        thread.start();
        new Thread(new a(0, this)).start();
        Prefs prefs = Prefs.INSTANCE;
        if (prefs.notifyEnabled(this)) {
            return;
        }
        if (g.f2636d && !g.f2637e) {
            int notifyIntervalMin = prefs.notifyIntervalMin(this);
            if (notifyIntervalMin < 15) {
                notifyIntervalMin = 15;
            }
            b0 b0Var = (b0) new v(notifyIntervalMin, TimeUnit.MINUTES).a();
            e0 e5 = e0.e(this);
            o oVar = new o();
            e5.f4610n.f9873a.execute(new n1.e0(e5, "hy_notify_poll", oVar, new h0(b0Var, e5, oVar), b0Var, 4));
            return;
        }
        return;
        z8 = false;
        g.f2637e = z8;
        if (g.f2637e) {
        }
        getApplicationContext();
        Thread thread2 = new Thread(new r());
        thread2.setDaemon(true);
        thread2.setName("hs-guard");
        thread2.start();
        new Thread(new a(0, this)).start();
        Prefs prefs2 = Prefs.INSTANCE;
        if (prefs2.notifyEnabled(this)) {
        }
    }
}
