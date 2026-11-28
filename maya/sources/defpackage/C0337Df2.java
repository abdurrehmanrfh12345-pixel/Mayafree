package defpackage;

/* renamed from: Df2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0337Df2 {
    public final float a;
    public final float b;
    public final boolean c;

    public C0337Df2(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0337Df2)) {
            return false;
        }
        C0337Df2 c0337Df2 = (C0337Df2) obj;
        return Float.compare(this.a, c0337Df2.a) == 0 && Float.compare(this.b, c0337Df2.b) == 0 && this.c == c0337Df2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenPoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", inside=");
        return YK1.c(sb, this.c, ")");
    }
}
