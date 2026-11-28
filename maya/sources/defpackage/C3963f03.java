package defpackage;

/* renamed from: f03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3963f03 extends AbstractC8098vX2 {
    public static final C3963f03 R = new C3963f03(new Object[0], 0);
    public final transient Object[] P;
    public final transient int Q;

    public C3963f03(Object[] objArr, int i) {
        this.P = objArr;
        this.Q = i;
    }

    @Override // defpackage.AbstractC8098vX2, defpackage.AbstractC7586tU2
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.P;
        int i = this.Q;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.AbstractC7586tU2
    public final int e() {
        return this.Q;
    }

    @Override // defpackage.AbstractC7586tU2
    public final int f() {
        return 0;
    }

    @Override // defpackage.AbstractC7586tU2
    public final Object[] g() {
        return this.P;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC5090jV2.d(i, this.Q);
        Object obj = this.P[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }
}
