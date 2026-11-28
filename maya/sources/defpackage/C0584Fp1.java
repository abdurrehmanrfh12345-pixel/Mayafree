package defpackage;

/* renamed from: Fp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0584Fp1 extends GQ2 {
    public final String c;
    public final String d;

    public C0584Fp1(String str, String str2) {
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0584Fp1)) {
            return false;
        }
        C0584Fp1 c0584Fp1 = (C0584Fp1) obj;
        return TX2.b(this.c, c0584Fp1.c) && TX2.b(this.d, c0584Fp1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refuse(why=");
        sb.append(this.c);
        sb.append(", code=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
