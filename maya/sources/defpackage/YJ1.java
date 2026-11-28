package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class YJ1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final String f;
    public final long g;
    public final Long h;

    public YJ1(String str, String str2, String str3, List list, List list2, String str4, long j, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = str4;
        this.g = j;
        this.h = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    public static YJ1 a(YJ1 yj1, String str, List list, ArrayList arrayList, String str2, Long l, int i) {
        return new YJ1(yj1.a, yj1.b, (i & 4) != 0 ? yj1.c : str, (i & 8) != 0 ? yj1.d : list, (i & 16) != 0 ? yj1.e : arrayList, (i & 32) != 0 ? yj1.f : str2, yj1.g, (i & 128) != 0 ? yj1.h : l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJ1)) {
            return false;
        }
        YJ1 yj1 = (YJ1) obj;
        return TX2.b(this.a, yj1.a) && TX2.b(this.b, yj1.b) && TX2.b(this.c, yj1.c) && TX2.b(this.d, yj1.d) && TX2.b(this.e, yj1.e) && TX2.b(this.f, yj1.f) && this.g == yj1.g && TX2.b(this.h, yj1.h);
    }

    public final int hashCode() {
        int b = YK1.b(this.g, AbstractC2628Zg2.i(AbstractC8232w42.d(this.e, AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), this.f, 31), 31);
        Long l = this.h;
        return b + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Research(id=" + this.a + ", topic=" + this.b + ", status=" + this.c + ", questions=" + this.d + ", findings=" + this.e + ", report=" + this.f + ", startedAt=" + this.g + ", endedAt=" + this.h + ")";
    }
}
