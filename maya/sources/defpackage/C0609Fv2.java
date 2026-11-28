package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: Fv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0609Fv2 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0089Av2) it.next()).b();
        }
        linkedHashMap.clear();
    }
}
