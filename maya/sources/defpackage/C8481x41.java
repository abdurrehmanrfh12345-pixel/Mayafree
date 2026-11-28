package defpackage;

/* renamed from: x41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8481x41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ U41 S;
    public final /* synthetic */ C8390wi0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8481x41(U41 u41, C8390wi0 c8390wi0, CS cs) {
        super(2, cs);
        this.S = u41;
        this.T = c8390wi0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8481x41 c8481x41 = (C8481x41) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8481x41.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8481x41 c8481x41 = new C8481x41(this.S, this.T, cs);
        c8481x41.R = obj;
        return c8481x41;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        U41 u41 = this.S;
        try {
            C1779Rc1.j(u41.a, this.T);
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
