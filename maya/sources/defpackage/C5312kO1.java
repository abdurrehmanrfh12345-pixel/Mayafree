package defpackage;

/* renamed from: kO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5312kO1 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public C5312kO1(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5312kO1)) {
            return false;
        }
        C5312kO1 c5312kO1 = (C5312kO1) obj;
        return this.a == c5312kO1.a && TX2.b(this.b, c5312kO1.b) && TX2.b(this.c, c5312kO1.c) && TX2.b(this.d, c5312kO1.d);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
        String str = this.c;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(verdict=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "SPOKEN" : "FAILED" : "DONE");
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", failedTool=");
        sb.append(this.c);
        sb.append(", failure=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
