package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class WF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ O71 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WF2(Context context, O71 o71, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = o71;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WF2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        WF2 wf2 = new WF2(this.S, this.T, cs);
        wf2.R = obj;
        return wf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        try {
            Z71.r.l(context).t(this.T.a);
            G81.o.m(context).f();
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
