package defpackage;

/* renamed from: Kt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1119Kt0 extends AbstractC1326Mt0 {
    public final String a;

    public C1119Kt0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1119Kt0) && TX2.b(this.a, ((C1119Kt0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Fail(detail="), this.a, ")");
    }
}
