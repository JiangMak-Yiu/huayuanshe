package com.huayuanshe.app.ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.b3;
import s6.a;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class NavSwipeFrame extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    public a f2540b;

    /* renamed from: c, reason: collision with root package name */
    public a f2541c;

    /* renamed from: i, reason: collision with root package name */
    public final int f2542i;

    /* renamed from: j, reason: collision with root package name */
    public final int f2543j;

    /* renamed from: n, reason: collision with root package name */
    public float f2544n;
    public float r;

    /* renamed from: s, reason: collision with root package name */
    public int f2545s;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2546w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f2547x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavSwipeFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.r(context, "context");
        this.f2542i = (int) (40 * getResources().getDisplayMetrics().density);
        this.f2543j = (int) (72 * getResources().getDisplayMetrics().density);
        this.f2545s = -1;
        if (Build.VERSION.SDK_INT >= 29) {
            addOnLayoutChangeListener(new b3(2, this));
        }
    }

    public final void a(MotionEvent motionEvent) {
        a aVar;
        int findPointerIndex = motionEvent.findPointerIndex(this.f2545s);
        if (findPointerIndex < 0) {
            this.f2546w = false;
            return;
        }
        float x3 = motionEvent.getX(findPointerIndex) - this.f2544n;
        float y8 = motionEvent.getY(findPointerIndex) - this.r;
        float abs = Math.abs(x3);
        if (abs <= this.f2542i || Math.abs(y8) > Math.max(abs, this.f2543j)) {
            return;
        }
        this.f2547x = true;
        this.f2546w = false;
        try {
            MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, motionEvent.getX(), motionEvent.getY(), 0);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        } catch (Throwable th) {
            v0.j.S(th);
        }
        if (x3 > 0.0f) {
            aVar = this.f2540b;
            if (aVar == null) {
                return;
            }
        } else {
            aVar = this.f2541c;
            if (aVar == null) {
                return;
            }
        }
        aVar.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j.r(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2545s = motionEvent.getPointerId(0);
            this.f2544n = motionEvent.getX();
            this.r = motionEvent.getY();
            this.f2546w = true;
            this.f2547x = false;
        } else if (actionMasked == 1) {
            if (this.f2546w && !this.f2547x) {
                a(motionEvent);
            }
            this.f2546w = false;
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.f2546w = false;
            } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.f2545s) {
                this.f2546w = false;
            }
        } else if (this.f2546w && !this.f2547x) {
            a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final a getOnSwipeLeft() {
        return this.f2541c;
    }

    public final a getOnSwipeRight() {
        return this.f2540b;
    }

    public final void setOnSwipeLeft(a aVar) {
        this.f2541c = aVar;
    }

    public final void setOnSwipeRight(a aVar) {
        this.f2540b = aVar;
    }
}
