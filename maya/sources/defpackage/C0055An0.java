package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: An0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0055An0 {
    public final List a;

    public C0055An0(List list) {
        this.a = list;
    }

    public final long a() {
        Long l;
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            Long valueOf = Long.valueOf(((C0263Cn0) it.next()).a);
            while (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((C0263Cn0) it.next()).a);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            l = valueOf;
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0055An0) && TX2.b(this.a, ((C0055An0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ok(steps="), this.a, ")");
    }
}
