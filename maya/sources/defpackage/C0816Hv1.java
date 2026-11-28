package defpackage;

/* renamed from: Hv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0816Hv1 {
    public final String a;
    public final String b;
    public final long c;

    public C0816Hv1(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0816Hv1)) {
            return false;
        }
        C0816Hv1 c0816Hv1 = (C0816Hv1) obj;
        return TX2.b(this.a, c0816Hv1.a) && TX2.b(this.b, c0816Hv1.b) && this.c == c0816Hv1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlainFile(role=");
        sb.append(this.a);
        sb.append(", file=");
        sb.append(this.b);
        sb.append(", size=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
