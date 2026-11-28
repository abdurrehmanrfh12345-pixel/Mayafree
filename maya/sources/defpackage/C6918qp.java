package defpackage;

/* renamed from: qp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6918qp implements InterfaceC7417sp {
    public final EnumC6418op a;

    public C6918qp(EnumC6418op enumC6418op) {
        this.a = enumC6418op;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6918qp) && this.a == ((C6918qp) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(why=" + this.a + ")";
    }
}
