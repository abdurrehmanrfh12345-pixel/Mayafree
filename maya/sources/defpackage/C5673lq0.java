package defpackage;

import java.util.List;

/* renamed from: lq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5673lq0 {
    public final List a;

    public C5673lq0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5673lq0) && TX2.b(this.a, ((C5673lq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Subscribed(boards="), this.a, ")");
    }
}
