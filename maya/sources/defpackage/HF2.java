package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class HF2 extends DU2 {
    public final String a;
    public final List b;
    public final String c;
    public final long d;

    public HF2(String str, List list, String str2, long j) {
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HF2)) {
            return false;
        }
        HF2 hf2 = (HF2) obj;
        return TX2.b(this.a, hf2.a) && TX2.b(this.b, hf2.b) && TX2.b(this.c, hf2.c) && this.d == hf2.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Add(text=");
        sb.append(this.a);
        sb.append(", supersedes=");
        sb.append(this.b);
        sb.append(", attr=");
        sb.append(this.c);
        sb.append(", eventAt=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
