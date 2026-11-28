package defpackage;

/* renamed from: cI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3281cI {
    public final boolean a;
    public final String b;
    public final String c;

    public C3281cI(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3281cI)) {
            return false;
        }
        C3281cI c3281cI = (C3281cI) obj;
        return this.a == c3281cI.a && TX2.b(this.b, c3281cI.b) && TX2.b(this.c, c3281cI.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(mayFinish=");
        sb.append(this.a);
        sb.append(", pushBack=");
        sb.append(this.b);
        sb.append(", caveat=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
