package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: ny, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6204ny {
    public static final C6204ny b;
    public static final C6204ny c;
    public LinkedHashSet a;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, ny] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, ny] */
    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C7532tH0(0));
        ?? obj = new Object();
        obj.a = linkedHashSet;
        b = obj;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C7532tH0(1));
        ?? obj2 = new Object();
        obj2.a = linkedHashSet2;
        c = obj2;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            C7532tH0 c7532tH0 = (C7532tH0) it.next();
            List<InterfaceC0822Hx> unmodifiableList = Collections.unmodifiableList(arrayList2);
            c7532tH0.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (InterfaceC0822Hx interfaceC0822Hx : unmodifiableList) {
                AbstractC9082zT2.d("The camera info doesn't contain internal implementation.", interfaceC0822Hx instanceof InterfaceC0822Hx);
                if (interfaceC0822Hx.c() == c7532tH0.a) {
                    arrayList3.add(interfaceC0822Hx);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final LinkedHashSet b(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1030Jx) it.next()).h());
        }
        ArrayList a = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            InterfaceC1030Jx interfaceC1030Jx = (InterfaceC1030Jx) it2.next();
            if (a.contains(interfaceC1030Jx.h())) {
                linkedHashSet2.add(interfaceC1030Jx);
            }
        }
        return linkedHashSet2;
    }

    public final Integer c() {
        Iterator it = this.a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            C7532tH0 c7532tH0 = (C7532tH0) it.next();
            if (c7532tH0 instanceof C7532tH0) {
                Integer valueOf = Integer.valueOf(c7532tH0.a);
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }
}
