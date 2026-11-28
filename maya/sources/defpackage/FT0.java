package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class FT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5218k10 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FT0(C5218k10 c5218k10, String str, InterfaceC7329sT interfaceC7329sT, Context context, CS cs) {
        super(2, cs);
        this.R = c5218k10;
        this.S = str;
        this.T = interfaceC7329sT;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        FT0 ft0 = (FT0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        ft0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new FT0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (this.R.c() || TX2.b(this.S, "settings")) {
            KX2.d(this.T, null, 0, new ET0(this.U, null), 3);
        }
        return C0589Fq2.a;
    }
}
