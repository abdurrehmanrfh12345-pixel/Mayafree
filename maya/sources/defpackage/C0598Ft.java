package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ft, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0598Ft extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0598Ft(C1221Lt c1221Lt, CS cs, String str) {
        super(2, cs);
        this.R = c1221Lt;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0598Ft) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0598Ft(this.R, cs, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        Object c0078At;
        LX2.c(obj);
        C1221Lt c1221Lt = this.R;
        Object obj3 = c1221Lt.b;
        String str = this.S;
        synchronized (obj3) {
            try {
                c1221Lt.d();
                String p0 = AbstractC1564Pa2.p0(300, PX2.c(str));
                Iterator it = ((Iterable) c1221Lt.e.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (AbstractC2396Xa2.o(((C8683xt) obj2).b, p0)) {
                        break;
                    }
                }
                C8683xt c8683xt = (C8683xt) obj2;
                if (c8683xt != null) {
                    if (((Number) c1221Lt.g.getValue()).longValue() != c8683xt.a) {
                        c1221Lt.e((List) c1221Lt.e.getValue(), c8683xt.a);
                    }
                    c0078At = new C8933yt(c8683xt);
                } else if (((List) c1221Lt.e.getValue()).size() >= 25) {
                    c0078At = C9183zt.a;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterable iterable = (Iterable) c1221Lt.e.getValue();
                    ArrayList arrayList = new ArrayList(UK.t(iterable, 10));
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Long(((C8683xt) it2.next()).a));
                    }
                    Long l = (Long) SK.U(arrayList);
                    long longValue = l != null ? l.longValue() : 0L;
                    long j = currentTimeMillis > longValue ? currentTimeMillis : longValue + 1;
                    H30 h30 = H30.N;
                    C8683xt c8683xt2 = new C8683xt(j, p0, "", "", "", h30, h30, "", h30, h30, "", h30, h30, "", "", "", currentTimeMillis);
                    c1221Lt.e(SK.e0(c8683xt2, (Collection) c1221Lt.e.getValue()), j);
                    c0078At = new C0078At(c8683xt2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0078At;
    }
}
