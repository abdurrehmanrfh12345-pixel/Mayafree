package defpackage;

/* loaded from: classes.dex */
public final class FS1 {
    public final int a;
    public final String b;
    public final String c;
    public final long d;

    public FS1(int i, long j, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FS1)) {
            return false;
        }
        FS1 fs1 = (FS1) obj;
        return this.a == fs1.a && TX2.b(this.b, fs1.b) && TX2.b(this.c, fs1.c) && this.d == fs1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ended(outcome=");
        sb.append(YK1.j(this.a));
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", why=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
