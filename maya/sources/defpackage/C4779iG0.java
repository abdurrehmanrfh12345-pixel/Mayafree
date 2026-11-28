package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: iG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4779iG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C6029nG0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4779iG0(String str, C6029nG0 c6029nG0, long j, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c6029nG0;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4779iG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4779iG0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList arrayList;
        Object obj2;
        LX2.c(obj);
        String obj3 = AbstractC1564Pa2.s0(this.R).toString();
        C6029nG0 c6029nG0 = this.S;
        Object obj4 = c6029nG0.b;
        long j = this.T;
        synchronized (obj4) {
            c6029nG0.e();
            Iterable iterable = (Iterable) c6029nG0.e.getValue();
            arrayList = new ArrayList();
            for (Object obj5 : iterable) {
                if (((VF0) obj5).b == j) {
                    arrayList.add(obj5);
                }
            }
        }
        if (obj3.length() == 0 || arrayList.isEmpty()) {
            return H30.N;
        }
        Long l = AbstractC2292Wa2.l(obj3);
        if (l != null) {
            long longValue = l.longValue();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (((VF0) obj2).a == longValue) {
                    break;
                }
            }
            VF0 vf0 = (VF0) obj2;
            if (vf0 != null) {
                return Collections.singletonList(vf0);
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = obj3.length();
        for (int i = 0; i < length; i++) {
            char charAt = obj3.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (sb2.length() >= 7) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str = ((VF0) next).d;
                StringBuilder sb3 = new StringBuilder();
                int length2 = str.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char charAt2 = str.charAt(i2);
                    if (Character.isDigit(charAt2)) {
                        sb3.append(charAt2);
                    }
                }
                if (AbstractC2396Xa2.m(AbstractC1564Pa2.q0(10, sb3.toString()), AbstractC1564Pa2.q0(10, sb2), false)) {
                    arrayList2.add(next);
                }
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (AbstractC2396Xa2.o(((VF0) next2).c, obj3)) {
                arrayList3.add(next2);
            }
        }
        if (!arrayList3.isEmpty()) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            VF0 vf02 = (VF0) next3;
            if (AbstractC1564Pa2.x(vf02.c, obj3, true) || AbstractC1564Pa2.x(obj3, vf02.c, true)) {
                arrayList4.add(next3);
            }
        }
        if (!arrayList4.isEmpty()) {
            return arrayList4;
        }
        List k = AbstractC8824yR2.k(obj3, arrayList, 0.74f, C0619Fy0.o0);
        if (k.isEmpty()) {
            return H30.N;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : k) {
            if (((Number) ((C1727Qp1) k.get(0)).O).floatValue() - ((Number) ((C1727Qp1) obj6).O).floatValue() < 0.05f) {
                arrayList5.add(obj6);
            }
        }
        ArrayList arrayList6 = new ArrayList(UK.t(arrayList5, 10));
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add((VF0) ((C1727Qp1) it5.next()).N);
        }
        return arrayList6;
    }
}
