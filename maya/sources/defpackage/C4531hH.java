package defpackage;

/* renamed from: hH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4531hH {
    public final String a;
    public final String b;
    public final SZ2 c;

    public C4531hH(String str, String str2, SZ2 sz2) {
        this.a = str;
        this.b = str2;
        this.c = sz2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4531hH)) {
            return false;
        }
        C4531hH c4531hH = (C4531hH) obj;
        return TX2.b(this.a, c4531hH.a) && TX2.b(this.b, c4531hH.b) && TX2.b(this.c, c4531hH.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Step(id=" + this.a + ", fen=" + this.b + ", task=" + this.c + ")";
    }
}
