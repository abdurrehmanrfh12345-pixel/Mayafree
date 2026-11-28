package defpackage;

/* renamed from: rq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7173rq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;

    public C7173rq1(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7173rq1)) {
            return false;
        }
        C7173rq1 c7173rq1 = (C7173rq1) obj;
        return Float.compare(this.c, c7173rq1.c) == 0 && Float.compare(this.d, c7173rq1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return AbstractC4244g8.m(sb, this.d, ')');
    }
}
