package defpackage;

/* renamed from: Jx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1032Jx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1032Jx1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1032Jx1 c1032Jx1 = (C1032Jx1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1032Jx1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1032Jx1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7076rS0 c7076rS0 = C7076rS0.b;
        C0555Fi0 c0555Fi0 = C0204By1.Y;
        this.R.w(c7076rS0);
        return C0589Fq2.a;
    }
}
