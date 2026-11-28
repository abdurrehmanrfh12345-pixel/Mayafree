package defpackage;

/* renamed from: xI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8535xI implements AI {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public C8535xI(int i, int i2, int i3, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8535xI)) {
            return false;
        }
        C8535xI c8535xI = (C8535xI) obj;
        return TX2.b(this.a, c8535xI.a) && this.b == c8535xI.b && this.c == c8535xI.c && this.d == c8535xI.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiveUp(path=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(AbstractC6454oy.m(this.b));
        sb.append(", parts=");
        sb.append(this.c);
        sb.append(", soFar=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
