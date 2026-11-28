package defpackage;

/* renamed from: a70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2737a70 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public C2737a70(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2737a70)) {
            return false;
        }
        C2737a70 c2737a70 = (C2737a70) obj;
        return this.a == c2737a70.a && TX2.b(this.b, c2737a70.b) && TX2.b(this.c, c2737a70.c) && this.d == c2737a70.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(mode=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? "null" : "TEST" : "ENROL");
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", present=");
        return YK1.c(sb, this.d, ")");
    }
}
