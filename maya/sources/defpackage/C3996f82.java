package defpackage;

/* renamed from: f82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3996f82 extends AbstractC4247g82 {
    public final String a;

    public C3996f82(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3996f82) && TX2.b(this.a, ((C3996f82) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unavailable(reason="), this.a, ")");
    }
}
