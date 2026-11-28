package defpackage;

import java.io.IOException;

/* renamed from: Fp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0583Fp0 implements InterfaceC6994r72 {
    public final long N;
    public boolean O;
    public final C1945Ss P = new Object();
    public final C1945Ss Q = new Object();
    public boolean R;
    public final /* synthetic */ C0791Hp0 S;

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [Ss, java.lang.Object] */
    public C0583Fp0(C0791Hp0 c0791Hp0, long j, boolean z) {
        this.S = c0791Hp0;
        this.N = j;
        this.O = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0084 A[LOOP:0: B:3:0x000a->B:40:0x0084, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC6994r72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long X(C1945Ss c1945Ss, long j) {
        int i;
        Throwable th;
        boolean z;
        long j2;
        long j3 = 0;
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        while (true) {
            C0791Hp0 c0791Hp0 = this.S;
            synchronized (c0791Hp0) {
                c0791Hp0.k.i();
                try {
                    synchronized (c0791Hp0) {
                        i = c0791Hp0.m;
                    }
                    if (z) {
                        if (j2 != -1) {
                            return j2;
                        }
                        if (th == null) {
                            return -1L;
                        }
                        throw th;
                    }
                    j3 = 0;
                } finally {
                    c0791Hp0.k.m();
                }
            }
            if (i == 0 || this.O) {
                th = null;
            } else {
                th = c0791Hp0.n;
                if (th == null) {
                    synchronized (c0791Hp0) {
                        th = new C0941Ja2(c0791Hp0.m);
                    }
                }
            }
            if (this.R) {
                throw new IOException("stream closed");
            }
            C1945Ss c1945Ss2 = this.Q;
            long j4 = c1945Ss2.O;
            z = false;
            if (j4 > j3) {
                j2 = c1945Ss2.X(c1945Ss, Math.min(j, j4));
                long j5 = c0791Hp0.c + j2;
                c0791Hp0.c = j5;
                long j6 = j5 - c0791Hp0.d;
                if (th == null && j6 >= c0791Hp0.b.e0.a() / 2) {
                    c0791Hp0.b.G(c0791Hp0.a, j6);
                    c0791Hp0.d = c0791Hp0.c;
                }
            } else {
                if (!this.O && th == null) {
                    c0791Hp0.j();
                    z = true;
                }
                j2 = -1;
            }
            if (z) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        C0791Hp0 c0791Hp0 = this.S;
        synchronized (c0791Hp0) {
            this.R = true;
            C1945Ss c1945Ss = this.Q;
            j = c1945Ss.O;
            c1945Ss.c();
            c0791Hp0.notifyAll();
        }
        if (j > 0) {
            byte[] bArr = AbstractC1013Js2.a;
            this.S.b.y(j);
        }
        this.S.a();
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.S.k;
    }
}
