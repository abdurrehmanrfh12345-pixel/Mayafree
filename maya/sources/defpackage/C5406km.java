package defpackage;

/* renamed from: km, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5406km {
    public final String a;

    public C5406km(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5406km) && TX2.b(this.a, ((C5406km) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreachable(reason="), this.a, ")");
    }
}
