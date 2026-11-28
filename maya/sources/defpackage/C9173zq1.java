package defpackage;

/* renamed from: zq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9173zq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;

    public C9173zq1(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9173zq1)) {
            return false;
        }
        C9173zq1 c9173zq1 = (C9173zq1) obj;
        return Float.compare(this.c, c9173zq1.c) == 0 && Float.compare(this.d, c9173zq1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return AbstractC4244g8.m(sb, this.d, ')');
    }
}
