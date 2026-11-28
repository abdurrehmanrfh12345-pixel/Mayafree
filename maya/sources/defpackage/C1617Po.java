package defpackage;

/* renamed from: Po, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1617Po {
    public final int a;
    public final int b;
    public final String c;

    public C1617Po(int i, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean a() {
        int i = this.b;
        return i == 1 || i == 2 || i == 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1617Po)) {
            return false;
        }
        C1617Po c1617Po = (C1617Po) obj;
        return this.a == c1617Po.a && this.b == c1617Po.b && TX2.b(this.c, c1617Po.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3637di0.i(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reading(pct=");
        sb.append(this.a);
        sb.append(", charge=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "UNKNOWN" : "UNPLUGGED" : "PLUGGED_NOT_CHARGING" : "FULL" : "CHARGING");
        sb.append(", source=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
