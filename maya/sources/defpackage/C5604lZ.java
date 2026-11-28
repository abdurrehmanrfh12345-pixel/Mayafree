package defpackage;

/* renamed from: lZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5604lZ extends AbstractC6104nZ {
    public final String c;
    public final String d;

    public C5604lZ(String str, String str2) {
        super(false, "error");
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AbstractC5894mj.n(new StringBuilder("'"), this.c, "' me naya version likh nahi paayi (", AbstractC1564Pa2.p0(120, this.d), "). Purana document jaisa tha waisa hi hai, kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5604lZ)) {
            return false;
        }
        C5604lZ c5604lZ = (C5604lZ) obj;
        return TX2.b(this.c, c5604lZ.c) && TX2.b(this.d, c5604lZ.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WriteFailed(fileName=");
        sb.append(this.c);
        sb.append(", error=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
