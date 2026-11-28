package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: gN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4306gN1 implements InterfaceC4055fN1 {
    public final InterfaceC0543Ff0 a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;

    public C4306gN1(Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = interfaceC0543Ff0;
        this.b = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @Override // defpackage.InterfaceC4055fN1
    public final InterfaceC3804eN1 a(String str, InterfaceC0439Ef0 interfaceC0439Ef0) {
        int length = str.length();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            if (!AbstractC5857mZ2.c(str.charAt(i))) {
                break;
            }
            i++;
        }
        if (!(!z)) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.c;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = new ArrayList();
            linkedHashMap.put(str, obj);
        }
        ((List) obj).add(interfaceC0439Ef0);
        return new C0556Fi1(this, str, interfaceC0439Ef0);
    }

    @Override // defpackage.InterfaceC4055fN1
    public final boolean b(Object obj) {
        return ((Boolean) this.a.l(obj)).booleanValue();
    }

    @Override // defpackage.InterfaceC4055fN1
    public final Map c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.b);
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object a = ((InterfaceC0439Ef0) list.get(0)).a();
                if (a == null) {
                    continue;
                } else {
                    if (!b(a)) {
                        throw new IllegalStateException(AbstractC9098zX2.a(a).toString());
                    }
                    linkedHashMap.put(str, TK.i(a));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object a2 = ((InterfaceC0439Ef0) list.get(i)).a();
                    if (a2 != null && !b(a2)) {
                        throw new IllegalStateException(AbstractC9098zX2.a(a2).toString());
                    }
                    arrayList.add(a2);
                }
                linkedHashMap.put(str, arrayList);
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.InterfaceC4055fN1
    public final Object d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
