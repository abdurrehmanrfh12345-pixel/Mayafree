package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: x02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8465x02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ B02 R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8465x02(B02 b02, List list, CS cs) {
        super(2, cs);
        this.R = b02;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8465x02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8465x02(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        String b;
        C7465t02 c7465t02;
        LX2.c(obj);
        String str = AbstractC7215s02.a;
        int i = 0;
        if (!(AbstractC7215s02.a.length() > 0 && (AbstractC7215s02.b.isEmpty() ^ true))) {
            return new Integer(0);
        }
        C0779Hm0 c0779Hm0 = B02.g;
        B02 b02 = this.R;
        b02.getClass();
        List c = B02.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : c) {
            if (((TB) obj3).e) {
                arrayList.add(obj3);
            }
        }
        List<TB> list = this.S;
        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
        for (TB tb : list) {
            arrayList2.add(new C7715u02(tb.a, tb.d));
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TB tb2 = (TB) it.next();
            arrayList3.add(new C7715u02(tb2.a, tb2.d));
        }
        List<C6965r02> a = b02.a();
        ArrayList arrayList4 = new ArrayList(UK.t(a, 10));
        for (C6965r02 c6965r02 : a) {
            arrayList4.add(new C7465t02(c6965r02.a, c6965r02.d, c6965r02.e));
        }
        ArrayList arrayList5 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList5.add(AbstractC1564Pa2.s0(((C7715u02) it2.next()).a).toString().toLowerCase(Locale.ROOT));
        }
        Set t0 = SK.t0(arrayList5);
        int e = CP0.e(UK.t(arrayList4, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            linkedHashMap.put(AbstractC1564Pa2.s0(((C7465t02) next).a).toString().toLowerCase(Locale.ROOT), next);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            C7715u02 c7715u02 = (C7715u02) next2;
            String lowerCase = AbstractC1564Pa2.s0(c7715u02.a).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.length() != 0 && hashSet.add(lowerCase) && !t0.contains(lowerCase) && (c7465t02 = (C7465t02) linkedHashMap.get(lowerCase)) != null && TX2.b(c7465t02.b, "store")) {
                String str2 = c7715u02.b;
                if ((!AbstractC2396Xa2.p(str2)) && !TX2.b(c7465t02.c, str2)) {
                    arrayList6.add(next2);
                }
            }
        }
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            C7715u02 c7715u022 = (C7715u02) it5.next();
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it6.next();
                if (AbstractC2396Xa2.o(((TB) obj2).a, c7715u022.a)) {
                    break;
                }
            }
            TB tb3 = (TB) obj2;
            if (tb3 != null && (b = B02.b(tb3)) != null && b02.f(b, "store", tb3.d) == null) {
                i++;
            }
        }
        return new Integer(i);
    }
}
