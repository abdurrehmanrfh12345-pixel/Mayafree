package defpackage;

import java.util.List;

/* renamed from: g51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4234g51 {
    public final String a;
    public final String b;
    public final List c;
    public final int d;
    public final U03 e;
    public final int f;
    public final String g;
    public final Boolean h;

    public /* synthetic */ C4234g51(String str, String str2, List list, int i, U03 u03, int i2, String str3, int i3) {
        this(str, str2, list, i, u03, (i3 & 32) != 0 ? 1 : i2, (i3 & 64) != 0 ? null : str3, (Boolean) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4234g51)) {
            return false;
        }
        C4234g51 c4234g51 = (C4234g51) obj;
        return TX2.b(this.a, c4234g51.a) && TX2.b(this.b, c4234g51.b) && TX2.b(this.c, c4234g51.c) && this.d == c4234g51.d && TX2.b(this.e, c4234g51.e) && this.f == c4234g51.f && TX2.b(this.g, c4234g51.g) && TX2.b(this.h, c4234g51.h);
    }

    public final int hashCode() {
        int i = AbstractC3637di0.i(this.f, (this.e.hashCode() + AbstractC3637di0.i(this.d, AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31)) * 31, 31);
        String str = this.g;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.h;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Spec(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", words=");
        sb.append(this.c);
        sb.append(", kind=");
        int i = this.d;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "TEXT" : "CHOICE" : "SWITCH");
        sb.append(", gate=");
        sb.append(this.e);
        sb.append(", applies=");
        int i2 = this.f;
        sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? "null" : "NEXT_BOOT" : "NEXT_SESSION" : "NOW");
        sb.append(", page=");
        sb.append(this.g);
        sb.append(", loosensGuardianWhen=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public C4234g51(String str, String str2, List list, int i, U03 u03, int i2, String str3, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = i;
        this.e = u03;
        this.f = i2;
        this.g = str3;
        this.h = bool;
    }
}
