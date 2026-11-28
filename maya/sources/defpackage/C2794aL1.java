package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: aL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2794aL1 extends MX2 {
    public final List a;

    public C2794aL1(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2794aL1) && TX2.b(this.a, ((C2794aL1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Escalate(reasons="), this.a, ")");
    }
}
