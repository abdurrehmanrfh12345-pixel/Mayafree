package defpackage;

/* renamed from: kL2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5301kL2 extends AbstractC6051nL2 {
    public final transient int P;
    public final transient int Q;
    public final /* synthetic */ AbstractC6051nL2 R;

    public C5301kL2(AbstractC6051nL2 abstractC6051nL2, int i, int i2) {
        this.R = abstractC6051nL2;
        this.P = i;
        this.Q = i2;
    }

    @Override // defpackage.AbstractC3046bL2
    public final int e() {
        return this.R.f() + this.P + this.Q;
    }

    @Override // defpackage.AbstractC3046bL2
    public final int f() {
        return this.R.f() + this.P;
    }

    @Override // defpackage.AbstractC3046bL2
    public final Object[] g() {
        return this.R.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        RU2.g(i, this.Q);
        return this.R.get(i + this.P);
    }

    @Override // defpackage.AbstractC6051nL2, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final AbstractC6051nL2 subList(int i, int i2) {
        RU2.h(i, i2, this.Q);
        int i3 = this.P;
        return this.R.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }
}
