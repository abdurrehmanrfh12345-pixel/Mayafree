package defpackage;

import java.util.List;

/* renamed from: jI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5037jI1 extends AbstractC7348sX2 {
    public final List a;

    public C5037jI1(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5037jI1) && TX2.b(this.a, ((C5037jI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Items(items="), this.a, ")");
    }
}
