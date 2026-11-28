package defpackage;

import android.content.Context;

/* renamed from: bx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3198bx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3198bx2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3198bx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3198bx2 c3198bx2 = new C3198bx2(this.S, cs);
        c3198bx2.R = obj;
        return c3198bx2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        try {
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            C2172Uw2.y(context);
            rk1 = Boolean.valueOf(I72.g.g(context) != null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
