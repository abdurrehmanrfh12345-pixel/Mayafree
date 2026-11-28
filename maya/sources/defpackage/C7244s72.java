package defpackage;

import java.util.Iterator;

/* renamed from: s72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7244s72 implements Iterable, PA0 {
    public final C6221o12 N;
    public final int O;
    public final C8499x9 P;

    public C7244s72(C6221o12 c6221o12, int i, AbstractC3895ek0 abstractC3895ek0, C8499x9 c8499x9) {
        this.N = c6221o12;
        this.O = i;
        this.P = c8499x9;
        abstractC3895ek0.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C3645dk0(this.N, this.O, null, this.P);
    }
}
