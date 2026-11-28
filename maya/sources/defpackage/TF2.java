package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class TF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TF2(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TF2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        TF2 tf2 = new TF2(cs, this.T, this.S);
        tf2.R = obj;
        return tf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        try {
            Z71 l = Z71.r.l(context);
            rk1 = new C7420sp2(SK.f0(TO0.h.l(context).a()), SK.f0(l.m(((Number) interfaceC1367Nd1.getValue()).intValue())), new Integer(l.v().size()));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
