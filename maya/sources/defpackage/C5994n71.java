package defpackage;

/* renamed from: n71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5994n71 implements InterfaceC4139fi1 {
    public final OJ0 N;
    public final InterfaceC4139fi1 O;
    public int P = -1;

    public C5994n71(C7371sd1 c7371sd1, N2 n2) {
        this.N = c7371sd1;
        this.O = n2;
    }

    @Override // defpackage.InterfaceC4139fi1
    public final void n(Object obj) {
        int i = this.P;
        int i2 = this.N.g;
        if (i != i2) {
            this.P = i2;
            this.O.n(obj);
        }
    }
}
