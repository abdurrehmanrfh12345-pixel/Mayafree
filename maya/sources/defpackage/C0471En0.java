package defpackage;

import java.util.List;

/* renamed from: En0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0471En0 {
    public final List a;

    public C0471En0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0471En0) && TX2.b(this.a, ((C0471En0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Found(keys="), this.a, ")");
    }
}
