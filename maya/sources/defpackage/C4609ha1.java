package defpackage;

/* renamed from: ha1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4609ha1 {
    public final int a;
    public final String b;
    public final String c;

    public C4609ha1(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4609ha1)) {
            return false;
        }
        C4609ha1 c4609ha1 = (C4609ha1) obj;
        return this.a == c4609ha1.a && TX2.b(this.b, c4609ha1.b) && TX2.b(this.c, c4609ha1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Miss(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "HER_NAME" : "HER_VOICE" : "INSTALL");
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", nudge=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
