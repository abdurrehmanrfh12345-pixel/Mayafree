package defpackage;

import java.util.List;

/* renamed from: vR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8071vR extends P03 {
    public final List b;

    public C8071vR(List list) {
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8071vR) && TX2.b(this.b, ((C8071vR) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(options="), this.b, ")");
    }
}
