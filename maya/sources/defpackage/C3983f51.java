package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: f51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3983f51 extends V03 {
    public final List a;

    public C3983f51(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3983f51) && TX2.b(this.a, ((C3983f51) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Several(options="), this.a, ")");
    }
}
