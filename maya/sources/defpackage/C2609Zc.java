package defpackage;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Zc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2609Zc extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2609Zc(long j, Object obj, Object obj2, int i) {
        super(1);
        this.O = i;
        this.P = j;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C2678Zt0 c2678Zt0;
        String str;
        C2933au0 c2933au0;
        ArrayList d0;
        String str2;
        C2933au0 c2933au02;
        Iterator it;
        C2678Zt0 c2678Zt02;
        Object obj2;
        long j = this.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = this.R;
        Object obj4 = this.Q;
        switch (this.O) {
            case 0:
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) obj3;
                AbstractC8443wv1.e((AbstractC8443wv1) obj, abstractC8693xv1, ((C3115bd) obj4).b.a(OX2.a(abstractC8693xv1.N, abstractC8693xv1.O), this.P, HD0.N));
                return c0589Fq2;
            case 1:
                C2933au0 c2933au03 = (C2933au0) obj;
                ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
                String concat = "h".concat(AbstractC2396Xa2.s(UUID.randomUUID().toString(), "-", "", false));
                C2158Ut0 c2158Ut0 = (C2158Ut0) obj3;
                String str3 = c2158Ut0.f;
                int length = str3.length();
                List list = c2933au03.a;
                if (length > 0) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj2 = it2.next();
                            if (TX2.b(((C2678Zt0) obj2).j, str3)) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    c2678Zt0 = (C2678Zt0) obj2;
                } else {
                    c2678Zt0 = null;
                }
                String str4 = (String) obj4;
                if (c2678Zt0 != null) {
                    d0 = new ArrayList(UK.t(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        C2678Zt0 c2678Zt03 = (C2678Zt0) it3.next();
                        if (TX2.b(c2678Zt03.a, c2678Zt0.a)) {
                            it = it3;
                            c2678Zt02 = c2678Zt0;
                            str2 = str3;
                            c2933au02 = c2933au03;
                            c2678Zt03 = new C2678Zt0(c2678Zt03.a, str4, c2678Zt03.c, c2678Zt03.d, c2678Zt03.e, c2678Zt03.f, c2678Zt03.g, c2678Zt03.h, c2678Zt03.i, c2678Zt03.j, c2678Zt03.k);
                        } else {
                            str2 = str3;
                            c2933au02 = c2933au03;
                            it = it3;
                            c2678Zt02 = c2678Zt0;
                        }
                        d0.add(c2678Zt03);
                        it3 = it;
                        c2678Zt0 = c2678Zt02;
                        str3 = str2;
                        c2933au03 = c2933au02;
                    }
                    str = str3;
                    c2933au0 = c2933au03;
                } else {
                    str = str3;
                    c2933au0 = c2933au03;
                    long j2 = c2158Ut0.h;
                    Long valueOf = Long.valueOf(j2);
                    long j3 = this.P;
                    Long l = j2 > j3 ? valueOf : null;
                    d0 = SK.d0(list, Collections.singletonList(new C2678Zt0(concat, str4, c2158Ut0.a, c2158Ut0.b, c2158Ut0.c, c2158Ut0.d, c2158Ut0.e, j3, l != null ? l.longValue() : 604800000 + j3, c2158Ut0.f, c2158Ut0.g)));
                }
                int length2 = c2158Ut0.g.length();
                C2933au0 c2933au04 = c2933au0;
                List list2 = c2933au04.b;
                if (length2 != 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : list2) {
                        if (!TX2.b(((C2262Vt0) obj5).a, r0)) {
                            arrayList.add(obj5);
                        }
                    }
                    list2 = arrayList;
                }
                int length3 = str.length();
                List list3 = c2933au04.c;
                if (length3 != 0) {
                    String str5 = str;
                    if (!list3.contains(str5)) {
                        list3 = SK.d0(list3, Collections.singletonList(str5));
                    }
                }
                return new C2933au0(d0, list2, list3);
            case 2:
                List list4 = (List) obj4;
                ((C9024zF0) obj).p(list4.size(), new C1457Oa(23, list4), new C1457Oa(24, list4), new C5802mM(new MG0(list4, (InterfaceC1367Nd1) obj3, this.P, 0), true, -632812321));
                return c0589Fq2;
            case 3:
                C8811yO1 c8811yO1 = (C8811yO1) obj;
                long j4 = ((C5343kW0) obj4).b;
                long j5 = c8811yO1.j;
                boolean z = j5 == j4;
                return C8811yO1.a(c8811yO1, 0L, 0L, this.P, c8811yO1.h + 1, ((C5312kO1) obj3).b, z ? 0L : j5, z ? 0L : c8811yO1.k, z ? 0L : c8811yO1.l, c8811yO1.m && c8811yO1.b(), false, 24639);
            case 4:
                long longValue = ((Number) obj).longValue() - j;
                C2663Zp1 c2663Zp1 = (C2663Zp1) obj3;
                int h = c2663Zp1.h();
                while (true) {
                    List list5 = (List) obj4;
                    if (h < list5.size() && ((Number) list5.get(h)).longValue() <= longValue) {
                        h++;
                    }
                }
                c2663Zp1.i(h);
                return c0589Fq2;
            case 5:
                long longValue2 = ((Number) obj).longValue();
                List list6 = WJ0.a;
                int a = WJ0.a(((String) obj4).length(), longValue2 - j);
                C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
                ((C2663Zp1) obj3).i(a);
                return c0589Fq2;
            default:
                C8460wz2 c8460wz2 = (C8460wz2) obj;
                Map map = AbstractC8311wO1.a;
                return AbstractC1564Pa2.X("aaj ", AbstractC8311wO1.d(c8460wz2.a, j, (ZoneId) obj4)) + " - " + ((InterfaceC0543Ff0) obj3).l(c8460wz2.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2609Zc(Object obj, long j, Object obj2, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = j;
        this.R = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2609Zc(Object obj, Object obj2, long j, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = j;
    }
}
