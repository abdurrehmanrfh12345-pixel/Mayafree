package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class F41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ U41 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F41(U41 u41, String str, CS cs) {
        super(2, cs);
        this.S = u41;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        F41 f41 = (F41) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        f41.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        F41 f41 = new F41(this.S, this.T, cs);
        f41.R = obj;
        return f41;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        U41 u41 = this.S;
        String str = this.T;
        try {
            C8356wZ2 c8356wZ2 = C8356wZ2.W;
            Context context = u41.a;
            C7314sP0 c7314sP0 = AbstractC0548Fg1.a;
            c8356wZ2.D(context, AbstractC0548Fg1.f(str, u41.M.f).a);
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
