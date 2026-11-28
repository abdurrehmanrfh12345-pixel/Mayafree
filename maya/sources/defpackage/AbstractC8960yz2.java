package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: yz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8960yz2 {
    public static final List a = TK.m("utha", "uthna", "uthne", "uthao", "uthaa", "jaga", "jagana", "jagaa", "jagao", "wake", "neend", "subah", "morning", "so raha", "so jaun", "sone ja", "good night");

    public static boolean a(int i, String str, ArrayList arrayList) {
        if (c(str)) {
            return true;
        }
        ArrayList I = SK.I(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = I.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!AbstractC2396Xa2.p((String) next)) {
                arrayList2.add(next);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            return 3 <= i && i < 11;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (c((String) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static C8210vz2 b(List list, List list2, long j, ZoneId zoneId) {
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(zoneId).toLocalDate();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long j2 = ((C8460wz2) obj).a;
            if (j2 >= j - 60000 && TX2.b(Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate(), localDate)) {
                arrayList.add(obj);
            }
        }
        List l0 = SK.l0(SK.k0(arrayList, new Z52(18)), 6);
        LocalDate minusDays = localDate.minusDays(1L);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            C8710xz2 c8710xz2 = (C8710xz2) obj2;
            if (c8710xz2.a && (!AbstractC2396Xa2.p(c8710xz2.b)) && TX2.b(Instant.ofEpochMilli(c8710xz2.c).atZone(zoneId).toLocalDate(), minusDays)) {
                arrayList2.add(obj2);
            }
        }
        List k0 = SK.k0(arrayList2, new Z52(19));
        ArrayList arrayList3 = new ArrayList(UK.t(k0, 10));
        Iterator it = k0.iterator();
        while (it.hasNext()) {
            arrayList3.add(AbstractC1564Pa2.p0(140, AbstractC1564Pa2.s0(((C8710xz2) it.next()).b.replace('\n', ' ')).toString()));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() >= 6) {
                arrayList4.add(next);
            }
        }
        return new C8210vz2(l0, SK.m0(6, arrayList4));
    }

    public static boolean c(String str) {
        if (AbstractC2396Xa2.p(str)) {
            return false;
        }
        String g = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str)), " ");
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(g, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }
}
