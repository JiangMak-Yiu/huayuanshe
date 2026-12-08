package com.huayuanshe.app.playback;

import android.content.Intent;
import android.os.Bundle;
import c7.d;
import e1.f;
import e1.g1;
import i3.a;
import i3.e3;
import i3.f2;
import j1.k;
import l1.j0;
import l1.p;
import m5.e;
import u5.m0;
import u5.m1;
import u5.o0;

/* loaded from: /root/hys/unzip/classes.dex */
public final class PlaybackService extends e3 {

    /* renamed from: x, reason: collision with root package name */
    public f2 f2494x;

    @Override // i3.e3, android.app.Service
    public final void onCreate() {
        super.onCreate();
        p pVar = new p(this);
        f fVar = f.f3434s;
        d.F(!pVar.f7691w);
        pVar.f7679j = fVar;
        pVar.f7680k = true;
        d.F(!pVar.f7691w);
        pVar.f7682m = true;
        d.F(!pVar.f7691w);
        pVar.f7681l = 2;
        d.F(!pVar.f7691w);
        pVar.f7691w = true;
        j0 j0Var = new j0(pVar);
        e eVar = new e();
        d.B(j0Var.S0());
        Bundle bundle = Bundle.EMPTY;
        m0 m0Var = o0.f10964c;
        this.f2494x = new f2(this, "", j0Var, m1.f10951n, eVar, bundle, bundle, new a(new k(this)), true, true);
    }

    @Override // i3.e3, android.app.Service
    public final void onDestroy() {
        f2 f2Var = this.f2494x;
        if (f2Var != null) {
            f2Var.c().a();
            try {
                synchronized (f2.f5963b) {
                    f2.f5964c.remove(f2Var.f5965a.f6185i);
                }
                f2Var.f5965a.q();
            } catch (Exception unused) {
            }
            this.f2494x = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        f2 f2Var = this.f2494x;
        g1 c6 = f2Var != null ? f2Var.c() : null;
        if (c6 == null || !c6.Q() || c6.T0() == 0 || c6.b() == 4) {
            stopSelf();
        }
    }
}
