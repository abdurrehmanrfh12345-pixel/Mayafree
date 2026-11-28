package defpackage;

/* renamed from: mA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5754mA extends UY2 {
    public final String a;

    public C5754mA(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5754mA) && TX2.b(this.a, ((C5754mA) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Server(code="), this.a, ")");
    }
}
