package defpackage;

/* renamed from: aq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2917aq0 implements InterfaceC3418cq0 {
    public final String a;

    public C2917aq0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2917aq0) && TX2.b(this.a, ((C2917aq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Weak(why="), this.a, ")");
    }
}
