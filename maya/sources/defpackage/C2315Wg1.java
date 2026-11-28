package defpackage;

/* renamed from: Wg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2315Wg1 {
    public final boolean a;
    public final String b;
    public final boolean c;
    public final String d;

    public C2315Wg1(String str, String str2, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2315Wg1)) {
            return false;
        }
        C2315Wg1 c2315Wg1 = (C2315Wg1) obj;
        return this.a == c2315Wg1.a && TX2.b(this.b, c2315Wg1.b) && this.c == c2315Wg1.c && TX2.b(this.d, c2315Wg1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotesDelivery(ok=");
        sb.append(this.a);
        sb.append(", app=");
        sb.append(this.b);
        sb.append(", watched=");
        sb.append(this.c);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
