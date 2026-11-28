package defpackage;

/* renamed from: sq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7423sq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C7423sq1(float f, float f2, float f3, float f4) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7423sq1)) {
            return false;
        }
        C7423sq1 c7423sq1 = (C7423sq1) obj;
        return Float.compare(this.c, c7423sq1.c) == 0 && Float.compare(this.d, c7423sq1.d) == 0 && Float.compare(this.e, c7423sq1.e) == 0 && Float.compare(this.f, c7423sq1.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        return AbstractC4244g8.m(sb, this.f, ')');
    }
}
