package defpackage;

/* renamed from: aI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2782aI1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3534dI1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2782aI1(C3534dI1 c3534dI1, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c3534dI1;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2782aI1 c2782aI1 = (C2782aI1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2782aI1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2782aI1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.d(new C5191jv(this.S, this.T));
        return C0589Fq2.a;
    }
}
