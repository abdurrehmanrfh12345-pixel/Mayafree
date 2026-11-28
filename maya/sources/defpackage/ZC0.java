package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class ZC0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4265gD0 R;
    public final /* synthetic */ SC0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZC0(C4265gD0 c4265gD0, SC0 sc0, CS cs) {
        super(2, cs);
        this.R = c4265gD0;
        this.S = sc0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZC0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ZC0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        SC0 a;
        LX2.c(obj);
        C4265gD0 c4265gD0 = this.R;
        Object obj2 = c4265gD0.b;
        SC0 sc0 = this.S;
        synchronized (obj2) {
            try {
                c4265gD0.b();
                long currentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) c4265gD0.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    SC0 sc02 = (SC0) obj3;
                    if (sc02.b != sc0.b || sc02.c != sc0.c || !AbstractC2396Xa2.o(sc02.e, sc0.e) || sc02.f != sc0.f || sc02.g != sc0.g || !AbstractC2396Xa2.o(sc02.h, sc0.h)) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((SC0) it.next()).a));
                }
                Long l = (Long) SK.U(arrayList2);
                long longValue = l != null ? l.longValue() : 0L;
                a = SC0.a(sc0, currentTimeMillis > longValue ? currentTimeMillis : longValue + 1, currentTimeMillis, 254);
                c4265gD0.c(SK.m0(3000, SK.e0(a, arrayList)), (Map) c4265gD0.g.getValue());
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }
}
