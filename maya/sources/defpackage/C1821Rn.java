package defpackage;

import android.content.Context;

/* renamed from: Rn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1821Rn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821Rn(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1821Rn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1821Rn c1821Rn = new C1821Rn(this.S, cs);
        c1821Rn.R = obj;
        return c1821Rn;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        int size;
        int size2;
        LX2.c(obj);
        Context context = this.S;
        try {
            Z71 l = Z71.r.l(context);
            synchronized (l.e) {
                size = l.g().size();
            }
            Integer num = new Integer(size);
            Integer num2 = new Integer(OC.k.v(context).f().size());
            C3354ca0 l2 = C3354ca0.e.l(context);
            synchronized (l2.b) {
                size2 = l2.c().size();
            }
            rk1 = new C7420sp2(num, num2, new Integer(size2));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
