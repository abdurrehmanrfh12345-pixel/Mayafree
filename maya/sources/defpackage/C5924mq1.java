package defpackage;

/* renamed from: mq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5924mq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public C5924mq1(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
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
        if (!(obj instanceof C5924mq1)) {
            return false;
        }
        C5924mq1 c5924mq1 = (C5924mq1) obj;
        return Float.compare(this.c, c5924mq1.c) == 0 && Float.compare(this.d, c5924mq1.d) == 0 && Float.compare(this.e, c5924mq1.e) == 0 && this.f == c5924mq1.f && this.g == c5924mq1.g && Float.compare(this.h, c5924mq1.h) == 0 && Float.compare(this.i, c5924mq1.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + AbstractC3830eU.g(this.h, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.d);
        sb.append(", theta=");
        sb.append(this.e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f);
        sb.append(", isPositiveArc=");
        sb.append(this.g);
        sb.append(", arcStartX=");
        sb.append(this.h);
        sb.append(", arcStartY=");
        return AbstractC4244g8.m(sb, this.i, ')');
    }
}
