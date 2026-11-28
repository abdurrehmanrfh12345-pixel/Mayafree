package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class RL2 extends AbstractC6051nL2 {
    public static final RL2 R = new RL2(new Object[0], 0);
    public final transient Object[] P;
    public final transient int Q;

    public RL2(Object[] objArr, int i) {
        this.P = objArr;
        this.Q = i;
    }

    @Override // defpackage.AbstractC6051nL2, defpackage.AbstractC3046bL2
    public final int d(Object[] objArr, int i) {
        Object[] objArr2 = this.P;
        int i2 = this.Q;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.AbstractC3046bL2
    public final int e() {
        return this.Q;
    }

    @Override // defpackage.AbstractC3046bL2
    public final int f() {
        return 0;
    }

    @Override // defpackage.AbstractC3046bL2
    public final Object[] g() {
        return this.P;
    }

    @Override // java.util.List
    public final Object get(int i) {
        RU2.g(i, this.Q);
        Object obj = this.P[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }
}
