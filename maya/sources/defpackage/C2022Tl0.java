package defpackage;

/* renamed from: Tl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2022Tl0 {
    public final String a;
    public final String b;
    public final long c;
    public final ZK d;
    public final String e;

    public C2022Tl0(String str, String str2, long j, ZK zk, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = zk;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2022Tl0)) {
            return false;
        }
        C2022Tl0 c2022Tl0 = (C2022Tl0) obj;
        return TX2.b(this.a, c2022Tl0.a) && TX2.b(this.b, c2022Tl0.b) && ZK.c(this.c, c2022Tl0.c) && TX2.b(this.d, c2022Tl0.d) && TX2.b(this.e, c2022Tl0.e);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        int i = ZK.i;
        int b = YK1.b(this.c, hashCode2, 31);
        ZK zk = this.d;
        return this.e.hashCode() + ((b + (zk != null ? Long.hashCode(zk.a) : 0)) * 31);
    }

    public final String toString() {
        String i = ZK.i(this.c);
        StringBuilder sb = new StringBuilder("GzVersusPlayer(name=");
        sb.append(this.a);
        sb.append(", publicId=");
        AbstractC3637di0.o(sb, this.b, ", avatarColor=", i, ", swatch=");
        sb.append(this.d);
        sb.append(", colourLine=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
