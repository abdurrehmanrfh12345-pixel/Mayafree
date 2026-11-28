package defpackage;

/* loaded from: classes.dex */
public final class FK implements HK {
    public final long a;

    public FK(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FK) && this.a == ((FK) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("TooBig(chars="));
    }
}
