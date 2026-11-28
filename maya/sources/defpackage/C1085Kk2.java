package defpackage;

/* renamed from: Kk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1085Kk2 {
    public static final C1085Kk2 c = new C1085Kk2(1.0f, 0.0f);
    public final float a;
    public final float b;

    public C1085Kk2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1085Kk2)) {
            return false;
        }
        C1085Kk2 c1085Kk2 = (C1085Kk2) obj;
        return this.a == c1085Kk2.a && this.b == c1085Kk2.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.a);
        sb.append(", skewX=");
        return AbstractC4244g8.m(sb, this.b, ')');
    }
}
