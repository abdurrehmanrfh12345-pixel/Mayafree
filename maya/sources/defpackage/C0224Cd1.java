package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Cd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0224Cd1 {
    public final Map a;
    public final CP b;

    public C0224Cd1(Map map, boolean z) {
        this.a = map;
        this.b = new CP(z);
    }

    public final Map a() {
        C1727Qp1 c1727Qp1;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int e = CP0.e(UK.t(entrySet, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                c1727Qp1 = new C1727Qp1(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                c1727Qp1 = new C1727Qp1(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c1727Qp1.N, c1727Qp1.O);
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public final void b() {
        if (!(!((AtomicBoolean) this.b.O).get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public final Object c(C7259sB1 c7259sB1) {
        Object obj = this.a.get(c7259sB1);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(C7259sB1 c7259sB1) {
        b();
        this.a.remove(c7259sB1);
    }

    public final void e(C7259sB1 c7259sB1, Object obj) {
        b();
        if (obj == null) {
            d(c7259sB1);
            return;
        }
        boolean z = obj instanceof Set;
        Map map = this.a;
        if (z) {
            map.put(c7259sB1, Collections.unmodifiableSet(SK.t0((Set) obj)));
        } else if (!(obj instanceof byte[])) {
            map.put(c7259sB1, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            map.put(c7259sB1, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[LOOP:0: B:16:0x002d->B:31:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof C0224Cd1)) {
            return false;
        }
        C0224Cd1 c0224Cd1 = (C0224Cd1) obj;
        Map map = c0224Cd1.a;
        Map map2 = this.a;
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        Map map3 = c0224Cd1.a;
        if (!map3.isEmpty()) {
            for (Map.Entry entry : map3.entrySet()) {
                Object obj2 = map2.get(entry.getKey());
                if (obj2 != null) {
                    Object value = entry.getValue();
                    if (!(value instanceof byte[])) {
                        z = TX2.b(value, obj2);
                    } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                        z = true;
                    }
                    if (z) {
                        return false;
                    }
                }
                z = false;
                if (z) {
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return SK.R(this.a.entrySet(), ",\n", "{\n", "\n}", C3995f81.k0, 24);
    }

    public /* synthetic */ C0224Cd1(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
