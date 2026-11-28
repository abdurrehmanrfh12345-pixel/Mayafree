package defpackage;

/* renamed from: Ut2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2160Ut2 implements InterfaceC2368Wt2 {
    public final String a;
    public final int b;
    public final String c;

    public C2160Ut2(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2160Ut2)) {
            return false;
        }
        C2160Ut2 c2160Ut2 = (C2160Ut2) obj;
        return TX2.b(this.a, c2160Ut2.a) && this.b == c2160Ut2.b && TX2.b(this.c, c2160Ut2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Live(url=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", inspector=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
