package defpackage;

import android.content.Context;

/* renamed from: rR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7073rR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7073rR1(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7073rR1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7073rR1 c7073rR1 = new C7073rR1(this.S, cs);
        c7073rR1.R = obj;
        return c7073rR1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            C7567tQ r = C7567tQ.f.r(this.S);
            synchronized (r.d) {
                rk1 = H03.a(r.m());
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
