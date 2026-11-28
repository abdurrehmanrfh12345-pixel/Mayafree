package defpackage;

/* renamed from: Sx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1967Sx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1967Sx1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1967Sx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1967Sx1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        C3299cM1 c3299cM1 = (C3299cM1) c0204By1.h.getValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c3299cM1 == null) {
            return c0589Fq2;
        }
        C5756mA1 c5756mA1 = ((C0308Cy1) c0204By1.d.getValue()).a;
        String str = c5756mA1 != null ? c5756mA1.a : null;
        if (str == null) {
            str = "";
        }
        if (!c3299cM1.f(str)) {
            c0204By1.h.i(null);
            H30 h30 = H30.N;
            M92 m92 = c0204By1.j;
            m92.getClass();
            m92.j(null, h30);
        }
        return c0589Fq2;
    }
}
