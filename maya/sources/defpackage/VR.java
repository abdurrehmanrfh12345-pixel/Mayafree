package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class VR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List R;
    public final /* synthetic */ C3572dS S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VR(ArrayList arrayList, C3572dS c3572dS, CS cs) {
        super(2, cs);
        this.R = arrayList;
        this.S = c3572dS;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VR) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new VR((ArrayList) this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList arrayList;
        LX2.c(obj);
        if (this.R.isEmpty()) {
            return H30.N;
        }
        C3572dS c3572dS = this.S;
        Object obj2 = c3572dS.b;
        List<C7571tR> list = this.R;
        synchronized (obj2) {
            try {
                c3572dS.c();
                long currentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) c3572dS.f.getValue();
                ArrayList arrayList2 = new ArrayList(UK.t(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((C7571tR) it.next()).a));
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList = new ArrayList(UK.t(list, 10));
                for (C7571tR c7571tR : list) {
                    Long l = (Long) SK.U(arrayList3);
                    long longValue = l != null ? l.longValue() : 0L;
                    long j = currentTimeMillis > longValue ? currentTimeMillis : longValue + 1;
                    arrayList3.add(new Long(j));
                    arrayList = arrayList;
                    arrayList.add(C7571tR.a(c7571tR, j, null, null, null, null, null, null, null, null, null, 0L, currentTimeMillis, currentTimeMillis, 0L, 0L, null, 950270));
                    arrayList3 = arrayList3;
                }
                c3572dS.d(C3572dS.a(c3572dS, SK.d0(arrayList, (Collection) c3572dS.f.getValue())));
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
