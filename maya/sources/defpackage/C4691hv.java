package defpackage;

/* renamed from: hv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4691hv extends AbstractC3599dY2 {
    public final Object a;
    public final String b;
    public final String c;
    public final C6192nv d;

    public C4691hv(Object obj, String str, String str2, C6192nv c6192nv) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = c6192nv;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4691hv)) {
            return false;
        }
        C4691hv c4691hv = (C4691hv) obj;
        return TX2.b(this.a, c4691hv.a) && TX2.b(this.b, c4691hv.b) && TX2.b(this.c, c4691hv.c) && TX2.b(this.d, c4691hv.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "InviteIn(from=" + this.a + ", callId=" + this.b + ", mode=" + this.c + ", peer=" + this.d + ")";
    }
}
