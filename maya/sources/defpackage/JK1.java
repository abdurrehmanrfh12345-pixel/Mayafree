package defpackage;

import java.io.Closeable;

/* loaded from: classes2.dex */
public final class JK1 implements Closeable {
    public final PJ1 N;
    public final OD1 O;
    public final String P;
    public final int Q;
    public final C8656xm0 R;
    public final C0675Gm0 S;
    public final YE1 T;
    public final JK1 U;
    public final JK1 V;
    public final JK1 W;
    public final long X;
    public final long Y;
    public final M50 Z;

    public JK1(PJ1 pj1, OD1 od1, String str, int i, C8656xm0 c8656xm0, C0675Gm0 c0675Gm0, YE1 ye1, JK1 jk1, JK1 jk12, JK1 jk13, long j, long j2, M50 m50) {
        this.N = pj1;
        this.O = od1;
        this.P = str;
        this.Q = i;
        this.R = c8656xm0;
        this.S = c0675Gm0;
        this.T = ye1;
        this.U = jk1;
        this.V = jk12;
        this.W = jk13;
        this.X = j;
        this.Y = j2;
        this.Z = m50;
    }

    public final boolean c() {
        int i = this.Q;
        return 200 <= i && i < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        YE1 ye1 = this.T;
        if (ye1 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        ye1.close();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, IK1] */
    public final IK1 d() {
        ?? obj = new Object();
        obj.a = this.N;
        obj.b = this.O;
        obj.c = this.Q;
        obj.d = this.P;
        obj.e = this.R;
        obj.f = this.S.f();
        obj.g = this.T;
        obj.h = this.U;
        obj.i = this.V;
        obj.j = this.W;
        obj.k = this.X;
        obj.l = this.Y;
        obj.m = this.Z;
        return obj;
    }

    public final String toString() {
        return "Response{protocol=" + this.O + ", code=" + this.Q + ", message=" + this.P + ", url=" + this.N.a + '}';
    }
}
