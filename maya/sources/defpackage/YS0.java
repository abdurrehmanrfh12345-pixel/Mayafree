package defpackage;

/* loaded from: classes.dex */
public final class YS0 extends AbstractC2825aT0 {
    public final String a;
    public final long b;
    public final Integer c;
    public final Integer d;
    public final boolean e;
    public final int f;

    public YS0(String str, long j, Integer num, Integer num2, boolean z, int i) {
        this.a = str;
        this.b = j;
        this.c = num;
        this.d = num2;
        this.e = z;
        this.f = i;
    }

    public static YS0 b(YS0 ys0, Integer num, Integer num2, boolean z, int i) {
        String str = ys0.a;
        long j = ys0.b;
        if ((i & 4) != 0) {
            num = ys0.c;
        }
        Integer num3 = num;
        if ((i & 8) != 0) {
            num2 = ys0.d;
        }
        Integer num4 = num2;
        if ((i & 16) != 0) {
            z = ys0.e;
        }
        int i2 = ys0.f;
        ys0.getClass();
        return new YS0(str, j, num3, num4, z, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YS0)) {
            return false;
        }
        YS0 ys0 = (YS0) obj;
        return TX2.b(this.a, ys0.a) && this.b == ys0.b && TX2.b(this.c, ys0.c) && TX2.b(this.d, ys0.d) && this.e == ys0.e && this.f == ys0.f;
    }

    public final int hashCode() {
        int b = YK1.b(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        int hashCode = (b + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return Integer.hashCode(this.f) + AbstractC2628Zg2.h((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Searching(game=");
        sb.append(this.a);
        sb.append(", sinceMs=");
        sb.append(this.b);
        sb.append(", waiting=");
        sb.append(this.c);
        sb.append(", online=");
        sb.append(this.d);
        sb.append(", paused=");
        sb.append(this.e);
        sb.append(", size=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
