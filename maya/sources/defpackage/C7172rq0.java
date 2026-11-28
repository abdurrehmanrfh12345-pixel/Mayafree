package defpackage;

/* renamed from: rq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7172rq0 implements InterfaceC8172vq0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    public C7172rq0(String str, int i, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7172rq0)) {
            return false;
        }
        C7172rq0 c7172rq0 = (C7172rq0) obj;
        return TX2.b(this.a, c7172rq0.a) && TX2.b(this.b, c7172rq0.b) && TX2.b(this.c, c7172rq0.c) && TX2.b(this.d, c7172rq0.d) && this.e == c7172rq0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(id=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", firmware=");
        sb.append(this.d);
        sb.append(", channels=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
