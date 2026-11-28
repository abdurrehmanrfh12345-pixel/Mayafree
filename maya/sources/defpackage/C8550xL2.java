package defpackage;

import java.util.NoSuchElementException;

/* renamed from: xL2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8550xL2 extends AbstractC4789iI2 {
    public int O;
    public final int P;
    public final /* synthetic */ JL2 Q;

    public C8550xL2(JL2 jl2) {
        super(2);
        this.Q = jl2;
        this.O = 0;
        this.P = jl2.g();
    }

    @Override // defpackage.AbstractC4789iI2
    public final byte a() {
        int i = this.O;
        if (i >= this.P) {
            throw new NoSuchElementException();
        }
        this.O = i + 1;
        return this.Q.e(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.P;
    }
}
