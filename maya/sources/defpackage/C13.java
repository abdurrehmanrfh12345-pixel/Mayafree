package defpackage;

/* loaded from: classes.dex */
public final class C13 extends AbstractC8098vX2 {
    public final transient Object[] P;
    public final transient int Q;
    public final transient int R = 1;

    public C13(Object[] objArr, int i) {
        this.P = objArr;
        this.Q = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC5090jV2.d(i, this.R);
        Object obj = this.P[i + i + this.Q];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
