package defpackage;

/* renamed from: wI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8287wI1 extends AI1 {
    public final String a;
    public final int b;
    public final int c;

    public C8287wI1(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8287wI1)) {
            return false;
        }
        C8287wI1 c8287wI1 = (C8287wI1) obj;
        return TX2.b(this.a, c8287wI1.a) && this.b == c8287wI1.b && this.c == c8287wI1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        sb.append(this.a);
        sb.append(", premiumLeft=");
        sb.append(this.b);
        sb.append(", premiumWeekLimit=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
