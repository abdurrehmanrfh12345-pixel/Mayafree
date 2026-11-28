package defpackage;

/* loaded from: classes.dex */
public final class TA extends VA {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final C0740Hc1 e;
    public final String f;
    public final C2752aB g;
    public final boolean h;

    public TA(String str, int i, String str2, String str3, C0740Hc1 c0740Hc1, String str4, C2752aB c2752aB, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c0740Hc1;
        this.f = str4;
        this.g = c2752aB;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TA)) {
            return false;
        }
        TA ta = (TA) obj;
        return TX2.b(this.a, ta.a) && this.b == ta.b && TX2.b(this.c, ta.c) && TX2.b(this.d, ta.d) && TX2.b(this.e, ta.e) && TX2.b(this.f, ta.f) && TX2.b(this.g, ta.g) && this.h == ta.h;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
        C0740Hc1 c0740Hc1 = this.e;
        return Boolean.hashCode(this.h) + ((this.g.hashCode() + AbstractC2628Zg2.i((i + (c0740Hc1 == null ? 0 : c0740Hc1.hashCode())) * 31, this.f, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(roomId=");
        sb.append(this.a);
        sb.append(", seq=");
        sb.append(this.b);
        sb.append(", moveJson=");
        sb.append(this.c);
        sb.append(", hash=");
        sb.append(this.d);
        sb.append(", end=");
        sb.append(this.e);
        sb.append(", turn=");
        sb.append(this.f);
        sb.append(", played=");
        sb.append(this.g);
        sb.append(", byMaya=");
        return YK1.c(sb, this.h, ")");
    }
}
