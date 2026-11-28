package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class SM0 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;
    public final C8060vO0 e;
    public final int f;
    public final AbstractC6217o03 g;

    public SM0(int i, int i2, List list, List list2, C8060vO0 c8060vO0, int i3, AbstractC6217o03 abstractC6217o03, int i4) {
        i = (i4 & 1) != 0 ? 0 : i;
        i2 = (i4 & 2) != 0 ? 0 : i2;
        int i5 = i4 & 4;
        H30 h30 = H30.N;
        list = i5 != 0 ? h30 : list;
        list2 = (i4 & 8) != 0 ? h30 : list2;
        c8060vO0 = (i4 & 16) != 0 ? null : c8060vO0;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        abstractC6217o03 = (i4 & 64) != 0 ? null : abstractC6217o03;
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = list2;
        this.e = c8060vO0;
        this.f = i3;
        this.g = abstractC6217o03;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SM0)) {
            return false;
        }
        SM0 sm0 = (SM0) obj;
        return this.a == sm0.a && this.b == sm0.b && TX2.b(this.c, sm0.c) && TX2.b(this.d, sm0.d) && TX2.b(this.e, sm0.e) && this.f == sm0.f && TX2.b(this.g, sm0.g);
    }

    public final int hashCode() {
        int i = this.a;
        int d = AbstractC8232w42.d(this.d, AbstractC8232w42.d(this.c, IB0.d(this.b, (i == 0 ? 0 : AbstractC8195vw.C(i)) * 31, 31), 31), 31);
        C8060vO0 c8060vO0 = this.e;
        int d2 = IB0.d(this.f, (d + (c8060vO0 == null ? 0 : c8060vO0.hashCode())) * 31, 31);
        AbstractC6217o03 abstractC6217o03 = this.g;
        return d2 + (abstractC6217o03 != null ? abstractC6217o03.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Report(refused=");
        switch (this.a) {
            case 1:
                str = "NO_GAME";
                break;
            case 2:
                str = "OVER";
                break;
            case 3:
                str = "NOT_YOUR_TURN";
                break;
            case 4:
                str = "ROLL_FIRST";
                break;
            case 5:
                str = "ALREADY_ROLLED";
                break;
            case 6:
                str = "NOT_LEGAL";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", roll=");
        sb.append(this.b);
        sb.append(", legal=");
        sb.append(this.c);
        sb.append(", played=");
        sb.append(this.d);
        sb.append(", state=");
        sb.append(this.e);
        sb.append(", human=");
        sb.append(this.f);
        sb.append(", spoken=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
