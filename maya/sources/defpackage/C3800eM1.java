package defpackage;

/* renamed from: eM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3800eM1 {
    public final String a;
    public final int b;
    public final boolean c;

    public C3800eM1(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3800eM1)) {
            return false;
        }
        C3800eM1 c3800eM1 = (C3800eM1) obj;
        return TX2.b(this.a, c3800eM1.a) && this.b == c3800eM1.b && this.c == c3800eM1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Told(text=");
        sb.append(this.a);
        sb.append(", moves=");
        sb.append(this.b);
        sb.append(", note=");
        return YK1.c(sb, this.c, ")");
    }
}
