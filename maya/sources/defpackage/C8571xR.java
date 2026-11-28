package defpackage;

/* renamed from: xR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8571xR extends P03 {
    public final C7571tR b;

    public C8571xR(C7571tR c7571tR) {
        this.b = c7571tR;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8571xR) && TX2.b(this.b, ((C8571xR) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "One(item=" + this.b + ")";
    }
}
