package defpackage;

import android.content.Context;

/* renamed from: yr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8926yr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8926yr0(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8926yr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8926yr0 c8926yr0 = new C8926yr0(this.S, cs);
        c8926yr0.R = obj;
        return c8926yr0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C1080Kj1 c1080Kj1 = C1080Kj1.a;
        Context context = this.S;
        C1080Kj1.h(context);
        try {
            C0048Al1 c0048Al1 = C0048Al1.a;
            rk1 = C0048Al1.h(context);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? H30.N : rk1;
    }
}
