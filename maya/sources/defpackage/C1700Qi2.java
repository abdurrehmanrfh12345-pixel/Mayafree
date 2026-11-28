package defpackage;

/* renamed from: Qi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1700Qi2 extends AbstractC2220Vi2 {
    public final int a;
    public final String b;

    public C1700Qi2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1700Qi2)) {
            return false;
        }
        C1700Qi2 c1700Qi2 = (C1700Qi2) obj;
        return this.a == c1700Qi2.a && TX2.b(this.b, c1700Qi2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(err=");
        sb.append(this.a);
        sb.append(", errmsg=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
