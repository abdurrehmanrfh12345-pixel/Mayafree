package defpackage;

/* renamed from: uq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7923uq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;

    public C7923uq1(float f, float f2) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7923uq1)) {
            return false;
        }
        C7923uq1 c7923uq1 = (C7923uq1) obj;
        return Float.compare(this.c, c7923uq1.c) == 0 && Float.compare(this.d, c7923uq1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return AbstractC4244g8.m(sb, this.d, ')');
    }
}
