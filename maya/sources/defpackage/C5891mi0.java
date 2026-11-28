package defpackage;

/* renamed from: mi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5891mi0 {
    public final int a;
    public final int b;
    public final long c;

    public /* synthetic */ C5891mi0() {
        this(0L, 0, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5891mi0)) {
            return false;
        }
        C5891mi0 c5891mi0 = (C5891mi0) obj;
        return this.a == c5891mi0.a && this.b == c5891mi0.b && this.c == c5891mi0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftDay(tasks=");
        sb.append(this.a);
        sb.append(", turns=");
        sb.append(this.b);
        sb.append(", talkMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }

    public C5891mi0(long j, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }
}
