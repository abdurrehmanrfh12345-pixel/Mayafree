package defpackage;

/* renamed from: c41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3227c41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ U41 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3227c41(U41 u41, CS cs) {
        super(2, cs);
        this.S = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3227c41 c3227c41 = (C3227c41) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3227c41.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3227c41 c3227c41 = new C3227c41(this.S, cs);
        c3227c41.R = obj;
        return c3227c41;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            C7363sb1.h0.u(this.S.a).u(System.currentTimeMillis());
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
