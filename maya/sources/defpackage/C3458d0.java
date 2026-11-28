package defpackage;

import java.util.RandomAccess;

/* renamed from: d0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3458d0 extends AbstractC3708e0 implements RandomAccess {
    public final AbstractC3708e0 N;
    public final int O;
    public final int P;

    public C3458d0(AbstractC3708e0 abstractC3708e0, int i, int i2) {
        this.N = abstractC3708e0;
        this.O = i;
        AbstractC9070zQ2.c(i, i2, abstractC3708e0.d());
        this.P = i2 - i;
    }

    @Override // defpackage.J
    public final int d() {
        return this.P;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.P;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
        return this.N.get(this.O + i);
    }
}
