package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class RX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5751m90 R = C5751m90.a;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RX0(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        RX0 rx0 = (RX0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        rx0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RX0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.getClass();
        C5751m90.e(this.S);
        return C0589Fq2.a;
    }
}
