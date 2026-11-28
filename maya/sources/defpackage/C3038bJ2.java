package defpackage;

import java.util.Objects;

/* renamed from: bJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3038bJ2 extends AbstractC8288wI2 {
    public final transient Object[] P;
    public final transient int Q;
    public final transient int R;

    public C3038bJ2(Object[] objArr, int i, int i2) {
        this.P = objArr;
        this.Q = i;
        this.R = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC8848yX2.d(i, this.R);
        Object obj = this.P[i + i + this.Q];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
