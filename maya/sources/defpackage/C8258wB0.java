package defpackage;

import android.content.Context;

/* renamed from: wB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8258wB0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8258wB0(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8258wB0 c8258wB0 = (C8258wB0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8258wB0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8258wB0(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AS as = AbstractC3759eC0.a;
        String str = (String) this.S.getValue();
        Context applicationContext = this.R.getApplicationContext();
        AbstractC3759eC0.b(applicationContext, AbstractC3759eC0.c(applicationContext) != 3 ? 2 : 3);
        AS as2 = AbstractC2102Uf0.a;
        AbstractC2102Uf0.b(applicationContext, "KEYGUIDE claimed from=".concat(str));
        return C0589Fq2.a;
    }
}
