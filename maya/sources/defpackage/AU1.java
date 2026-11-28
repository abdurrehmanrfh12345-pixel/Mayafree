package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class AU1 {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;
    public final List e;
    public final String f;
    public final String g;
    public final TQ1 h;
    public final List i;
    public final String j;
    public final EnumC2336Wl2 k;
    public final int l;
    public final EnumC4949ix0 m;
    public final EnumC2204Ve2 n;
    public final int o;

    public AU1(String str, int i, int i2, Integer num, List list, String str2, String str3, TQ1 tq1, List list2, String str4, EnumC2336Wl2 enumC2336Wl2, int i3, EnumC4949ix0 enumC4949ix0, EnumC2204Ve2 enumC2204Ve2, int i4, int i5) {
        Integer num2 = (i5 & 8) != 0 ? null : num;
        List list3 = (i5 & 16) == 0 ? list : H30.N;
        String str5 = (i5 & 32) != 0 ? null : str2;
        String str6 = (i5 & 64) != 0 ? null : str3;
        String str7 = (i5 & 512) != 0 ? null : str4;
        EnumC2336Wl2 enumC2336Wl22 = (i5 & 1024) != 0 ? null : enumC2336Wl2;
        int i6 = (i5 & 2048) != 0 ? 1 : i3;
        EnumC4949ix0 enumC4949ix02 = (i5 & 4096) != 0 ? null : enumC4949ix0;
        EnumC2204Ve2 enumC2204Ve22 = (i5 & 8192) == 0 ? enumC2204Ve2 : null;
        int i7 = (i5 & 16384) != 0 ? 0 : i4;
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = num2;
        this.e = list3;
        this.f = str5;
        this.g = str6;
        this.h = tq1;
        this.i = list2;
        this.j = str7;
        this.k = enumC2336Wl22;
        this.l = i6;
        this.m = enumC4949ix02;
        this.n = enumC2204Ve22;
        this.o = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AU1)) {
            return false;
        }
        AU1 au1 = (AU1) obj;
        return TX2.b(this.a, au1.a) && this.b == au1.b && this.c == au1.c && TX2.b(this.d, au1.d) && TX2.b(this.e, au1.e) && TX2.b(this.f, au1.f) && TX2.b(this.g, au1.g) && this.h == au1.h && TX2.b(this.i, au1.i) && TX2.b(this.j, au1.j) && this.k == au1.k && this.l == au1.l && this.m == au1.m && this.n == au1.n && this.o == au1.o;
    }

    public final int hashCode() {
        int d = IB0.d(this.c, AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        int d2 = AbstractC8232w42.d(this.e, (d + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str = this.f;
        int hashCode = (d2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int d3 = AbstractC8232w42.d(this.i, (this.h.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31);
        String str3 = this.j;
        int hashCode2 = (d3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        EnumC2336Wl2 enumC2336Wl2 = this.k;
        int i = AbstractC3637di0.i(this.l, (hashCode2 + (enumC2336Wl2 == null ? 0 : enumC2336Wl2.hashCode())) * 31, 31);
        EnumC4949ix0 enumC4949ix0 = this.m;
        int hashCode3 = (i + (enumC4949ix0 == null ? 0 : enumC4949ix0.hashCode())) * 31;
        EnumC2204Ve2 enumC2204Ve2 = this.n;
        int hashCode4 = (hashCode3 + (enumC2204Ve2 == null ? 0 : enumC2204Ve2.hashCode())) * 31;
        int i2 = this.o;
        return hashCode4 + (i2 != 0 ? AbstractC8195vw.C(i2) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SettingsEntry(key=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "SYSTEM" : "ACTION" : "SETTING" : "PAGE");
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", summary=");
        sb.append(this.d);
        sb.append(", also=");
        sb.append(this.e);
        sb.append(", page=");
        sb.append(this.f);
        sb.append(", route=");
        sb.append(this.g);
        sb.append(", icon=");
        sb.append(this.h);
        sb.append(", keywords=");
        sb.append(this.i);
        sb.append(", policy=");
        sb.append(this.j);
        sb.append(", paid=");
        sb.append(this.k);
        sb.append(", hidden=");
        int i2 = this.l;
        sb.append(i2 != 1 ? i2 != 2 ? "null" : "AWARENESS" : "NEVER");
        sb.append(", toggle=");
        sb.append(this.m);
        sb.append(", system=");
        sb.append(this.n);
        sb.append(", action=");
        sb.append(this.o != 1 ? "null" : "BROWSER");
        sb.append(")");
        return sb.toString();
    }
}
