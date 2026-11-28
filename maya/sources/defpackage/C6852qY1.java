package defpackage;

import java.util.List;

/* renamed from: qY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6852qY1 extends AbstractC7601tY1 {
    public final List a;

    public C6852qY1(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6852qY1) && TX2.b(this.a, ((C6852qY1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(candidates="), this.a, ")");
    }
}
