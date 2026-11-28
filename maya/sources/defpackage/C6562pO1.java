package defpackage;

/* renamed from: pO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6562pO1 extends AbstractC6353oY2 {
    public final long a;

    public C6562pO1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6562pO1) && this.a == ((C6562pO1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("Every(minutes="));
    }
}
