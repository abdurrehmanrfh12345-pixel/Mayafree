package defpackage;

/* renamed from: vu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8187vu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0082Au R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ UG1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8187vu(C0082Au c0082Au, C6343oW0 c6343oW0, UG1 ug1, CS cs) {
        super(2, cs);
        this.R = c0082Au;
        this.S = c6343oW0;
        this.T = ug1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8187vu c8187vu = (C8187vu) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8187vu.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8187vu(this.R, (C6343oW0) this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.e();
        this.S.l(this.T.N);
        return C0589Fq2.a;
    }
}
