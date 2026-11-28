package defpackage;

import java.util.List;

/* renamed from: Dj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0353Dj2 extends YJ2 {
    public final List c;

    public C0353Dj2(List list) {
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0353Dj2) && TX2.b(this.c, ((C0353Dj2) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Running(pids="), this.c, ")");
    }
}
