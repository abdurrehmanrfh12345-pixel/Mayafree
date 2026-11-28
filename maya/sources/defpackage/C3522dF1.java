package defpackage;

/* renamed from: dF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3522dF1 {
    public final String a;
    public final long b;
    public final String c;

    public C3522dF1(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3522dF1)) {
            return false;
        }
        C3522dF1 c3522dF1 = (C3522dF1) obj;
        return TX2.b(this.a, c3522dF1.a) && this.b == c3522dF1.b && TX2.b(this.c, c3522dF1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(text=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", kind=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
