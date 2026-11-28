package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class RX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RX1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        RX1 rx1 = (RX1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        rx1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RX1(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            interfaceC1367Nd1.setValue(Boolean.TRUE);
            AS as = AbstractC2102Uf0.a;
            AbstractC2102Uf0.b(this.R, "KEYGUIDE opened from=wizard reason=missing");
        }
        return C0589Fq2.a;
    }
}
