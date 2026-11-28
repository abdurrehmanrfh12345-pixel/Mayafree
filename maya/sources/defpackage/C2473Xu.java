package defpackage;

/* renamed from: Xu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2473Xu extends AbstractC3437cv {
    public final Object a;
    public final String b;
    public final String c;

    public C2473Xu(Object obj, String str, String str2) {
        this.a = obj;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2473Xu)) {
            return false;
        }
        C2473Xu c2473Xu = (C2473Xu) obj;
        return TX2.b(this.a, c2473Xu.a) && TX2.b(this.b, c2473Xu.b) && TX2.b(this.c, c2473Xu.c);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.c.hashCode() + AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendAccept(to=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", mode=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
