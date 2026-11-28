package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: be0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3120be0 {
    public final ArrayList a;

    public C3120be0(C2869ae0... c2869ae0Arr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C2869ae0 c2869ae0 : c2869ae0Arr) {
            String a = c2869ae0.a();
            Object obj = linkedHashMap.get(a);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(a, obj);
            }
            ((List) obj).add(c2869ae0);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(AT0.j(AbstractC8232w42.g("'", str, "' must be unique. Actual [ ["), SK.R(list, null, null, null, null, 63), ']').toString());
            }
            YK.w(list, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.a = arrayList2;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((C2869ae0) arrayList2.get(i)).getClass();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3120be0) && TX2.b(this.a, ((C3120be0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
