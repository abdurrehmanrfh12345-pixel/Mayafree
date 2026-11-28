package defpackage;

/* renamed from: lD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5519lD2 {
    public final float a;
    public final float b;

    public C5519lD2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final float[] a() {
        float f = this.a;
        float f2 = this.b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5519lD2)) {
            return false;
        }
        C5519lD2 c5519lD2 = (C5519lD2) obj;
        return Float.compare(this.a, c5519lD2.a) == 0 && Float.compare(this.b, c5519lD2.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        return AbstractC4244g8.m(sb, this.b, ')');
    }
}
