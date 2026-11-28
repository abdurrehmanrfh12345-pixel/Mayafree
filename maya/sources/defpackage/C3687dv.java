package defpackage;

/* renamed from: dv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3687dv extends AbstractC3599dY2 {
    public final Object a;
    public final String b;
    public final String c;
    public final C6192nv d;

    public C3687dv(Object obj, String str, String str2, C6192nv c6192nv) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = c6192nv;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3687dv)) {
            return false;
        }
        C3687dv c3687dv = (C3687dv) obj;
        return TX2.b(this.a, c3687dv.a) && TX2.b(this.b, c3687dv.b) && TX2.b(this.c, c3687dv.c) && TX2.b(this.d, c3687dv.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "AcceptIn(from=" + this.a + ", callId=" + this.b + ", mode=" + this.c + ", peer=" + this.d + ")";
    }
}
