package defpackage;

/* renamed from: nk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6150nk1 implements InterfaceC6400ok1 {
    public final String a;

    public C6150nk1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6150nk1) && TX2.b(this.a, ((C6150nk1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unavailable(reason="), this.a, ")");
    }
}
