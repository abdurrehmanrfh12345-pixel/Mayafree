package defpackage;

import java.util.concurrent.Executor;

/* renamed from: fw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4193fw {
    public final C6446ow c;
    public final Executor d;
    public C2165Uv g;
    public boolean a = false;
    public boolean b = false;
    public final Object e = new Object();
    public C2273Vw f = new C2273Vw(0);
    public final C3691dw h = new C3691dw(this, 0);

    public C4193fw(C6446ow c6446ow, ExecutorC3081bU1 executorC3081bU1) {
        this.c = c6446ow;
        this.d = executorC3081bU1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Ww, iM1] */
    public final C2377Ww a() {
        ?? c4804iM1;
        synchronized (this.e) {
            try {
                C2165Uv c2165Uv = this.g;
                if (c2165Uv != null) {
                    this.f.b.p(C2377Ww.b0, Integer.valueOf(c2165Uv.hashCode()));
                }
                C2273Vw c2273Vw = this.f;
                c2273Vw.getClass();
                c4804iM1 = new C4804iM1(C7411sn1.e(c2273Vw.b), 17);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4804iM1;
    }

    public final void b(C2165Uv c2165Uv) {
        this.b = true;
        C2165Uv c2165Uv2 = this.g;
        if (c2165Uv2 == null) {
            c2165Uv2 = null;
        }
        this.g = c2165Uv;
        if (this.a) {
            C6446ow c6446ow = this.c;
            c6446ow.getClass();
            c6446ow.O.execute(new RunnableC4944iw(c6446ow, 1));
            this.b = false;
        }
        if (c2165Uv2 != null) {
            c2165Uv2.c(new Exception("Camera2CameraControl was updated with new options."));
        }
    }
}
