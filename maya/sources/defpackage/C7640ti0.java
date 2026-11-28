package defpackage;

/* renamed from: ti0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7640ti0 {
    public final int a;
    public final long b;

    public C7640ti0(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7640ti0)) {
            return false;
        }
        C7640ti0 c7640ti0 = (C7640ti0) obj;
        return this.a == c7640ti0.a && this.b == c7640ti0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ending(left=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "TODAY" : "TOMORROW" : "TWO_DAYS");
        sb.append(", untilMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
