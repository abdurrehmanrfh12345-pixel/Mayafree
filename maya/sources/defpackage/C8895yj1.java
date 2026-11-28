package defpackage;

/* renamed from: yj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8895yj1 implements InterfaceC0040Aj1 {
    public final String a;

    public C8895yj1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8895yj1) && TX2.b(this.a, ((C8895yj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Here(voice="), this.a, ")");
    }
}
