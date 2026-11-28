package defpackage;

/* renamed from: fO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4059fO1 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final String f;

    public C4059fO1(int i, int i2, int i3, long j, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = str2;
    }

    public final int a() {
        return Math.max(this.b, this.c);
    }

    public final long b() {
        return this.b * this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4059fO1)) {
            return false;
        }
        C4059fO1 c4059fO1 = (C4059fO1) obj;
        return TX2.b(this.a, c4059fO1.a) && this.b == c4059fO1.b && this.c == c4059fO1.c && this.d == c4059fO1.d && this.e == c4059fO1.e && TX2.b(this.f, c4059fO1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + YK1.b(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SceneVariant(key=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", fps=");
        sb.append(this.d);
        sb.append(", bytes=");
        sb.append(this.e);
        sb.append(", sha256=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
