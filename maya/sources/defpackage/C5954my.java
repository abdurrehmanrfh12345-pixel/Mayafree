package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: my, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5954my {
    public final Object a;
    public final LinkedHashMap b;

    public C5954my(int i) {
        switch (i) {
            case 1:
                this.a = new Object();
                this.b = new LinkedHashMap();
                return;
            default:
                this.a = new Object();
                this.b = new LinkedHashMap();
                new HashSet();
                return;
        }
    }

    public LinkedHashSet a() {
        LinkedHashSet linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet(this.b.values());
        }
        return linkedHashSet;
    }

    public void b(C6402ol c6402ol) {
        synchronized (this.a) {
            try {
                c6402ol.getClass();
                for (String str : new LinkedHashSet((ArrayList) c6402ol.R)) {
                    this.b.put(str, c6402ol.a(str));
                }
            } catch (C8703xy e) {
                throw new Exception(e);
            }
        }
    }

    public C92 c(SE2 se2) {
        C92 c92;
        synchronized (this.a) {
            c92 = (C92) this.b.remove(se2);
        }
        return c92;
    }

    public List d(String str) {
        List q0;
        synchronized (this.a) {
            try {
                LinkedHashMap linkedHashMap = this.b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (TX2.b(((SE2) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    this.b.remove((SE2) it.next());
                }
                q0 = SK.q0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return q0;
    }

    public C92 e(SE2 se2) {
        C92 c92;
        synchronized (this.a) {
            try {
                LinkedHashMap linkedHashMap = this.b;
                Object obj = linkedHashMap.get(se2);
                if (obj == null) {
                    obj = new C92(se2);
                    linkedHashMap.put(se2, obj);
                }
                c92 = (C92) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c92;
    }
}
