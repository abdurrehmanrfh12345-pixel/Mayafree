package defpackage;

import java.util.List;

/* renamed from: Bh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0134Bh extends AbstractC0550Fh {
    public final List a;

    public C0134Bh(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0134Bh) && TX2.b(this.a, ((C0134Bh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(candidates="), this.a, ")");
    }
}
