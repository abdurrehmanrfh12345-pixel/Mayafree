package defpackage;

/* renamed from: si, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7389si extends AbstractC0112Bb1 implements OD0 {
    public float a0;
    public boolean b0;

    public final long Q0(long j, boolean z) {
        int round;
        int h = JQ.h(j);
        if (h == Integer.MAX_VALUE || (round = Math.round(h * this.a0)) <= 0) {
            return 0L;
        }
        long a = OX2.a(round, h);
        if (!z || I03.k(j, a)) {
            return a;
        }
        return 0L;
    }

    public final long R0(long j, boolean z) {
        int round;
        int i = JQ.i(j);
        if (i == Integer.MAX_VALUE || (round = Math.round(i / this.a0)) <= 0) {
            return 0L;
        }
        long a = OX2.a(i, round);
        if (!z || I03.k(j, a)) {
            return a;
        }
        return 0L;
    }

    public final long S0(long j, boolean z) {
        int j2 = JQ.j(j);
        int round = Math.round(j2 * this.a0);
        if (round <= 0) {
            return 0L;
        }
        long a = OX2.a(round, j2);
        if (!z || I03.k(j, a)) {
            return a;
        }
        return 0L;
    }

    public final long T0(long j, boolean z) {
        int k = JQ.k(j);
        int round = Math.round(k / this.a0);
        if (round <= 0) {
            return 0L;
        }
        long a = OX2.a(k, round);
        if (!z || I03.k(j, a)) {
            return a;
        }
        return 0L;
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.a0) : f61.d0(i);
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.a0) : f61.X(i);
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.a0) : f61.i0(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (defpackage.C0411Dy0.a(r5, 0) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bf, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        if (defpackage.C0411Dy0.a(r5, 0) == false) goto L53;
     */
    @Override // defpackage.OD0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J61 h(K61 k61, F61 f61, long j) {
        long Q0;
        if (this.b0) {
            Q0 = Q0(j, true);
            if (C0411Dy0.a(Q0, 0L)) {
                Q0 = R0(j, true);
                if (C0411Dy0.a(Q0, 0L)) {
                    Q0 = S0(j, true);
                    if (C0411Dy0.a(Q0, 0L)) {
                        Q0 = T0(j, true);
                        if (C0411Dy0.a(Q0, 0L)) {
                            Q0 = Q0(j, false);
                            if (C0411Dy0.a(Q0, 0L)) {
                                Q0 = R0(j, false);
                                if (C0411Dy0.a(Q0, 0L)) {
                                    Q0 = S0(j, false);
                                    if (C0411Dy0.a(Q0, 0L)) {
                                        Q0 = T0(j, false);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Q0 = R0(j, true);
            if (C0411Dy0.a(Q0, 0L)) {
                Q0 = Q0(j, true);
                if (C0411Dy0.a(Q0, 0L)) {
                    Q0 = T0(j, true);
                    if (C0411Dy0.a(Q0, 0L)) {
                        Q0 = S0(j, true);
                        if (C0411Dy0.a(Q0, 0L)) {
                            Q0 = R0(j, false);
                            if (C0411Dy0.a(Q0, 0L)) {
                                Q0 = Q0(j, false);
                                if (C0411Dy0.a(Q0, 0L)) {
                                    Q0 = T0(j, false);
                                    if (C0411Dy0.a(Q0, 0L)) {
                                        Q0 = S0(j, false);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!C0411Dy0.a(Q0, 0L)) {
            int i = (int) (Q0 >> 32);
            int i2 = (int) (4294967295L & Q0);
            if (i < 0 || i2 < 0) {
                DX2.b("width(" + i + ") and height(" + i2 + ") must be >= 0");
                throw null;
            }
            j = I03.j(i, i, i2, i2);
        }
        AbstractC8693xv1 b = f61.b(j);
        return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 2));
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.a0) : f61.e(i);
    }
}
