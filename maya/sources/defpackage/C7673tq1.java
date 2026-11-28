package defpackage;

/* renamed from: tq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7673tq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C7673tq1(float f, float f2, float f3, float f4) {
        super(2, true, false);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7673tq1)) {
            return false;
        }
        C7673tq1 c7673tq1 = (C7673tq1) obj;
        return Float.compare(this.c, c7673tq1.c) == 0 && Float.compare(this.d, c7673tq1.d) == 0 && Float.compare(this.e, c7673tq1.e) == 0 && Float.compare(this.f, c7673tq1.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        return AbstractC4244g8.m(sb, this.f, ')');
    }
}
