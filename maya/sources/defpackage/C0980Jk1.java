package defpackage;

import java.util.List;

/* renamed from: Jk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0980Jk1 implements InterfaceC1188Lk1 {
    public final List a;

    public C0980Jk1(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0980Jk1) && TX2.b(this.a, ((C0980Jk1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("NeedsDevanagari(words="), this.a, ")");
    }
}
