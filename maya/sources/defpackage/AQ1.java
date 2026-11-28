package defpackage;

/* loaded from: classes.dex */
public final class AQ1 implements ZP1 {
    public final /* synthetic */ FQ1 a;
    public final /* synthetic */ CQ1 b;

    public AQ1(FQ1 fq1, CQ1 cq1) {
        this.a = fq1;
        this.b = cq1;
    }

    @Override // defpackage.ZP1
    public final float a(float f) {
        FQ1 fq1 = this.a;
        long d = fq1.d(fq1.g(f));
        FQ1 fq12 = this.b.a;
        fq12.g = 2;
        InterfaceC1307Mo1 interfaceC1307Mo1 = fq12.b;
        return fq1.c(fq1.f((interfaceC1307Mo1 == null || !(fq12.a.c() || fq12.a.a())) ? FQ1.a(fq12, fq12.h, d, 2) : interfaceC1307Mo1.c(d, fq12.g, fq12.j)));
    }
}
