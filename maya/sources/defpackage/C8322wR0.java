package defpackage;

import java.util.List;

/* renamed from: wR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8322wR0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;
    public final long g;
    public final Long h;

    public C8322wR0(String str, String str2, String str3, String str4, List list, String str5, long j, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = str5;
        this.g = j;
        this.h = l;
    }

    public static C8322wR0 a(C8322wR0 c8322wR0, String str, List list, String str2, Long l, int i) {
        if ((i & 8) != 0) {
            str = c8322wR0.d;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            list = c8322wR0.e;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            str2 = c8322wR0.f;
        }
        String str4 = str2;
        if ((i & 128) != 0) {
            l = c8322wR0.h;
        }
        return new C8322wR0(c8322wR0.a, c8322wR0.b, c8322wR0.c, str3, list2, str4, c8322wR0.g, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8322wR0)) {
            return false;
        }
        C8322wR0 c8322wR0 = (C8322wR0) obj;
        return TX2.b(this.a, c8322wR0.a) && TX2.b(this.b, c8322wR0.b) && TX2.b(this.c, c8322wR0.c) && TX2.b(this.d, c8322wR0.d) && TX2.b(this.e, c8322wR0.e) && TX2.b(this.f, c8322wR0.f) && this.g == c8322wR0.g && TX2.b(this.h, c8322wR0.h);
    }

    public final int hashCode() {
        int b = YK1.b(this.g, AbstractC2628Zg2.i(AbstractC8232w42.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), this.f, 31), 31);
        Long l = this.h;
        return b + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "MarketingRun(id=" + this.a + ", kind=" + this.b + ", title=" + this.c + ", status=" + this.d + ", progress=" + this.e + ", report=" + this.f + ", startedAt=" + this.g + ", endedAt=" + this.h + ")";
    }
}
