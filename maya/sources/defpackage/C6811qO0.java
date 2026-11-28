package defpackage;

import java.util.List;

/* renamed from: qO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6811qO0 extends AbstractC6217o03 {
    public final List a;

    public C6811qO0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6811qO0) && TX2.b(this.a, ((C6811qO0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(tokens="), this.a, ")");
    }
}
