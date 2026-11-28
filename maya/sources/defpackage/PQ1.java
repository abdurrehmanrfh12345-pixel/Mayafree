package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class PQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PQ1(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PQ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new PQ1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList arrayList;
        Iterator it;
        JQ1 jq1;
        Object obj2;
        String str;
        AU1 au1;
        LX2.c(obj);
        Context applicationContext = this.R.getApplicationContext();
        C2980b50 c2980b50 = EnumC5425kq2.X;
        int i = 10;
        int e = CP0.e(UK.t(c2980b50, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
        while (c2957b0.hasNext()) {
            Object next = c2957b0.next();
            linkedHashMap.put(next, new C6675pq2(applicationContext, (EnumC5425kq2) next));
        }
        HashSet hashSet = SU1.h;
        List<AU1> list = (List) GU1.a.getValue();
        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
        for (AU1 au12 : list) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = linkedHashMap.values().iterator();
            while (true) {
                obj2 = null;
                r11 = null;
                Integer valueOf = null;
                if (!it2.hasNext()) {
                    break;
                }
                C6675pq2 c6675pq2 = (C6675pq2) it2.next();
                C0021Ae2 c0021Ae2 = GU1.a;
                arrayList3.add(new QU1(GU1.a(c6675pq2.a(new Object[0], au12.c)), 1.0f, true));
                Iterator it3 = au12.e.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new QU1(GU1.a(c6675pq2.a(new Object[0], ((Number) it3.next()).intValue())), 0.92f, true));
                }
                Integer num = au12.d;
                if (num != null) {
                    arrayList3.add(new QU1(GU1.a(c6675pq2.a(new Object[0], num.intValue())), 0.55f, false));
                }
                if (au12.b == 4) {
                    valueOf = Integer.valueOf(R.string.settings_core_search_crumb_phone);
                } else {
                    String str2 = au12.f;
                    if (str2 != null && (au1 = (AU1) ((Map) GU1.b.getValue()).get(str2)) != null) {
                        valueOf = Integer.valueOf(au1.c);
                    }
                }
                if (valueOf != null) {
                    arrayList3.add(new QU1(GU1.a(c6675pq2.a(new Object[0], valueOf.intValue())), 0.42f, false));
                }
            }
            Iterator it4 = au12.i.iterator();
            while (it4.hasNext()) {
                arrayList3.add(new QU1((String) it4.next(), 0.95f, true));
            }
            ArrayList arrayList4 = new ArrayList();
            String str3 = au12.j;
            if (str3 != null) {
                Iterator it5 = AbstractC6236o51.a.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (TX2.b(((C4234g51) next2).a, str3)) {
                        obj2 = next2;
                        break;
                    }
                }
                C4234g51 c4234g51 = (C4234g51) obj2;
                if (c4234g51 != null) {
                    arrayList4.add(c4234g51.a.replace('_', ' '));
                    arrayList4.addAll(c4234g51.c);
                }
            }
            if (au12.b == 1 && (str = au12.g) != null) {
                List list2 = AbstractC6236o51.p;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : list2) {
                    if (TX2.b(((C3231c51) obj3).a, str)) {
                        arrayList5.add(obj3);
                    }
                }
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    arrayList4.addAll(((C3231c51) it6.next()).c);
                }
            }
            Iterator it7 = SK.E(arrayList4).iterator();
            while (it7.hasNext()) {
                arrayList3.add(new QU1((String) it7.next(), 0.9f, true));
            }
            arrayList2.add(new NU1(au12.a, arrayList3));
        }
        RQ1 rq1 = RQ1.a;
        JQ1 jq12 = (JQ1) RQ1.e.getValue();
        HashMap hashMap = new HashMap();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it8 = arrayList2.iterator();
        while (it8.hasNext()) {
            NU1 nu1 = (NU1) it8.next();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (QU1 qu1 : nu1.b) {
                Set set = ZQ1.a;
                ArrayList i2 = ZQ1.i(qu1.a, jq12);
                if (!i2.isEmpty()) {
                    QU1 qu12 = (QU1) linkedHashMap2.get(i2);
                    if (qu12 == null || qu12.b < qu1.b) {
                        linkedHashMap2.put(i2, qu1);
                    }
                }
            }
            ArrayList arrayList10 = new ArrayList();
            Iterator it9 = linkedHashMap2.entrySet().iterator();
            while (it9.hasNext()) {
                Map.Entry entry = (Map.Entry) it9.next();
                List list3 = (List) entry.getKey();
                QU1 qu13 = (QU1) entry.getValue();
                ArrayList arrayList11 = new ArrayList(UK.t(list3, i));
                Iterator it10 = list3.iterator();
                while (it10.hasNext()) {
                    arrayList11.add((String) ((C1727Qp1) it10.next()).N);
                }
                Iterator it11 = it9;
                ArrayList arrayList12 = new ArrayList(UK.t(list3, 10));
                Iterator it12 = list3.iterator();
                while (it12.hasNext()) {
                    arrayList12.add((String) ((C1727Qp1) it12.next()).O);
                }
                int size = arrayList11.size();
                int[] iArr = new int[size];
                int i3 = 0;
                while (i3 < size) {
                    iArr[i3] = AbstractC5607lZ2.b(hashMap, arrayList6, arrayList7, (String) arrayList11.get(i3), (String) arrayList12.get(i3));
                    i3++;
                    size = size;
                }
                ArrayList arrayList13 = new ArrayList();
                if (!qu13.c || arrayList11.size() < 2) {
                    arrayList = arrayList2;
                    it = it8;
                    jq1 = jq12;
                } else {
                    int size2 = arrayList11.size() - 1;
                    int i4 = 0;
                    while (i4 < size2) {
                        int i5 = size2;
                        Object obj4 = arrayList11.get(i4);
                        Iterator it13 = it8;
                        int i6 = i4 + 1;
                        JQ1 jq13 = jq12;
                        Object obj5 = arrayList11.get(i6);
                        ArrayList arrayList14 = arrayList2;
                        StringBuilder sb = new StringBuilder();
                        sb.append(obj4);
                        sb.append(obj5);
                        String sb2 = sb.toString();
                        Object obj6 = arrayList12.get(i4);
                        Object obj7 = arrayList12.get(i6);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(obj6);
                        sb3.append(obj7);
                        arrayList13.add(Integer.valueOf(AbstractC5607lZ2.b(hashMap, arrayList6, arrayList7, sb2, sb3.toString())));
                        i4 = i6;
                        size2 = i5;
                        it8 = it13;
                        jq12 = jq13;
                        arrayList2 = arrayList14;
                    }
                    arrayList = arrayList2;
                    it = it8;
                    jq1 = jq12;
                    int size3 = arrayList11.size();
                    if (3 <= size3 && size3 < 5) {
                        arrayList13.add(Integer.valueOf(AbstractC5607lZ2.b(hashMap, arrayList6, arrayList7, SK.R(arrayList11, "", null, null, null, 62), SK.R(arrayList12, "", null, null, null, 62))));
                    }
                }
                arrayList8.add(new PU1(iArr, SK.p0(arrayList13), qu13.b));
                arrayList10.add(Integer.valueOf(arrayList8.size() - 1));
                it9 = it11;
                it8 = it;
                jq12 = jq1;
                arrayList2 = arrayList;
                i = 10;
            }
            arrayList9.add(SK.p0(arrayList10));
            i = 10;
        }
        ArrayList arrayList15 = arrayList2;
        JQ1 jq14 = jq12;
        ArrayList arrayList16 = new ArrayList(UK.t(arrayList15, 10));
        Iterator it14 = arrayList15.iterator();
        while (it14.hasNext()) {
            arrayList16.add(((NU1) it14.next()).a);
        }
        String[] strArr = (String[]) arrayList16.toArray(new String[0]);
        String[] strArr2 = (String[]) arrayList6.toArray(new String[0]);
        Set set2 = ZQ1.a;
        ArrayList arrayList17 = new ArrayList(UK.t(arrayList6, 10));
        Iterator it15 = arrayList6.iterator();
        while (it15.hasNext()) {
            arrayList17.add(ZQ1.h((String) it15.next()));
        }
        return new SU1(strArr, strArr2, (String[]) arrayList17.toArray(new String[0]), (String[]) arrayList7.toArray(new String[0]), (PU1[]) arrayList8.toArray(new PU1[0]), (int[][]) arrayList9.toArray(new int[0]), jq14);
    }
}
