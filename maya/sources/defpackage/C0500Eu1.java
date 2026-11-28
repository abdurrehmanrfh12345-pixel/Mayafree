package defpackage;

/* renamed from: Eu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0500Eu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0812Hu1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0500Eu1(C0812Hu1 c0812Hu1, CS cs) {
        super(2, cs);
        this.R = c0812Hu1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0500Eu1 c0500Eu1 = (C0500Eu1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0500Eu1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0500Eu1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        C5751m90.e(this.R.a);
        return C0589Fq2.a;
    }
}
