package defpackage;

/* renamed from: jB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5010jB2 extends AbstractC5761mB2 {
    public final int a;

    public C5010jB2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5010jB2) && this.a == ((C5010jB2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("HttpError(status="), this.a, ")");
    }
}
