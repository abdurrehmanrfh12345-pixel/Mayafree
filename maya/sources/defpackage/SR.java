package defpackage;

/* loaded from: classes.dex */
public final class SR extends S03 {
    public final C7571tR a;

    public SR(C7571tR c7571tR) {
        this.a = c7571tR;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SR) && TX2.b(this.a, ((SR) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Moved(item=" + this.a + ")";
    }
}
