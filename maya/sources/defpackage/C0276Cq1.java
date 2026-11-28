package defpackage;

/* renamed from: Cq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0276Cq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;

    public C0276Cq1(float f, float f2) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0276Cq1)) {
            return false;
        }
        C0276Cq1 c0276Cq1 = (C0276Cq1) obj;
        return Float.compare(this.c, c0276Cq1.c) == 0 && Float.compare(this.d, c0276Cq1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return AbstractC4244g8.m(sb, this.d, ')');
    }
}
