package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: It, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0910It extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C1221Lt S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0910It(C1221Lt c1221Lt, CS cs, String str) {
        super(2, cs);
        this.R = str;
        this.S = c1221Lt;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0910It) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0910It(this.S, cs, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List list;
        Object obj2;
        LX2.c(obj);
        String obj3 = AbstractC1564Pa2.s0(this.R).toString();
        C1221Lt c1221Lt = this.S;
        synchronized (c1221Lt.b) {
            c1221Lt.d();
            list = (List) c1221Lt.e.getValue();
        }
        if (obj3.length() == 0 || list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (AbstractC2396Xa2.o(((C8683xt) obj2).b, obj3)) {
                break;
            }
        }
        C8683xt c8683xt = (C8683xt) obj2;
        if (c8683xt != null) {
            return c8683xt;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : list) {
            C8683xt c8683xt2 = (C8683xt) obj4;
            if (AbstractC1564Pa2.x(c8683xt2.b, obj3, true) || AbstractC1564Pa2.x(obj3, c8683xt2.b, true)) {
                arrayList.add(obj4);
            }
        }
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        if (arrayList.size() > 1) {
            return null;
        }
        List k = AbstractC8824yR2.k(obj3, list, 0.7f, C2908ao.Y);
        if (k.isEmpty()) {
            return null;
        }
        if (k.size() <= 1 || ((Number) ((C1727Qp1) k.get(0)).O).floatValue() - ((Number) ((C1727Qp1) k.get(1)).O).floatValue() >= 0.05f) {
            return (C8683xt) ((C1727Qp1) k.get(0)).N;
        }
        return null;
    }
}
