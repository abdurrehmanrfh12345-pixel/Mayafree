package defpackage;

/* renamed from: w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8233w5 {
    public final int a;
    public final String b;
    public final int c;

    public /* synthetic */ C8233w5(int i, String str) {
        this(i, str, 1);
    }

    public static C8233w5 a(C8233w5 c8233w5, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = c8233w5.a;
        }
        String str = c8233w5.b;
        if ((i3 & 4) != 0) {
            i2 = c8233w5.c;
        }
        c8233w5.getClass();
        return new C8233w5(i, str, i2);
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8233w5)) {
            return false;
        }
        C8233w5 c8233w5 = (C8233w5) obj;
        return this.a == c8233w5.a && TX2.b(this.b, c8233w5.b) && this.c == c8233w5.c;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.c) + AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AgentStep(id=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", status=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FAILED" : "DONE" : "RUNNING" : "PENDING");
        sb.append(")");
        return sb.toString();
    }

    public C8233w5(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }
}
