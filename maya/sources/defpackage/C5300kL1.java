package defpackage;

/* renamed from: kL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5300kL1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C5300kL1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5300kL1)) {
            return false;
        }
        C5300kL1 c5300kL1 = (C5300kL1) obj;
        return this.a == c5300kL1.a && this.b == c5300kL1.b && this.c == c5300kL1.c && this.d == c5300kL1.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.a);
        sb.append(", focusedAlpha=");
        sb.append(this.b);
        sb.append(", hoveredAlpha=");
        sb.append(this.c);
        sb.append(", pressedAlpha=");
        return AbstractC4244g8.m(sb, this.d, ')');
    }
}
