package defpackage;

import java.util.List;

/* renamed from: d92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3499d92 implements InterfaceC4000f92 {
    public final List a;

    public C3499d92(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3499d92) && TX2.b(this.a, ((C3499d92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Needs(asks="), this.a, ")");
    }
}
