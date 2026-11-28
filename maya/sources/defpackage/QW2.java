package defpackage;

/* loaded from: classes.dex */
public final class QW2 extends AbstractC8098vX2 {
    public final transient int P;
    public final transient int Q;
    public final /* synthetic */ AbstractC8098vX2 R;

    public QW2(AbstractC8098vX2 abstractC8098vX2, int i, int i2) {
        this.R = abstractC8098vX2;
        this.P = i;
        this.Q = i2;
    }

    @Override // defpackage.AbstractC7586tU2
    public final int e() {
        return this.R.f() + this.P + this.Q;
    }

    @Override // defpackage.AbstractC7586tU2
    public final int f() {
        return this.R.f() + this.P;
    }

    @Override // defpackage.AbstractC7586tU2
    public final Object[] g() {
        return this.R.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC5090jV2.d(i, this.Q);
        return this.R.get(i + this.P);
    }

    @Override // defpackage.AbstractC8098vX2, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final AbstractC8098vX2 subList(int i, int i2) {
        AbstractC5090jV2.e(i, i2, this.Q);
        int i3 = this.P;
        return this.R.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }
}
