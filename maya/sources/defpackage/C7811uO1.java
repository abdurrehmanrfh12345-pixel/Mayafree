package defpackage;

/* renamed from: uO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7811uO1 extends AbstractC6603pY2 {
    public final long a;

    public C7811uO1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7811uO1) && this.a == ((C7811uO1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, ")", new StringBuilder("At(epochMs="));
    }
}
