package defpackage;

/* renamed from: Bq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0172Bq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C0172Bq1(float f, float f2, float f3, float f4) {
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
        if (!(obj instanceof C0172Bq1)) {
            return false;
        }
        C0172Bq1 c0172Bq1 = (C0172Bq1) obj;
        return Float.compare(this.c, c0172Bq1.c) == 0 && Float.compare(this.d, c0172Bq1.d) == 0 && Float.compare(this.e, c0172Bq1.e) == 0 && Float.compare(this.f, c0172Bq1.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.c);
        sb.append(", dy1=");
        sb.append(this.d);
        sb.append(", dx2=");
        sb.append(this.e);
        sb.append(", dy2=");
        return AbstractC4244g8.m(sb, this.f, ')');
    }
}
