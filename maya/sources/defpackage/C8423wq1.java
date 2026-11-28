package defpackage;

/* renamed from: wq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8423wq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public C8423wq1(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2, true, false);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8423wq1)) {
            return false;
        }
        C8423wq1 c8423wq1 = (C8423wq1) obj;
        return Float.compare(this.c, c8423wq1.c) == 0 && Float.compare(this.d, c8423wq1.d) == 0 && Float.compare(this.e, c8423wq1.e) == 0 && Float.compare(this.f, c8423wq1.f) == 0 && Float.compare(this.g, c8423wq1.g) == 0 && Float.compare(this.h, c8423wq1.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + AbstractC3830eU.g(this.g, AbstractC3830eU.g(this.f, AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.c);
        sb.append(", dy1=");
        sb.append(this.d);
        sb.append(", dx2=");
        sb.append(this.e);
        sb.append(", dy2=");
        sb.append(this.f);
        sb.append(", dx3=");
        sb.append(this.g);
        sb.append(", dy3=");
        return AbstractC4244g8.m(sb, this.h, ')');
    }
}
