package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class MY {
    public final String a;
    public final List b;
    public final int c;
    public final long d;

    public MY(int i, long j, String str, List list) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = j;
    }

    public static MY a(MY my, List list, int i, long j, int i2) {
        if ((i2 & 2) != 0) {
            list = my.b;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            j = my.d;
        }
        return new MY(i, j, my.a, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY)) {
            return false;
        }
        MY my = (MY) obj;
        return TX2.b(this.a, my.a) && TX2.b(this.b, my.b) && this.c == my.c && this.d == my.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + IB0.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "DmThread(peer=" + this.a + ", messages=" + this.b + ", unread=" + this.c + ", lastReadSeq=" + this.d + ")";
    }

    public /* synthetic */ MY(String str) {
        this(0, 0L, str, H30.N);
    }
}
