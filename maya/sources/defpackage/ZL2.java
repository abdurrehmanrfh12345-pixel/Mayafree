package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class ZL2 extends AbstractC6051nL2 {
    public final transient Object[] P;
    public final transient int Q;
    public final transient int R = 1;

    public ZL2(Object[] objArr, int i) {
        this.P = objArr;
        this.Q = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        RU2.g(i, this.R);
        Object obj = this.P[i + i + this.Q];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
