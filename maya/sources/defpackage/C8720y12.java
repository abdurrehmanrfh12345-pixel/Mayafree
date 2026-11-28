package defpackage;

/* renamed from: y12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8720y12 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public C8720y12(int i, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
    }

    public static C8720y12 a(C8720y12 c8720y12, String str, String str2, boolean z, int i) {
        String str3 = c8720y12.a;
        int i2 = c8720y12.b;
        String str4 = c8720y12.c;
        if ((i & 8) != 0) {
            str = c8720y12.d;
        }
        String str5 = str;
        String str6 = c8720y12.e;
        if ((i & 32) != 0) {
            str2 = c8720y12.f;
        }
        String str7 = str2;
        if ((i & 64) != 0) {
            z = c8720y12.g;
        }
        c8720y12.getClass();
        return new C8720y12(i2, str3, str4, str5, str6, str7, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8720y12)) {
            return false;
        }
        C8720y12 c8720y12 = (C8720y12) obj;
        return TX2.b(this.a, c8720y12.a) && this.b == c8720y12.b && TX2.b(this.c, c8720y12.c) && TX2.b(this.d, c8720y12.d) && TX2.b(this.e, c8720y12.e) && TX2.b(this.f, c8720y12.f) && this.g == c8720y12.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartChannel(deviceId=");
        sb.append(this.a);
        sb.append(", ch=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", room=");
        sb.append(this.e);
        sb.append(", lastState=");
        sb.append(this.f);
        sb.append(", enabled=");
        return YK1.c(sb, this.g, ")");
    }

    public /* synthetic */ C8720y12(int i, int i2, String str, String str2, String str3) {
        this(i, str, str2, "", "", (i2 & 32) != 0 ? "off" : str3, false);
    }
}
