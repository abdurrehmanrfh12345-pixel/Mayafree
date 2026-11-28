package defpackage;

/* renamed from: jv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5191jv extends AbstractC3599dY2 {
    public final String a;
    public final String b;

    public C5191jv(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5191jv)) {
            return false;
        }
        C5191jv c5191jv = (C5191jv) obj;
        return TX2.b(this.a, c5191jv.a) && TX2.b(this.b, c5191jv.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Start(mode=");
        sb.append(this.a);
        sb.append(", platform=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
