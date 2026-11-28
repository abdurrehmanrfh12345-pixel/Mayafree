package defpackage;

/* renamed from: lm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5656lm {
    public final int a;

    public C5656lm(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5656lm) && this.a == ((C5656lm) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Updated(count="), this.a, ")");
    }
}
