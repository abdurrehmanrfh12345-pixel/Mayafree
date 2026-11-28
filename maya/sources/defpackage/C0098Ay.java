package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: Ay, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0098Ay {
    public final ArrayList a = new ArrayList();

    public C0098Ay(LinkedHashSet linkedHashSet) {
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            this.a.add(((InterfaceC1030Jx) it.next()).h().e());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0098Ay) {
            return this.a.equals(((C0098Ay) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 53;
    }
}
