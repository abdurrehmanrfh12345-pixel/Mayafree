package defpackage;

/* renamed from: Ar2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0073Ar2 extends AbstractC0112Bb1 implements OD0 {
    public float a0;
    public float b0;

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        int d0 = f61.d0(i);
        int T = !LZ.a(this.a0, Float.NaN) ? interfaceC5459kz0.T(this.a0) : 0;
        return d0 < T ? T : d0;
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        int X = f61.X(i);
        int T = !LZ.a(this.a0, Float.NaN) ? interfaceC5459kz0.T(this.a0) : 0;
        return X < T ? T : X;
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        int i0 = f61.i0(i);
        int T = !LZ.a(this.b0, Float.NaN) ? interfaceC5459kz0.T(this.b0) : 0;
        return i0 < T ? T : i0;
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        int k;
        int i = 0;
        if (LZ.a(this.a0, Float.NaN) || JQ.k(j) != 0) {
            k = JQ.k(j);
        } else {
            k = k61.T(this.a0);
            int i2 = JQ.i(j);
            if (k > i2) {
                k = i2;
            }
            if (k < 0) {
                k = 0;
            }
        }
        int i3 = JQ.i(j);
        if (LZ.a(this.b0, Float.NaN) || JQ.j(j) != 0) {
            i = JQ.j(j);
        } else {
            int T = k61.T(this.b0);
            int h = JQ.h(j);
            if (T > h) {
                T = h;
            }
            if (T >= 0) {
                i = T;
            }
        }
        AbstractC8693xv1 b = f61.b(I03.a(k, i3, i, JQ.h(j)));
        return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 14));
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        int e = f61.e(i);
        int T = !LZ.a(this.b0, Float.NaN) ? interfaceC5459kz0.T(this.b0) : 0;
        return e < T ? T : e;
    }
}
