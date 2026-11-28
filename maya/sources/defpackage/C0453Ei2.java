package defpackage;

/* renamed from: Ei2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0453Ei2 extends VJ2 {
    public final String b;

    public C0453Ei2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0453Ei2) && TX2.b(this.b, ((C0453Ei2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(what="), this.b, ")");
    }
}
