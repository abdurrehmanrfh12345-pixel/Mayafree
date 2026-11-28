package defpackage;

/* renamed from: nY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6100nY {
    public final C7164ro0 a;
    public final String b;
    public final int c;
    public final boolean d;

    public C6100nY(C7164ro0 c7164ro0, String str, int i, boolean z) {
        this.a = c7164ro0;
        this.b = str;
        this.c = i;
        this.d = z;
    }

    public static C6100nY a(C6100nY c6100nY, boolean z) {
        return new C6100nY(c6100nY.a, c6100nY.b, c6100nY.c, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6100nY)) {
            return false;
        }
        C6100nY c6100nY = (C6100nY) obj;
        return TX2.b(this.a, c6100nY.a) && TX2.b(this.b, c6100nY.b) && this.c == c6100nY.c && this.d == c6100nY.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        return "DiscoveredDevice(info=" + this.a + ", ip=" + this.b + ", port=" + this.c + ", saved=" + this.d + ")";
    }
}
