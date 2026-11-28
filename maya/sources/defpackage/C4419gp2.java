package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: gp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4419gp2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List R;
    public final /* synthetic */ C5671lp2 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4419gp2(List list, C5671lp2 c5671lp2, long j, CS cs) {
        super(2, cs);
        this.R = list;
        this.S = c5671lp2;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4419gp2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4419gp2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList arrayList;
        LX2.c(obj);
        if (this.R.isEmpty()) {
            return H30.N;
        }
        C5671lp2 c5671lp2 = this.S;
        Object obj2 = c5671lp2.b;
        List list = this.R;
        long j = this.T;
        synchronized (obj2) {
            try {
                C5671lp2.a(c5671lp2);
                long currentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) c5671lp2.e.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : iterable) {
                    C4168fp2 c4168fp2 = (C4168fp2) obj3;
                    if (c4168fp2.b == j && (!(list instanceof Collection) || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC2396Xa2.o(((C4168fp2) it.next()).c, c4168fp2.c)) {
                                break;
                            }
                        }
                    }
                    arrayList2.add(obj3);
                }
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new Long(((C4168fp2) it2.next()).a));
                }
                ArrayList arrayList4 = new ArrayList(arrayList3);
                ArrayList arrayList5 = new ArrayList(UK.t(list, 10));
                for (Iterator it3 = list.iterator(); it3.hasNext(); it3 = it3) {
                    C4168fp2 c4168fp22 = (C4168fp2) it3.next();
                    Long l = (Long) SK.U(arrayList4);
                    long longValue = l != null ? l.longValue() : 0L;
                    long j2 = currentTimeMillis > longValue ? currentTimeMillis : longValue + 1;
                    arrayList4.add(new Long(j2));
                    ArrayList arrayList6 = arrayList5;
                    arrayList6.add(C4168fp2.a(c4168fp22, j2, j, currentTimeMillis, 124));
                    arrayList5 = arrayList6;
                    arrayList2 = arrayList2;
                    arrayList4 = arrayList4;
                }
                arrayList = arrayList5;
                c5671lp2.b(SK.l0(SK.d0(arrayList2, arrayList), 80));
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
