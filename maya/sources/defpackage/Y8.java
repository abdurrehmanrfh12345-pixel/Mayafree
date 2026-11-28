package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Y8 {
    public final String a;
    public final EnumC2995b9 b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final String h;
    public final long i;
    public final Long j;

    public Y8(String str, EnumC2995b9 enumC2995b9, String str2, String str3, String str4, List list, List list2, String str5, long j, Long l) {
        this.a = str;
        this.b = enumC2995b9;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = list2;
        this.h = str5;
        this.i = j;
        this.j = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    public static Y8 a(Y8 y8, String str, ArrayList arrayList, ArrayList arrayList2, String str2, Long l, int i) {
        return new Y8(y8.a, y8.b, y8.c, y8.d, (i & 16) != 0 ? y8.e : str, (i & 32) != 0 ? y8.f : arrayList, (i & 64) != 0 ? y8.g : arrayList2, (i & 128) != 0 ? y8.h : str2, y8.i, (i & 512) != 0 ? y8.j : l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y8)) {
            return false;
        }
        Y8 y8 = (Y8) obj;
        return TX2.b(this.a, y8.a) && this.b == y8.b && TX2.b(this.c, y8.c) && TX2.b(this.d, y8.d) && TX2.b(this.e, y8.e) && TX2.b(this.f, y8.f) && TX2.b(this.g, y8.g) && TX2.b(this.h, y8.h) && this.i == y8.i && TX2.b(this.j, y8.j);
    }

    public final int hashCode() {
        int b = YK1.b(this.i, AbstractC2628Zg2.i(AbstractC8232w42.d(this.g, AbstractC8232w42.d(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31), this.e, 31), 31), 31), this.h, 31), 31);
        Long l = this.j;
        return b + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Analysis(id=" + this.a + ", kind=" + this.b + ", symbol=" + this.c + ", title=" + this.d + ", status=" + this.e + ", angles=" + this.f + ", findings=" + this.g + ", report=" + this.h + ", startedAt=" + this.i + ", endedAt=" + this.j + ")";
    }
}
