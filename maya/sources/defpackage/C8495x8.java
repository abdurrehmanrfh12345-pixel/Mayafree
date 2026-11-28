package defpackage;

/* renamed from: x8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8495x8 {
    public final boolean a;
    public final int b;

    public C8495x8(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8495x8)) {
            return false;
        }
        C8495x8 c8495x8 = (C8495x8) obj;
        return this.a == c8495x8.a && this.b == c8495x8.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Decision(pass=");
        sb.append(this.a);
        sb.append(", why=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "NOT_ASKED" : "ASKED_ON" : "ASKED_OFF" : "NO_WORDS");
        sb.append(")");
        return sb.toString();
    }
}
