package defpackage;

/* renamed from: yR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8821yR extends Q03 {
    public final C7571tR a;

    public C8821yR(C7571tR c7571tR) {
        this.a = c7571tR;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8821yR) && TX2.b(this.a, ((C8821yR) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Expand(item=" + this.a + ")";
    }
}
