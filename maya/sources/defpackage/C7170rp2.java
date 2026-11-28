package defpackage;

/* renamed from: rp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7170rp2 extends AbstractC6671pp2 {
    public final C4934it1 Q;

    public C7170rp2(C4934it1 c4934it1) {
        this.Q = c4934it1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.P;
        this.P = i + 2;
        Object[] objArr = this.N;
        return new C8371wd1(this.Q, objArr[i], objArr[i + 1]);
    }
}
