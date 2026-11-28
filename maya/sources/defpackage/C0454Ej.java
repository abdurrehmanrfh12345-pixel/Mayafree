package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Ej, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0454Ej {
    public final LinkedHashMap a;

    public C0454Ej(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.a = new LinkedHashMap();
                return;
        }
    }

    public static C0246Cj e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C0350Dj) it.next()).b);
        }
        return new C0246Cj(arrayList2, ((C0350Dj) SK.K(arrayList)).a, ((C0350Dj) SK.S(arrayList)).a);
    }

    public C4585hU1 a() {
        C4585hU1 c4585hU1 = new C4585hU1();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            C6183ns2 c6183ns2 = (C6183ns2) entry.getValue();
            if (c6183ns2.c) {
                c4585hU1.a(c6183ns2.a);
                arrayList.add((String) entry.getKey());
            }
        }
        arrayList.toString();
        return c4585hU1;
    }

    public Collection b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((C6183ns2) entry.getValue()).c) {
                arrayList.add(((C6183ns2) entry.getValue()).a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public Collection c() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((C6183ns2) entry.getValue()).c) {
                arrayList.add(((C6183ns2) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public boolean d(String str) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            return ((C6183ns2) linkedHashMap.get(str)).c;
        }
        return false;
    }

    public void f(String str, C4836iU1 c4836iU1, InterfaceC6683ps2 interfaceC6683ps2) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            C6183ns2 c6183ns2 = new C6183ns2(c4836iU1, interfaceC6683ps2);
            C6183ns2 c6183ns22 = (C6183ns2) linkedHashMap.get(str);
            c6183ns2.c = c6183ns22.c;
            c6183ns2.d = c6183ns22.d;
            linkedHashMap.put(str, c6183ns2);
        }
    }

    public C0454Ej(String str) {
        this.a = new LinkedHashMap();
    }
}
