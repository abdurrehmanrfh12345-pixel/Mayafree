package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: ps1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6682ps1 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final C6432os1 a(String str) {
        Object obj;
        Iterator it = this.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C6432os1) obj).g, str)) {
                break;
            }
        }
        return (C6432os1) obj;
    }

    public final boolean b(long j, InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        LinkedHashMap linkedHashMap = this.a;
        C6432os1 c6432os1 = (C6432os1) linkedHashMap.get(str);
        if (c6432os1 == null) {
            return false;
        }
        linkedHashMap.put(str, C6432os1.a((C6432os1) interfaceC0543Ff0.l(c6432os1), 0L, null, null, 0, 0L, null, null, null, null, null, null, j, false, false, false, false, 8126463));
        return true;
    }
}
