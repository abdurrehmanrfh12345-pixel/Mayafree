package defpackage;

/* renamed from: Xf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2416Xf2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ QB1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2416Xf2(QB1 qb1, CS cs) {
        super(2, cs);
        this.R = qb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2416Xf2 c2416Xf2 = (C2416Xf2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2416Xf2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2416Xf2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        QB1 qb1 = this.R;
        qb1.P = true;
        qb1.Q.f(null);
        return C0589Fq2.a;
    }
}
