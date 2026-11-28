package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: yK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8793yK extends BK {
    public final List a;

    public C8793yK(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8793yK) && TX2.b(this.a, ((C8793yK) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(projects="), this.a, ")");
    }
}
