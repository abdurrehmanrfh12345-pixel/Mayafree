package defpackage;

import java.util.List;

/* renamed from: Eu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0499Eu0 extends AbstractC1019Ju0 {
    public final List a;

    public C0499Eu0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0499Eu0) && TX2.b(this.a, ((C0499Eu0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Items(items="), this.a, ")");
    }
}
