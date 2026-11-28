package defpackage;

/* renamed from: vm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8156vm0 extends FT2 {
    public final long a;

    public C8156vm0(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8156vm0) && this.a == ((C8156vm0) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Retry(afterMs="));
    }
}
