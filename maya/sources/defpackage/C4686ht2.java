package defpackage;

/* renamed from: ht2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4686ht2 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final int f;
    public final String g;
    public final int h;

    public C4686ht2(long j, String str, String str2, String str3, long j2, int i, String str4, int i2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = i;
        this.g = str4;
        this.h = i2;
    }

    public static C4686ht2 a(C4686ht2 c4686ht2, String str, int i, int i2) {
        long j = c4686ht2.a;
        String str2 = c4686ht2.b;
        String str3 = c4686ht2.c;
        if ((i2 & 8) != 0) {
            str = c4686ht2.d;
        }
        String str4 = str;
        long j2 = c4686ht2.e;
        int i3 = c4686ht2.f;
        String str5 = c4686ht2.g;
        if ((i2 & 128) != 0) {
            i = c4686ht2.h;
        }
        c4686ht2.getClass();
        return new C4686ht2(j, str2, str3, str4, j2, i3, str5, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4686ht2)) {
            return false;
        }
        C4686ht2 c4686ht2 = (C4686ht2) obj;
        return this.a == c4686ht2.a && TX2.b(this.b, c4686ht2.b) && TX2.b(this.c, c4686ht2.c) && TX2.b(this.d, c4686ht2.d) && this.e == c4686ht2.e && this.f == c4686ht2.f && TX2.b(this.g, c4686ht2.g) && this.h == c4686ht2.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + AbstractC2628Zg2.i(IB0.d(this.f, YK1.b(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Doc(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", mime=");
        sb.append(this.c);
        sb.append(", file=");
        sb.append(this.d);
        sb.append(", addedAt=");
        sb.append(this.e);
        sb.append(", chars=");
        sb.append(this.f);
        sb.append(", about=");
        sb.append(this.g);
        sb.append(", fields=");
        return AbstractC5894mj.m(sb, this.h, ")");
    }
}
