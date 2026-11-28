package defpackage;

/* loaded from: classes.dex */
public final class KI1 {
    public final long a;
    public final String b;
    public final long c;
    public final boolean d;
    public final long e;

    public KI1(long j, long j2, long j3, String str, boolean z) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = z;
        this.e = j3;
    }

    public static KI1 a(KI1 ki1, long j, long j2, boolean z, int i) {
        if ((i & 1) != 0) {
            j = ki1.a;
        }
        long j3 = j;
        String str = ki1.b;
        if ((i & 4) != 0) {
            j2 = ki1.c;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            z = ki1.d;
        }
        long j5 = ki1.e;
        ki1.getClass();
        return new KI1(j3, j4, j5, str, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KI1)) {
            return false;
        }
        KI1 ki1 = (KI1) obj;
        return this.a == ki1.a && TX2.b(this.b, ki1.b) && this.c == ki1.c && this.d == ki1.d && this.e == ki1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC2628Zg2.h(YK1.b(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reminder(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", dueAt=");
        sb.append(this.c);
        sb.append(", done=");
        sb.append(this.d);
        sb.append(", repeatMinutes=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
