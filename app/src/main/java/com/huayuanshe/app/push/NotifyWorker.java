package com.huayuanshe.app.push;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import b6.f;
import com.huayuanshe.app.data.Prefs;
import d3.g;
import e4.h;
import e4.q;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class NotifyWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        j.r(context, "context");
        j.r(workerParameters, "params");
    }

    @Override // androidx.work.Worker
    public final q f() {
        Context context = this.f3961b;
        j.q(context, "getApplicationContext(...)");
        if (Prefs.INSTANCE.notifyEnabled(context)) {
            if (g.f2636d && !g.f2637e) {
                f.a(context);
                return new q(h.f3950c);
            }
        }
        return new q(h.f3950c);
    }
}
