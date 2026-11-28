package defpackage;

/* renamed from: vq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8173vq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public C8173vq1(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8173vq1)) {
            return false;
        }
        C8173vq1 c8173vq1 = (C8173vq1) obj;
        return Float.compare(this.c, c8173vq1.c) == 0 && Float.compare(this.d, c8173vq1.d) == 0 && Float.compare(this.e, c8173vq1.e) == 0 && this.f == c8173vq1.f && this.g == c8173vq1.g && Float.compare(this.h, c8173vq1.h) == 0 && Float.compare(this.i, c8173vq1.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + AbstractC3830eU.g(this.h, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.d);
        sb.append(", theta=");
        sb.append(this.e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f);
        sb.append(", isPositiveArc=");
        sb.append(this.g);
        sb.append(", arcStartDx=");
        sb.append(this.h);
        sb.append(", arcStartDy=");
        return AbstractC4244g8.m(sb, this.i, ')');
    }
}
