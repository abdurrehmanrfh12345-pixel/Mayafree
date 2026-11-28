package defpackage;

/* renamed from: ii1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4891ii1 extends AbstractC5892mi1 {
    public final String a;
    public final String b;

    public C4891ii1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4891ii1)) {
            return false;
        }
        C4891ii1 c4891ii1 = (C4891ii1) obj;
        return TX2.b(this.a, c4891ii1.a) && TX2.b(this.b, c4891ii1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AckAgain(savedAs=");
        sb.append(this.a);
        sb.append(", where=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
