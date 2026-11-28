package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class NI2 extends AbstractC8288wI2 {
    public static final NI2 R = new NI2(new Object[0], 0);
    public final transient Object[] P;
    public final transient int Q;

    public NI2(Object[] objArr, int i) {
        this.P = objArr;
        this.Q = i;
    }

    @Override // defpackage.AbstractC8288wI2, defpackage.AbstractC5289kI2
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.P;
        int i = this.Q;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.AbstractC5289kI2
    public final int e() {
        return this.Q;
    }

    @Override // defpackage.AbstractC5289kI2
    public final int f() {
        return 0;
    }

    @Override // defpackage.AbstractC5289kI2
    public final Object[] g() {
        return this.P;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC8848yX2.d(i, this.Q);
        Object obj = this.P[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }
}
