package defpackage;

import android.content.Context;

/* renamed from: jx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5202jx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5202jx2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5202jx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5202jx2 c5202jx2 = new C5202jx2(this.S, cs);
        c5202jx2.R = obj;
        return c5202jx2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = Boolean.valueOf(I72.g.g(this.S) == null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.TRUE : rk1;
    }
}
