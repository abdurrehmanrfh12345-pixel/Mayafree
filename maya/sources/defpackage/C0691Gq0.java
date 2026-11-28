package defpackage;

/* renamed from: Gq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0691Gq0 {
    public static final C0691Gq0 h = new C0691Gq0(90, 46, 0.17f, 420, 260, 60, true);
    public static final C0691Gq0 i = new C0691Gq0(60, 30, 0.2f, 180, 130, 34, false);
    public final int a;
    public final int b;
    public final float c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;

    public C0691Gq0(int i2, int i3, float f, int i4, int i5, int i6, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = f;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0691Gq0)) {
            return false;
        }
        C0691Gq0 c0691Gq0 = (C0691Gq0) obj;
        return this.a == c0691Gq0.a && this.b == c0691Gq0.b && Float.compare(this.c, c0691Gq0.c) == 0 && this.d == c0691Gq0.d && this.e == c0691Gq0.e && this.f == c0691Gq0.f && this.g == c0691Gq0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + IB0.d(this.f, IB0.d(this.e, IB0.d(this.d, AbstractC3830eU.g(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HudRedDetail(shell=");
        sb.append(this.a);
        sb.append(", inner=");
        sb.append(this.b);
        sb.append(", linkSq=");
        sb.append(this.c);
        sb.append(", sparks=");
        sb.append(this.d);
        sb.append(", glitter=");
        sb.append(this.e);
        sb.append(", stars=");
        sb.append(this.f);
        sb.append(", halo=");
        return YK1.c(sb, this.g, ")");
    }
}
