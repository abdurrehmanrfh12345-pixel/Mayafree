package defpackage;

/* renamed from: bx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3197bx1 extends AbstractC8582xT2 {
    public final int a;
    public final String b;
    public final /* synthetic */ C0204By1 c;

    public C3197bx1(C0204By1 c0204By1, int i, String str) {
        this.c = c0204By1;
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.AbstractC8582xT2
    public final void i(CB2 cb2, int i, String str) {
        C0204By1 c0204By1 = this.c;
        KX2.d(c0204By1.v, null, 0, new C2483Xw1(this, c0204By1, i, null), 3);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void j(CB2 cb2, int i, String str) {
        try {
            ((C3271cF1) cb2).c(1000, null);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void k(CB2 cb2, Throwable th, JK1 jk1) {
        C0204By1 c0204By1 = this.c;
        KX2.d(c0204By1.v, null, 0, new C2587Yw1(this, c0204By1, th, jk1, null), 3);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void m(C3271cF1 c3271cF1, String str) {
        C0204By1 c0204By1 = this.c;
        KX2.d(c0204By1.v, null, 0, new C2691Zw1(this, c0204By1, str, null), 3);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void n(CB2 cb2) {
        C0204By1 c0204By1 = this.c;
        KX2.d(c0204By1.v, null, 0, new C2946ax1(this, c0204By1, cb2, null), 3);
    }
}
