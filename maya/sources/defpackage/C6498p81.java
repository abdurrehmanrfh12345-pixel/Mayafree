package defpackage;

/* renamed from: p81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6498p81 {
    public final String a;
    public final int b;
    public final boolean c;
    public final EnumC3772eF1 d;
    public final long e;
    public final boolean f;
    public final String g;

    public C6498p81(String str, int i, boolean z, EnumC3772eF1 enumC3772eF1, long j, boolean z2, String str2) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = enumC3772eF1;
        this.e = j;
        this.f = z2;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6498p81)) {
            return false;
        }
        C6498p81 c6498p81 = (C6498p81) obj;
        return TX2.b(this.a, c6498p81.a) && this.b == c6498p81.b && this.c == c6498p81.c && this.d == c6498p81.d && this.e == c6498p81.e && this.f == c6498p81.f && TX2.b(this.g, c6498p81.g);
    }

    public final int hashCode() {
        String str = this.a;
        return this.g.hashCode() + AbstractC2628Zg2.h(YK1.b(this.e, (this.d.hashCode() + AbstractC2628Zg2.h(IB0.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c)) * 31, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Recall(note=");
        sb.append(this.a);
        sb.append(", hits=");
        sb.append(this.b);
        sb.append(", found=");
        sb.append(this.c);
        sb.append(", task=");
        sb.append(this.d);
        sb.append(", ms=");
        sb.append(this.e);
        sb.append(", late=");
        sb.append(this.f);
        sb.append(", mode=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
