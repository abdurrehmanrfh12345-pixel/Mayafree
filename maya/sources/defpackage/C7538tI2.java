package defpackage;

/* renamed from: tI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7538tI2 extends AbstractC8288wI2 {
    public final transient int P;
    public final transient int Q;
    public final /* synthetic */ AbstractC8288wI2 R;

    public C7538tI2(AbstractC8288wI2 abstractC8288wI2, int i, int i2) {
        this.R = abstractC8288wI2;
        this.P = i;
        this.Q = i2;
    }

    @Override // defpackage.AbstractC5289kI2
    public final int e() {
        return this.R.f() + this.P + this.Q;
    }

    @Override // defpackage.AbstractC5289kI2
    public final int f() {
        return this.R.f() + this.P;
    }

    @Override // defpackage.AbstractC5289kI2
    public final Object[] g() {
        return this.R.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC8848yX2.d(i, this.Q);
        return this.R.get(i + this.P);
    }

    @Override // defpackage.AbstractC8288wI2, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final AbstractC8288wI2 subList(int i, int i2) {
        AbstractC8848yX2.f(i, i2, this.Q);
        int i3 = this.P;
        return this.R.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }
}
