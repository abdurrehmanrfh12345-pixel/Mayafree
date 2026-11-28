package defpackage;

/* renamed from: uu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7937uu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0082Au R;
    public final /* synthetic */ InterfaceC0543Ff0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7937uu(C0082Au c0082Au, C6343oW0 c6343oW0, CS cs) {
        super(2, cs);
        this.R = c0082Au;
        this.S = c6343oW0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7937uu c7937uu = (C7937uu) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7937uu.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7937uu(this.R, (C6343oW0) this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.e();
        this.S.l(EnumC6938qu.P);
        return C0589Fq2.a;
    }
}
