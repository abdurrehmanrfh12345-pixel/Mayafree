package defpackage;

/* renamed from: qq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6924qq1 extends AbstractC0588Fq1 {
    public final float c;
    public final float d;

    public C6924qq1(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6924qq1)) {
            return false;
        }
        C6924qq1 c6924qq1 = (C6924qq1) obj;
        return Float.compare(this.c, c6924qq1.c) == 0 && Float.compare(this.d, c6924qq1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return AbstractC4244g8.m(sb, this.d, ')');
    }
}
