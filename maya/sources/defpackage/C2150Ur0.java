package defpackage;

/* renamed from: Ur0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2150Ur0 {
    public final EnumC2254Vr0 a;
    public final String b;
    public final int c;
    public final String d;
    public final Float e;

    public C2150Ur0(EnumC2254Vr0 enumC2254Vr0, String str, int i, String str2, Float f) {
        this.a = enumC2254Vr0;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2150Ur0)) {
            return false;
        }
        C2150Ur0 c2150Ur0 = (C2150Ur0) obj;
        return this.a == c2150Ur0.a && TX2.b(this.b, c2150Ur0.b) && this.c == c2150Ur0.c && TX2.b(this.d, c2150Ur0.d) && TX2.b(this.e, c2150Ur0.e);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC3637di0.i(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
        Float f = this.e;
        return i + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Row(state=");
        sb.append(this.a);
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", action=");
        switch (this.c) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "DOWNLOAD";
                break;
            case 3:
                str = "CANCEL";
                break;
            case 4:
                str = "RESUME";
                break;
            case 5:
                str = "REPAIR";
                break;
            case 6:
                str = "RETRY_DOWNLOAD";
                break;
            case 7:
                str = "CHECK";
                break;
            case 8:
                str = "CHECK_AGAIN";
                break;
            case 9:
                str = "PRO_MAX";
                break;
            case 10:
                str = "ASK_AGAIN";
                break;
            case 11:
                str = "RENEW_PLAN";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", button=");
        sb.append(this.d);
        sb.append(", progress=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
