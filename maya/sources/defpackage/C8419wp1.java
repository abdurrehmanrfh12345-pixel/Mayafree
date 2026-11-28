package defpackage;

/* renamed from: wp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8419wp1 extends AbstractC0112Bb1 implements OD0 {
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public boolean e0;

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        int T = k61.T(this.c0) + k61.T(this.a0);
        int T2 = k61.T(this.d0) + k61.T(this.b0);
        AbstractC8693xv1 b = f61.b(I03.m(j, -T, -T2));
        return k61.o(I03.i(b.N + T, j), I03.h(b.O + T2, j), I30.N, new C8036vI0(this, b, k61, 16));
    }
}
