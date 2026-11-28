package defpackage;

/* renamed from: cH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3278cH0 extends AbstractC5032jH0 {
    public final long a;

    public C3278cH0(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3278cH0) && this.a == ((C3278cH0) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Exhausted(resetsAt="));
    }
}
