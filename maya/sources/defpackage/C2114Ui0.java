package defpackage;

/* renamed from: Ui0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2114Ui0 extends JS2 {
    public final String b;
    public final String c;
    public final C1386Ni0 d;

    public C2114Ui0(String str, String str2, C1386Ni0 c1386Ni0) {
        this.b = str;
        this.c = str2;
        this.d = c1386Ni0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2114Ui0)) {
            return false;
        }
        C2114Ui0 c2114Ui0 = (C2114Ui0) obj;
        return TX2.b(this.b, c2114Ui0.b) && TX2.b(this.c, c2114Ui0.c) && TX2.b(this.d, c2114Ui0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(this.b.hashCode() * 31, this.c, 31);
    }

    public final String toString() {
        return "Behind(localSha=" + this.b + ", remoteSha=" + this.c + ", changes=" + this.d + ")";
    }
}
