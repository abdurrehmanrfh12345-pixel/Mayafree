package defpackage;

/* renamed from: bv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3187bv extends AbstractC3437cv {
    public final String a;

    public C3187bv(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3187bv) && TX2.b(this.a, ((C3187bv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Trace(line="), this.a, ")");
    }
}
