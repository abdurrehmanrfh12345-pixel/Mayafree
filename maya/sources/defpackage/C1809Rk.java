package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Rk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1809Rk extends AbstractC1098Ko {
    public final List a;

    public C1809Rk(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1098Ko)) {
            return false;
        }
        return this.a.equals(((C1809Rk) ((AbstractC1098Ko) obj)).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("BatchedLogRequest{logRequests="), this.a, "}");
    }
}
