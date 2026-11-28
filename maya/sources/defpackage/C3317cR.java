package defpackage;

import java.util.List;

/* renamed from: cR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3317cR extends AbstractC4320gR {
    public final List a;

    public C3317cR(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3317cR) && TX2.b(this.a, ((C3317cR) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(options="), this.a, ")");
    }
}
