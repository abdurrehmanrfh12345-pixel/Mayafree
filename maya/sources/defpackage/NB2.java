package defpackage;

/* loaded from: classes.dex */
public final class NB2 extends PB2 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final EnumC9206zy2 f;

    public NB2(String str, boolean z, boolean z2, boolean z3, String str2, EnumC9206zy2 enumC9206zy2, int i) {
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        z3 = (i & 8) != 0 ? false : z3;
        str2 = (i & 16) != 0 ? null : str2;
        enumC9206zy2 = (i & 32) != 0 ? null : enumC9206zy2;
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str2;
        this.f = enumC9206zy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NB2)) {
            return false;
        }
        NB2 nb2 = (NB2) obj;
        return TX2.b(this.a, nb2.a) && this.b == nb2.b && this.c == nb2.c && this.d == nb2.d && TX2.b(this.e, nb2.e) && this.f == nb2.f;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int hashCode = (h + (str == null ? 0 : str.hashCode())) * 31;
        EnumC9206zy2 enumC9206zy2 = this.f;
        return hashCode + (enumC9206zy2 != null ? enumC9206zy2.hashCode() : 0);
    }

    public final String toString() {
        return "Fail(message=" + this.a + ", needsInput=" + this.b + ", notFound=" + this.c + ", ambiguous=" + this.d + ", reason=" + this.e + ", kind=" + this.f + ")";
    }
}
