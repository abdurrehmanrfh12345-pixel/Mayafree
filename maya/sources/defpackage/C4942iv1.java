package defpackage;

/* renamed from: iv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4942iv1 implements InterfaceC5444kv1 {
    public final String a;

    public C4942iv1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4942iv1) && TX2.b(this.a, ((C4942iv1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unavailable(why="), this.a, ")");
    }
}
