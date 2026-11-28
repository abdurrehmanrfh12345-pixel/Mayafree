package defpackage;

/* renamed from: Bp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0168Bp1 extends AbstractC0112Bb1 implements OD0 {
    public InterfaceC8669xp1 a0;

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        float f = 0;
        if (Float.compare(this.a0.a(k61.getLayoutDirection()), f) < 0 || Float.compare(this.a0.d(), f) < 0 || Float.compare(this.a0.b(k61.getLayoutDirection()), f) < 0 || Float.compare(this.a0.c(), f) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int T = k61.T(this.a0.b(k61.getLayoutDirection())) + k61.T(this.a0.a(k61.getLayoutDirection()));
        int T2 = k61.T(this.a0.c()) + k61.T(this.a0.d());
        AbstractC8693xv1 b = f61.b(I03.m(j, -T, -T2));
        return k61.o(I03.i(b.N + T, j), I03.h(b.O + T2, j), I30.N, new C8036vI0(b, k61, this, 17));
    }
}
