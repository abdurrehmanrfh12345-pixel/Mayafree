package defpackage;

import java.util.List;

/* renamed from: ym2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8908ym2 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final int e;
    public final boolean f;
    public final boolean g;

    public C8908ym2(String str, String str2, List list, String str3, int i, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = i;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8908ym2)) {
            return false;
        }
        C8908ym2 c8908ym2 = (C8908ym2) obj;
        return TX2.b(this.a, c8908ym2.a) && TX2.b(this.b, c8908ym2.b) && TX2.b(this.c, c8908ym2.c) && TX2.b(this.d, c8908ym2.d) && this.e == c8908ym2.e && this.f == c8908ym2.f && this.g == c8908ym2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC2628Zg2.h(AbstractC3637di0.i(this.e, AbstractC2628Zg2.i(AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ToolMeta(name=");
        sb.append(this.a);
        sb.append(", category=");
        sb.append(this.b);
        sb.append(", keywords=");
        sb.append(this.c);
        sb.append(", summary=");
        sb.append(this.d);
        sb.append(", latencyClass=");
        int i = this.e;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "LONG" : "SLOW" : "FAST");
        sb.append(", pinned=");
        sb.append(this.f);
        sb.append(", sensitive=");
        return YK1.c(sb, this.g, ")");
    }
}
