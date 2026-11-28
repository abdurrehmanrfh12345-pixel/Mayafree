package defpackage;

/* renamed from: ra0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7108ra0 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;

    public C7108ra0(long j, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final EnumC6109na0 a(C6859qa0 c6859qa0) {
        boolean A = C3841eW2.A(32, this.a);
        EnumC6109na0 enumC6109na0 = EnumC6109na0.a0;
        if (!A || !C3841eW2.A(64, this.d)) {
            return enumC6109na0;
        }
        long j = this.c;
        if (j <= 0) {
            return enumC6109na0;
        }
        if (c6859qa0 == null || j <= c6859qa0.a) {
            return null;
        }
        return EnumC6109na0.U;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7108ra0)) {
            return false;
        }
        C7108ra0 c7108ra0 = (C7108ra0) obj;
        return TX2.b(this.a, c7108ra0.a) && TX2.b(this.b, c7108ra0.b) && this.c == c7108ra0.c && TX2.b(this.d, c7108ra0.d) && TX2.b(this.e, c7108ra0.e) && TX2.b(this.f, c7108ra0.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileOffer(fileId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", sha256=");
        sb.append(this.d);
        sb.append(", mime=");
        sb.append(this.e);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
