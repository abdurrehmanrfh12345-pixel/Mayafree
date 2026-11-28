package defpackage;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* renamed from: Xb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2397Xb implements FB1, II1, Runnable, Choreographer.FrameCallback {
    public static long T;
    public final View N;
    public boolean P;
    public boolean R;
    public long S;
    public final C2199Vd1 O = new C2199Vd1(new DB1[16]);
    public final Choreographer Q = Choreographer.getInstance();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        if (r5 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RunnableC2397Xb(View view) {
        float f;
        this.N = view;
        if (T == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            T = 1000000000 / f;
        }
    }

    @Override // defpackage.FB1
    public final void a(DB1 db1) {
        this.O.c(db1);
        if (this.P) {
            return;
        }
        this.P = true;
        this.N.post(this);
    }

    @Override // defpackage.II1
    public final void b() {
        this.R = true;
    }

    @Override // defpackage.II1
    public final void c() {
    }

    @Override // defpackage.II1
    public final void d() {
        this.R = false;
        this.N.removeCallbacks(this);
        this.Q.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.R) {
            this.S = j;
            this.N.post(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [a5, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        C2199Vd1 c2199Vd1 = this.O;
        if (c2199Vd1.l() || !this.P || !this.R || this.N.getWindowVisibility() != 0) {
            this.P = false;
            return;
        }
        long j = this.S + T;
        ?? obj = new Object();
        obj.a = j;
        boolean z = false;
        while (c2199Vd1.m() && !z) {
            if (obj.h() <= 0 || ((DB1) c2199Vd1.N[0]).b(obj)) {
                z = true;
            } else {
                c2199Vd1.o(0);
            }
        }
        if (z) {
            this.Q.postFrameCallback(this);
        } else {
            this.P = false;
        }
    }
}
