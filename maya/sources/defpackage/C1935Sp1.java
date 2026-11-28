package defpackage;

/* renamed from: Sp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1935Sp1 {
    public final C0006Ab a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public C1935Sp1(C0006Ab c0006Ab, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = c0006Ab;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final long a(long j, boolean z) {
        if (z) {
            int i = C4904il2.c;
            long j2 = C4904il2.b;
            if (C4904il2.a(j, j2)) {
                return j2;
            }
        }
        int i2 = C4904il2.c;
        int i3 = (int) (j >> 32);
        int i4 = this.b;
        return JO2.a(i3 + i4, ((int) (j & 4294967295L)) + i4);
    }

    public final int b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return BU2.l(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1935Sp1)) {
            return false;
        }
        C1935Sp1 c1935Sp1 = (C1935Sp1) obj;
        return TX2.b(this.a, c1935Sp1.a) && this.b == c1935Sp1.b && this.c == c1935Sp1.c && this.d == c1935Sp1.d && this.e == c1935Sp1.e && Float.compare(this.f, c1935Sp1.f) == 0 && Float.compare(this.g, c1935Sp1.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + AbstractC3830eU.g(this.f, IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        sb.append(this.c);
        sb.append(", startLineIndex=");
        sb.append(this.d);
        sb.append(", endLineIndex=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        return AbstractC4244g8.m(sb, this.g, ')');
    }
}
