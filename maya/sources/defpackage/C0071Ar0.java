package defpackage;

import android.content.Context;

/* renamed from: Ar0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071Ar0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0071Ar0(CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0071Ar0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0071Ar0 c0071Ar0 = new C0071Ar0(cs, this.S, this.T);
        c0071Ar0.R = obj;
        return c0071Ar0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Context context = this.S;
        LX2.c(obj);
        String str = this.T;
        try {
            C0048Al1 c0048Al1 = C0048Al1.a;
            rk1 = Boolean.valueOf(C0048Al1.c(context, str));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        Boolean bool = (Boolean) rk1;
        C1080Kj1 c1080Kj1 = C1080Kj1.a;
        C1080Kj1.h(context);
        return bool;
    }
}
