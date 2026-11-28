package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class UF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UF2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((UF2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        UF2 uf2 = new UF2(this.S, cs);
        uf2.R = obj;
        return uf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        C5186jt2 h;
        ArrayList arrayList;
        LX2.c(obj);
        Context context = this.S;
        try {
            G81 m = G81.o.m(context);
            synchronized (m.e) {
                h = m.h();
            }
            Map n = VS2.n(new C6354oZ(h.c, 4));
            UC1 uc1 = h.a;
            List<C4686ht2> k0 = SK.k0(h.b, new Z52(25));
            ArrayList arrayList2 = new ArrayList(UK.t(k0, 10));
            for (C4686ht2 c4686ht2 : k0) {
                Integer num = (Integer) n.get(new Long(c4686ht2.a));
                arrayList2.add(new C1727Qp1(c4686ht2, new Integer(num != null ? num.intValue() : 0)));
            }
            Z71 l = Z71.r.l(context);
            synchronized (l.e) {
                List g = l.g();
                arrayList = new ArrayList();
                for (Object obj2 : g) {
                    if (((O71) obj2).b()) {
                        arrayList.add(obj2);
                    }
                }
            }
            rk1 = TK.m(uc1, arrayList2, SK.k0(arrayList, new Z52(26)), Boolean.valueOf(m.d()));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
