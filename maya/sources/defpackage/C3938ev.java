package defpackage;

/* renamed from: ev, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3938ev extends AbstractC3599dY2 {
    public final Object a;
    public final String b;
    public final String c;

    public C3938ev(Object obj, String str, String str2) {
        this.a = obj;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3938ev)) {
            return false;
        }
        C3938ev c3938ev = (C3938ev) obj;
        return TX2.b(this.a, c3938ev.a) && TX2.b(this.b, c3938ev.b) && TX2.b(this.c, c3938ev.c);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.c.hashCode() + AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EndIn(from=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
