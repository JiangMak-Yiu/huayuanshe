package com.huayuanshe.app.ui;

import android.content.ComponentName;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.p;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.v;
import androidx.media3.ui.PlayerView;
import com.huayuanshe.app.data.VideoHistory;
import com.huayuanshe.app.playback.PlaybackService;
import f.n;
import g0.f;
import i3.e0;
import i3.e1;
import i3.f0;
import i3.r4;
import k0.m2;
import k0.n2;
import t5.j;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class PlayerActivity extends n {
    public static final /* synthetic */ int Q = 0;
    public e0 L;
    public TextView M;
    public boolean N = true;
    public String[] O = new String[0];
    public boolean P;

    @Override // f.n, androidx.fragment.app.v, androidx.activity.m, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        j.r(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (this.N) {
            q(configuration.orientation == 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.Serializable] */
    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra("video", true);
        this.N = booleanExtra;
        setContentView(booleanExtra ? 2131558430 : 2131558429);
        setRequestedOrientation(1);
        this.M = (TextView) findViewById(2131362494);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("titles");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        this.O = stringArrayExtra;
        String[] stringArrayExtra2 = getIntent().getStringArrayExtra("urls");
        if (stringArrayExtra2 == null) {
            stringArrayExtra2 = new String[0];
        }
        ?? r42 = stringArrayExtra2;
        String[] stringArrayExtra3 = getIntent().getStringArrayExtra("pics");
        if (stringArrayExtra3 == null) {
            stringArrayExtra3 = new String[0];
        }
        String[] strArr = stringArrayExtra3;
        int intExtra = getIntent().getIntExtra("index", 0);
        f0 b9 = new v(this, new r4(this, new ComponentName(this, (Class<?>) PlaybackService.class))).b();
        e1 e1Var = new e1(b9, this, r42, intExtra, strArr, 5);
        Object obj = e.f12568a;
        b9.a(e1Var, Build.VERSION.SDK_INT >= 28 ? a0.e.a(this) : new f(new Handler(getMainLooper())));
    }

    @Override // f.n, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        PlayerView playerView = (PlayerView) findViewById(2131362315);
        if (playerView != null) {
            playerView.setPlayer(null);
        }
        e0 e0Var = this.L;
        if (e0Var != null) {
            try {
                String stringExtra = getIntent().getStringExtra("histSourceApi");
                String str = stringExtra == null ? "" : stringExtra;
                String stringExtra2 = getIntent().getStringExtra("histVodId");
                String str2 = stringExtra2 == null ? "" : stringExtra2;
                if (this.N && (!a7.n.t1(str)) && (!a7.n.t1(str2))) {
                    int I0 = e0Var.I0();
                    long F0 = e0Var.F0();
                    long S = e0Var.S();
                    if (I0 >= 0 && S > 0) {
                        VideoHistory videoHistory = VideoHistory.INSTANCE;
                        String str3 = (String) a7.j.T0(I0, this.O);
                        videoHistory.updateProgress(this, str, str2, I0, str3 == null ? "" : str3, F0, S);
                    }
                }
                e0Var.f();
                e0Var.stop();
                e0Var.R();
            } catch (Throwable th) {
                v0.j.S(th);
            }
        }
        e0 e0Var2 = this.L;
        if (e0Var2 != null) {
            e0Var2.a();
        }
        this.L = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        if (this.N && z8) {
            if (getResources().getConfiguration().orientation == 2) {
                q(true);
            }
        }
    }

    public final void q(boolean z8) {
        Window window = getWindow();
        p pVar = new p(getWindow().getDecorView());
        m5.e n2Var = Build.VERSION.SDK_INT >= 30 ? new n2(window, pVar) : new m2(window, pVar);
        if (!z8) {
            n4.f.N(getWindow(), true);
            n2Var.F0(7);
            return;
        }
        n4.f.N(getWindow(), false);
        n2Var.D0();
        n2Var.j0();
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
    }
}
