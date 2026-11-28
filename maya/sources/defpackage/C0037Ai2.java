package defpackage;

/* renamed from: Ai2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0037Ai2 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C0037Ai2(int i, int i2, String str, int i3, int i4, int i5) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0037Ai2)) {
            return false;
        }
        C0037Ai2 c0037Ai2 = (C0037Ai2) obj;
        return TX2.b(this.a, c0037Ai2.a) && this.b == c0037Ai2.b && this.c == c0037Ai2.c && this.d == c0037Ai2.d && this.e == c0037Ai2.e && this.f == c0037Ai2.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Page(text=");
        sb.append(this.a);
        sb.append(", index=");
        sb.append(this.b);
        sb.append(", total=");
        sb.append(this.c);
        sb.append(", fromLine=");
        sb.append(this.d);
        sb.append(", toLine=");
        sb.append(this.e);
        sb.append(", totalLines=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
