package defpackage;

/* renamed from: qp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6921qp2 extends AbstractC6671pp2 {
    public final /* synthetic */ int Q;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.Q) {
            case 0:
                int i = this.P;
                this.P = i + 2;
                Object[] objArr = this.N;
                return new C8314wP0(objArr[i], objArr[i + 1]);
            case 1:
                int i2 = this.P;
                this.P = i2 + 2;
                return this.N[i2];
            default:
                int i3 = this.P;
                this.P = i3 + 2;
                return this.N[i3 + 1];
        }
    }
}
