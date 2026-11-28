package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class BB0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BB0(IW1 iw1, String str, Context context, CS cs) {
        super(2, cs);
        this.R = iw1;
        this.S = str;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        BB0 bb0 = (BB0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        bb0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BB0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.H(this.S);
        AS as = AbstractC3759eC0.a;
        Context applicationContext = this.T.getApplicationContext();
        AbstractC3759eC0.e = null;
        if (AbstractC3759eC0.c(applicationContext) == 4) {
            AbstractC3759eC0.b(applicationContext, 1);
        }
        return C0589Fq2.a;
    }
}
