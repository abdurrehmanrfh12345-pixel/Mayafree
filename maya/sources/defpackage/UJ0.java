package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class UJ0 {
    public final long a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Long h;
    public final long i;
    public final List j;
    public final List k;
    public final int l;

    public UJ0(long j, String str, String str2, List list, String str3, String str4, Integer num, Long l, long j2, List list2, List list3, int i) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = str3;
        this.f = str4;
        this.g = num;
        this.h = l;
        this.i = j2;
        this.j = list2;
        this.k = list3;
        this.l = i;
    }

    public static UJ0 a(UJ0 uj0, long j, List list, int i, int i2) {
        long j2 = (i2 & 1) != 0 ? uj0.a : j;
        String str = uj0.b;
        String str2 = uj0.c;
        List list2 = uj0.d;
        String str3 = uj0.e;
        String str4 = uj0.f;
        Integer num = uj0.g;
        Long l = uj0.h;
        long j3 = uj0.i;
        List list3 = (i2 & 512) != 0 ? uj0.j : list;
        List list4 = uj0.k;
        int i3 = (i2 & 2048) != 0 ? uj0.l : i;
        uj0.getClass();
        return new UJ0(j2, str, str2, list2, str3, str4, num, l, j3, list3, list4, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UJ0)) {
            return false;
        }
        UJ0 uj0 = (UJ0) obj;
        return this.a == uj0.a && TX2.b(this.b, uj0.b) && TX2.b(this.c, uj0.c) && TX2.b(this.d, uj0.d) && TX2.b(this.e, uj0.e) && TX2.b(this.f, uj0.f) && TX2.b(this.g, uj0.g) && TX2.b(this.h, uj0.h) && this.i == uj0.i && TX2.b(this.j, uj0.j) && TX2.b(this.k, uj0.k) && this.l == uj0.l;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), this.e, 31), this.f, 31);
        Integer num = this.g;
        int hashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.h;
        return Integer.hashCode(this.l) + AbstractC8232w42.d(this.k, AbstractC8232w42.d(this.j, YK1.b(this.i, (hashCode + (l != null ? l.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Record(id=");
        sb.append(this.a);
        sb.append(", place=");
        sb.append(this.b);
        sb.append(", prompt=");
        sb.append(this.c);
        sb.append(", command=");
        sb.append(this.d);
        sb.append(", kind=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(", exitCode=");
        sb.append(this.g);
        sb.append(", tookMs=");
        sb.append(this.h);
        sb.append(", wallStart=");
        sb.append(this.i);
        sb.append(", lines=");
        sb.append(this.j);
        sb.append(", files=");
        sb.append(this.k);
        sb.append(", cut=");
        return AbstractC5894mj.m(sb, this.l, ")");
    }
}
