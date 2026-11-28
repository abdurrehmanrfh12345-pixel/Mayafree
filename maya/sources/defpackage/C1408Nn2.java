package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;

/* renamed from: Nn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1408Nn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long R;
    public final /* synthetic */ C0993Jn2 S;
    public final /* synthetic */ WB T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408Nn2(long j, C0993Jn2 c0993Jn2, WB wb, String str, CS cs) {
        super(2, cs);
        this.R = j;
        this.S = c0993Jn2;
        this.T = wb;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1408Nn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1408Nn2(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List c;
        Object obj2;
        String e;
        LX2.c(obj);
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.R;
        long j2 = j == Long.MAX_VALUE ? 0L : currentTimeMillis - j;
        C0993Jn2 c0993Jn2 = this.S;
        c0993Jn2.getClass();
        synchronized (C0993Jn2.d) {
            c = c0993Jn2.c();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : c) {
            if (((C0889In2) obj3).a >= j2) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0889In2 c0889In2 = (C0889In2) it.next();
            arrayList2.add(new C9162zn2(c0889In2.h, c0889In2.a, c0889In2.g));
        }
        List c2 = VJ2.c((Context) this.T.e);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : c2) {
            C7958uz0 c7958uz0 = (C7958uz0) obj4;
            if (c7958uz0.b >= j2 && !TX2.b(c7958uz0.e, "watchman")) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C7958uz0 c7958uz02 = (C7958uz0) it2.next();
            long j3 = c7958uz02.b;
            String str = c7958uz02.d;
            List singletonList = Collections.singletonList(str);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : singletonList) {
                if (!AbstractC2396Xa2.p((String) obj5)) {
                    arrayList5.add(obj5);
                }
            }
            arrayList4.add(new C9162zn2(AbstractC2396Xa2.p(str) ? 1 : 0, j3, arrayList5));
        }
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        ArrayList d0 = SK.d0(arrayList4, arrayList2);
        TimeZone timeZone = TimeZone.getDefault();
        boolean isEmpty = d0.isEmpty();
        String str2 = this.U;
        if (isEmpty) {
            return str2.concat(" phone ko kisi aur ne haath nahi lagaya — jab tak touch guard ya face lock dekh raha tha.");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it3 = SK.k0(d0, new Z52(13)).iterator();
        while (it3.hasNext()) {
            Iterator it4 = C0161Bn2.g((C9162zn2) it3.next()).iterator();
            while (it4.hasNext()) {
                String str3 = (String) it4.next();
                Integer num = (Integer) linkedHashMap.get(str3);
                if (num == null) {
                    num = 0;
                }
                linkedHashMap.put(str3, Integer.valueOf(num.intValue() + 1));
            }
        }
        String str4 = str2 + " " + d0.size() + " baar phone ko haath lagaya gaya: " + SK.R(linkedHashMap.entrySet(), ", ", null, null, C3893ej2.l0, 30) + ".";
        Iterator it5 = d0.iterator();
        if (it5.hasNext()) {
            Object next = it5.next();
            if (it5.hasNext()) {
                long j4 = ((C9162zn2) next).a;
                do {
                    Object next2 = it5.next();
                    long j5 = ((C9162zn2) next2).a;
                    if (j4 < j5) {
                        next = next2;
                        j4 = j5;
                    }
                } while (it5.hasNext());
            }
            obj2 = next;
        } else {
            obj2 = null;
        }
        C9162zn2 c9162zn2 = (C9162zn2) obj2;
        long a = C0161Bn2.a(currentTimeMillis, timeZone);
        long j6 = c9162zn2.a;
        int a2 = (int) ((a - C0161Bn2.a(j6, timeZone)) / 86400000);
        if (a2 <= 0) {
            e = "aaj";
        } else if (a2 == 1) {
            e = "kal";
        } else if (a2 == 2) {
            e = "parson";
        } else if (a2 < 7) {
            e = a2 + " din pehle, " + C0161Bn2.e(j6, timeZone, "EEE");
        } else {
            e = C0161Bn2.e(j6, timeZone, "d MMM");
        }
        StringBuilder h = AbstractC8232w42.h(str4, " Aakhri baar ", AbstractC3830eU.j(e, " ", C0161Bn2.e(j6, timeZone, "h:mm a")), " (", SK.R(C0161Bn2.g(c9162zn2), ", ", null, null, null, 62));
        h.append(").");
        return h.toString();
    }
}
