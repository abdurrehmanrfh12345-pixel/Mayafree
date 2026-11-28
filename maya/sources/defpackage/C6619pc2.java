package defpackage;

/* renamed from: pc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6619pc2 extends AbstractC1675Qc1 {
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;

    public C6619pc2(int i, String str, String str2, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6619pc2)) {
            return false;
        }
        C6619pc2 c6619pc2 = (C6619pc2) obj;
        return TX2.b(this.b, c6619pc2.b) && this.c == c6619pc2.c && this.d == c6619pc2.d && TX2.b(this.e, c6619pc2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.h(AbstractC3637di0.i(this.c, this.b.hashCode() * 31, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Send(text=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(AbstractC8232w42.p(this.c));
        sb.append(", owner=");
        sb.append(this.d);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
