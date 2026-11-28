package defpackage;

/* renamed from: Tp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2039Tp1 {
    public final InterfaceC2143Up1 a;
    public final int b;
    public final int c;

    public C2039Tp1(C0422Eb c0422Eb, int i, int i2) {
        this.a = c0422Eb;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2039Tp1)) {
            return false;
        }
        C2039Tp1 c2039Tp1 = (C2039Tp1) obj;
        return TX2.b(this.a, c2039Tp1.a) && this.b == c2039Tp1.b && this.c == c2039Tp1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        return AbstractC5894mj.l(sb, this.c, ')');
    }
}
