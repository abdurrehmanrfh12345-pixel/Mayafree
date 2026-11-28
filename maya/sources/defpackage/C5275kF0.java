package defpackage;

/* renamed from: kF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5275kF0 implements J92 {
    public final int N;
    public final int O;
    public final C3419cq1 P;
    public int Q;

    public C5275kF0(int i, int i2, int i3) {
        this.N = i2;
        this.O = i3;
        int i4 = (i / i2) * i2;
        this.P = AbstractC6217o03.g(BU2.v(Math.max(i4 - i3, 0), i4 + i2 + i3), C7562tO2.d0);
        this.Q = i;
    }

    public final void c(int i) {
        if (i != this.Q) {
            this.Q = i;
            int i2 = this.N;
            int i3 = (i / i2) * i2;
            int i4 = this.O;
            this.P.setValue(BU2.v(Math.max(i3 - i4, 0), i3 + i2 + i4));
        }
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return (C9204zy0) this.P.getValue();
    }
}
