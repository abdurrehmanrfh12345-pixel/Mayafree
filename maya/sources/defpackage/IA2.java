package defpackage;

/* loaded from: classes.dex */
public final class IA2 {
    public final String a;
    public final String b;
    public final String c;
    public final C1854Rv0 d;

    public IA2(String str, String str2, String str3, C1854Rv0 c1854Rv0) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = c1854Rv0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IA2)) {
            return false;
        }
        IA2 ia2 = (IA2) obj;
        return TX2.b(this.a, ia2.a) && TX2.b(this.b, ia2.b) && TX2.b(this.c, ia2.c) && TX2.b(this.d, ia2.d);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.d.hashCode() + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WeatherInfo(temp=" + this.a + ", condition=" + this.b + ", humidity=" + this.c + ", icon=" + this.d + ")";
    }
}
