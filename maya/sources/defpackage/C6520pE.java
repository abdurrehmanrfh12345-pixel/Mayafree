package defpackage;

/* renamed from: pE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6520pE extends AbstractC9106zZ2 {
    public final String a;

    public C6520pE(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6520pE) && TX2.b(this.a, ((C6520pE) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Server(code="), this.a, ")");
    }
}
