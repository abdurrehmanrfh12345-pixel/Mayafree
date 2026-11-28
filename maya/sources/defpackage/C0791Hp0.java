package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* renamed from: Hp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0791Hp0 {
    public final int a;
    public final C0063Ap0 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final C0583Fp0 i;
    public final C0479Ep0 j;
    public final C0687Gp0 k;
    public final C0687Gp0 l;
    public int m;
    public IOException n;

    public C0791Hp0(int i, C0063Ap0 c0063Ap0, boolean z, boolean z2, C0675Gm0 c0675Gm0) {
        this.a = i;
        this.b = c0063Ap0;
        this.f = c0063Ap0.f0.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new C0583Fp0(this, c0063Ap0.e0.a(), z2);
        this.j = new C0479Ep0(this, z);
        this.k = new C0687Gp0(this);
        this.l = new C0687Gp0(this);
        if (c0675Gm0 == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!g())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(c0675Gm0);
        }
    }

    public final void a() {
        boolean z;
        boolean h;
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (this) {
            try {
                C0583Fp0 c0583Fp0 = this.i;
                if (!c0583Fp0.O && c0583Fp0.R) {
                    C0479Ep0 c0479Ep0 = this.j;
                    if (c0479Ep0.N || c0479Ep0.P) {
                        z = true;
                        h = h();
                    }
                }
                z = false;
                h = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (h) {
                return;
            }
            this.b.m(this.a);
        }
    }

    public final void b() {
        C0479Ep0 c0479Ep0 = this.j;
        if (c0479Ep0.P) {
            throw new IOException("stream closed");
        }
        if (c0479Ep0.N) {
            throw new IOException("stream finished");
        }
        if (this.m != 0) {
            IOException iOException = this.n;
            if (iOException == null) {
                throw new C0941Ja2(this.m);
            }
        }
    }

    public final void c(int i, IOException iOException) {
        if (d(i, iOException)) {
            this.b.l0.y(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.O) {
                if (this.j.N) {
                    return false;
                }
            }
            this.b.m(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (d(i, null)) {
            this.b.D(this.a, i);
        }
    }

    public final C0479Ep0 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.j;
    }

    public final boolean g() {
        return this.b.N == ((this.a & 1) == 1);
    }

    public final synchronized boolean h() {
        if (this.m != 0) {
            return false;
        }
        C0583Fp0 c0583Fp0 = this.i;
        if (c0583Fp0.O || c0583Fp0.R) {
            C0479Ep0 c0479Ep0 = this.j;
            if (c0479Ep0.N || c0479Ep0.P) {
                if (this.h) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x001c, B:11:0x0020, B:19:0x0013), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(C0675Gm0 c0675Gm0, boolean z) {
        boolean h;
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                    if (z) {
                        this.i.O = true;
                    }
                    h = h();
                    notifyAll();
                }
                this.h = true;
                this.g.add(c0675Gm0);
                if (z) {
                }
                h = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (h) {
            return;
        }
        this.b.m(this.a);
    }

    public final void j() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
