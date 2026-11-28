package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: d72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3491d72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3354ca0 R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3491d72(C3354ca0 c3354ca0, List list, CS cs) {
        super(2, cs);
        this.R = c3354ca0;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3491d72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3491d72(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        LX2.c(obj);
        C3354ca0 c3354ca0 = this.R;
        List<C1851Ru1> list = this.S;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (C1851Ru1 c1851Ru1 : list) {
            arrayList.add(new C1727Qp1(c1851Ru1.a, c1851Ru1.b));
        }
        synchronized (c3354ca0.b) {
            try {
                List c = c3354ca0.c();
                Iterator it = arrayList.iterator();
                i = 0;
                while (it.hasNext()) {
                    C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                    String str = (String) c1727Qp1.N;
                    String str2 = (String) c1727Qp1.O;
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    String obj3 = AbstractC1564Pa2.s0(str2).toString();
                    if (obj2.length() != 0 && obj3.length() != 0) {
                        Iterator it2 = c.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            V90 v90 = (V90) it2.next();
                            if (AbstractC2396Xa2.o(v90.b, obj2) || C3354ca0.e(v90.c, obj3)) {
                                break;
                            }
                            i2++;
                        }
                        V90 v902 = new V90(i2 >= 0 ? ((V90) c.get(i2)).a : C3354ca0.d(c, System.currentTimeMillis()), obj2, obj3, BU2.l(5, 1, 99), false, true, true, true);
                        if (i2 >= 0) {
                            c.set(i2, v902);
                        } else {
                            c.add(v902);
                            i++;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    c3354ca0.f(c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new Integer(i);
    }
}
