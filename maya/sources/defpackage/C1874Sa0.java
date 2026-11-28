package defpackage;

/* renamed from: Sa0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1874Sa0 extends AbstractC0112Bb1 implements OD0 {
    public int a0;
    public float b0;

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        int k;
        int i;
        int h;
        int i2;
        if (!JQ.e(j) || this.a0 == 1) {
            k = JQ.k(j);
            i = JQ.i(j);
        } else {
            k = BU2.l(Math.round(JQ.i(j) * this.b0), JQ.k(j), JQ.i(j));
            i = k;
        }
        if (!JQ.d(j) || this.a0 == 2) {
            int j2 = JQ.j(j);
            h = JQ.h(j);
            i2 = j2;
        } else {
            i2 = BU2.l(Math.round(JQ.h(j) * this.b0), JQ.j(j), JQ.h(j));
            h = i2;
        }
        AbstractC8693xv1 b = f61.b(I03.a(k, i, i2, h));
        return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 6));
    }
}
