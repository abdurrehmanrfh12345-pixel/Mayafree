package defpackage;

/* loaded from: classes.dex */
public final class X2 {
    public final float a;
    public final float b;

    public /* synthetic */ X2() {
        this(0.0f, 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X2)) {
            return false;
        }
        X2 x2 = (X2) obj;
        return Float.compare(this.a, x2.a) == 0 && Float.compare(this.b, x2.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Bands(low=" + this.a + ", high=" + this.b + ")";
    }

    public X2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
