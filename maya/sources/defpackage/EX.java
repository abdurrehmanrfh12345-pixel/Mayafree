package defpackage;

/* loaded from: classes.dex */
public final class EX {
    public final EnumC6735q50 a;
    public final String b;
    public final int c;
    public final long d;

    public EX(EnumC6735q50 enumC6735q50, String str, int i, long j) {
        this.a = enumC6735q50;
        this.b = str;
        this.c = i;
        this.d = j;
    }

    public static EX a(EX ex, String str, long j, int i) {
        if ((i & 2) != 0) {
            str = ex.b;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            j = ex.d;
        }
        return new EX(ex.a, str2, ex.c, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EX)) {
            return false;
        }
        EX ex = (EX) obj;
        return this.a == ex.a && TX2.b(this.b, ex.b) && this.c == ex.c && this.d == ex.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        return "DeviceEvent(kind=" + this.a + ", detail=" + this.b + ", batteryPct=" + this.c + ", at=" + this.d + ")";
    }

    public /* synthetic */ EX(EnumC6735q50 enumC6735q50, String str, int i, int i2) {
        this(enumC6735q50, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? -1 : i, 0L);
    }
}
