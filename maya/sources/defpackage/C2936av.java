package defpackage;

/* renamed from: av, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2936av extends AbstractC3437cv {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;

    public C2936av(Object obj, String str, String str2, String str3) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2936av)) {
            return false;
        }
        C2936av c2936av = (C2936av) obj;
        return TX2.b(this.a, c2936av.a) && TX2.b(this.b, c2936av.b) && TX2.b(this.c, c2936av.c) && TX2.b(this.d, c2936av.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendInvite(to=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", callId=");
        sb.append(this.c);
        sb.append(", mode=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
