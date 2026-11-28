package defpackage;

/* loaded from: classes.dex */
public final class XR0 extends AbstractC8716y03 {
    public final C7571tR a;

    public XR0(C7571tR c7571tR) {
        this.a = c7571tR;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XR0) && TX2.b(this.a, ((XR0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Item(item=" + this.a + ")";
    }
}
