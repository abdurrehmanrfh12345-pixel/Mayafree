package defpackage;

/* renamed from: ij1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4895ij1 extends MO2 {
    public final int h;
    public final String i;

    public C4895ij1(int i, String str) {
        this.h = i;
        this.i = str;
    }

    @Override // defpackage.MO2
    public final String b() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4895ij1)) {
            return false;
        }
        C4895ij1 c4895ij1 = (C4895ij1) obj;
        return this.h == c4895ij1.h && TX2.b(this.i, c4895ij1.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + (AbstractC8195vw.C(this.h) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.h;
        sb.append(i != 1 ? i != 2 ? "null" : "UNSURE" : "NO_NAME");
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.i, ")");
    }
}
