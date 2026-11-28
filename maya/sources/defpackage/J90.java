package defpackage;

/* loaded from: classes.dex */
public final class J90 {
    public final float a;
    public final InterfaceC6113nb0 b;

    public J90(float f, InterfaceC6113nb0 interfaceC6113nb0) {
        this.a = f;
        this.b = interfaceC6113nb0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J90)) {
            return false;
        }
        J90 j90 = (J90) obj;
        return Float.compare(this.a, j90.a) == 0 && TX2.b(this.b, j90.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
