package defpackage;

import android.content.Context;

/* renamed from: he2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4626he2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ HX1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4626he2(Context context, HX1 hx1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = hx1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4626he2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4626he2 c4626he2 = new C4626he2(this.S, this.T, cs);
        c4626he2.R = obj;
        return c4626he2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = C8356wZ2.l(this.S.getApplicationContext(), this.T);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? EnumC3372ce2.P : rk1;
    }
}
