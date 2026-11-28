package defpackage;

/* renamed from: dO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3557dO0 {
    public final C8060vO0 a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;

    public C3557dO0(C8060vO0 c8060vO0, int i, int i2, long j, int i3, long j2) {
        this.a = c8060vO0;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
        this.f = j2;
    }

    public static C3557dO0 a(C3557dO0 c3557dO0, C8060vO0 c8060vO0, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            c8060vO0 = c3557dO0.a;
        }
        C8060vO0 c8060vO02 = c8060vO0;
        int i4 = c3557dO0.b;
        long j = c3557dO0.d;
        if ((i3 & 16) != 0) {
            i2 = c3557dO0.e;
        }
        long j2 = c3557dO0.f;
        c3557dO0.getClass();
        return new C3557dO0(c8060vO02, i4, i, j, i2, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3557dO0)) {
            return false;
        }
        C3557dO0 c3557dO0 = (C3557dO0) obj;
        return TX2.b(this.a, c3557dO0.a) && this.b == c3557dO0.b && this.c == c3557dO0.c && this.d == c3557dO0.d && this.e == c3557dO0.e && this.f == c3557dO0.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + IB0.d(this.e, YK1.b(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoSaved(state=");
        sb.append(this.a);
        sb.append(", human=");
        sb.append(this.b);
        sb.append(", roll=");
        sb.append(this.c);
        sb.append(", seed=");
        sb.append(this.d);
        sb.append(", passes=");
        sb.append(this.e);
        sb.append(", startedAt=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }
}
