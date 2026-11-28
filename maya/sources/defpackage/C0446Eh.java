package defpackage;

import java.util.List;

/* renamed from: Eh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0446Eh extends AbstractC0550Fh {
    public final List a;

    public C0446Eh(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0446Eh) && TX2.b(this.a, ((C0446Eh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Miss(near="), this.a, ")");
    }
}
