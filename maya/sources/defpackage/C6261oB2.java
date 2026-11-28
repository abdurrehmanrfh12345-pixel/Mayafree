package defpackage;

/* renamed from: oB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6261oB2 extends AbstractC7510tB2 {
    public final int a;

    public C6261oB2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6261oB2) && this.a == ((C6261oB2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("HttpError(status="), this.a, ")");
    }
}
