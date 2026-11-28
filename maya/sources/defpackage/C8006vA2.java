package defpackage;

/* renamed from: vA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8006vA2 {
    public final int a;
    public final int b;
    public final String c;
    public final int d;
    public final Integer e;

    public C8006vA2(int i, int i2, String str, int i3, Integer num) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
        this.e = num;
    }

    public static C8006vA2 a(C8006vA2 c8006vA2, int i, int i2, String str, int i3, Integer num, int i4) {
        if ((i4 & 1) != 0) {
            i = c8006vA2.a;
        }
        int i5 = i;
        if ((i4 & 2) != 0) {
            i2 = c8006vA2.b;
        }
        int i6 = i2;
        if ((i4 & 4) != 0) {
            str = c8006vA2.c;
        }
        String str2 = str;
        if ((i4 & 8) != 0) {
            i3 = c8006vA2.d;
        }
        int i7 = i3;
        if ((i4 & 16) != 0) {
            num = c8006vA2.e;
        }
        c8006vA2.getClass();
        return new C8006vA2(i5, i6, str2, i7, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8006vA2)) {
            return false;
        }
        C8006vA2 c8006vA2 = (C8006vA2) obj;
        return this.a == c8006vA2.a && this.b == c8006vA2.b && TX2.b(this.c, c8006vA2.c) && this.d == c8006vA2.d && TX2.b(this.e, c8006vA2.e);
    }

    public final int hashCode() {
        int d = IB0.d(this.d, AbstractC2628Zg2.i(IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), 31);
        Integer num = this.e;
        return d + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Ui(status=" + this.a + ", alerts=" + this.b + ", last=" + this.c + ", faces=" + this.d + ", problem=" + this.e + ")";
    }
}
