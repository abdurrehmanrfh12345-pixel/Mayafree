package defpackage;

/* renamed from: gv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4440gv extends AbstractC3599dY2 {
    public final Object a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public C4440gv(Object obj, String str, boolean z, boolean z2) {
        this.a = obj;
        this.b = str;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4440gv)) {
            return false;
        }
        C4440gv c4440gv = (C4440gv) obj;
        return TX2.b(this.a, c4440gv.a) && TX2.b(this.b, c4440gv.b) && this.c == c4440gv.c && this.d == c4440gv.d;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        return "HeartbeatIn(from=" + this.a + ", callId=" + this.b + ", muted=" + this.c + ", sameRoom=" + this.d + ")";
    }
}
