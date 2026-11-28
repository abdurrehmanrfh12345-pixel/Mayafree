package defpackage;

/* renamed from: Me2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1268Me2 {
    public final String a;
    public final int b;
    public final int c;

    public C1268Me2(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1268Me2)) {
            return false;
        }
        C1268Me2 c1268Me2 = (C1268Me2) obj;
        return TX2.b(this.a, c1268Me2.a) && this.b == c1268Me2.b && this.c == c1268Me2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.a);
        sb.append(", generation=");
        sb.append(this.b);
        sb.append(", systemId=");
        return AbstractC5894mj.l(sb, this.c, ')');
    }
}
