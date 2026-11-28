package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class TX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TX1(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TX1 tx1 = (TX1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        tx1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TX1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AS as = AbstractC3759eC0.a;
        Context applicationContext = this.R.getApplicationContext();
        AbstractC3759eC0.b(applicationContext, AbstractC3759eC0.c(applicationContext) != 3 ? 2 : 3);
        AS as2 = AbstractC2102Uf0.a;
        AbstractC2102Uf0.b(applicationContext, "KEYGUIDE claimed from=".concat("wizard"));
        return C0589Fq2.a;
    }
}
