package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class BD {
    public final int a;
    public final AbstractC6998r82 b;
    public final C5256kA1 c;
    public final C3778eH d;
    public final C5256kA1 e;
    public final C3778eH f;
    public final int g;
    public final int h;
    public final boolean i;
    public final int j;
    public final int k;
    public final C8765yD l;
    public final C9015zD m;

    public /* synthetic */ BD(int i, int i2, int i3, boolean z, int i4, int i5, int i6) {
        this(i, null, null, null, null, null, (i6 & 64) != 0 ? 1 : i2, (i6 & 128) != 0 ? -1 : i3, (i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z, (i6 & 512) != 0 ? 0 : i4, (i6 & 1024) != 0 ? 0 : i5, null, null);
    }

    public static BD a(BD bd, AbstractC6998r82 abstractC6998r82, C9015zD c9015zD, int i) {
        return new BD(bd.a, (i & 2) != 0 ? bd.b : abstractC6998r82, bd.c, bd.d, bd.e, bd.f, bd.g, bd.h, bd.i, bd.j, bd.k, bd.l, (i & 4096) != 0 ? bd.m : c9015zD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BD)) {
            return false;
        }
        BD bd = (BD) obj;
        return this.a == bd.a && TX2.b(this.b, bd.b) && TX2.b(this.c, bd.c) && TX2.b(this.d, bd.d) && TX2.b(this.e, bd.e) && TX2.b(this.f, bd.f) && this.g == bd.g && this.h == bd.h && this.i == bd.i && this.j == bd.j && this.k == bd.k && TX2.b(this.l, bd.l) && TX2.b(this.m, bd.m);
    }

    public final int hashCode() {
        int i = this.a;
        int C = (i == 0 ? 0 : AbstractC8195vw.C(i)) * 31;
        AbstractC6998r82 abstractC6998r82 = this.b;
        int hashCode = (C + (abstractC6998r82 == null ? 0 : abstractC6998r82.hashCode())) * 31;
        C5256kA1 c5256kA1 = this.c;
        int hashCode2 = (hashCode + (c5256kA1 == null ? 0 : c5256kA1.hashCode())) * 31;
        C3778eH c3778eH = this.d;
        int hashCode3 = (hashCode2 + (c3778eH == null ? 0 : c3778eH.hashCode())) * 31;
        C5256kA1 c5256kA12 = this.e;
        int hashCode4 = (hashCode3 + (c5256kA12 == null ? 0 : c5256kA12.hashCode())) * 31;
        C3778eH c3778eH2 = this.f;
        int d = IB0.d(this.k, IB0.d(this.j, AbstractC2628Zg2.h(IB0.d(this.h, AbstractC3637di0.i(this.g, (hashCode4 + (c3778eH2 == null ? 0 : c3778eH2.hashCode())) * 31, 31), 31), 31, this.i), 31), 31);
        C8765yD c8765yD = this.l;
        int hashCode5 = (d + (c8765yD == null ? 0 : c8765yD.hashCode())) * 31;
        C9015zD c9015zD = this.m;
        return hashCode5 + (c9015zD != null ? c9015zD.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MoveReport(refused=");
        switch (this.a) {
            case 1:
                str = "NO_GAME";
                break;
            case 2:
                str = "NOT_YOUR_TURN";
                break;
            case 3:
                str = "GAME_OVER";
                break;
            case 4:
                str = "NOT_A_LEGAL_MOVE";
                break;
            case 5:
                str = "NOT_UNDERSTOOD";
                break;
            case 6:
                str = "NO_TAKEBACK";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", spoken=");
        sb.append(this.b);
        sb.append(", user=");
        sb.append(this.c);
        sb.append(", userDescribed=");
        sb.append(this.d);
        sb.append(", her=");
        sb.append(this.e);
        sb.append(", herDescribed=");
        sb.append(this.f);
        sb.append(", status=");
        sb.append(AbstractC3830eU.q(this.g));
        sb.append(", winner=");
        sb.append(this.h);
        sb.append(", inCheck=");
        sb.append(this.i);
        sb.append(", sideToMove=");
        sb.append(this.j);
        sb.append(", userColour=");
        sb.append(this.k);
        sb.append(", coach=");
        sb.append(this.l);
        sb.append(", end=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    public BD(int i, AbstractC6998r82 abstractC6998r82, C5256kA1 c5256kA1, C3778eH c3778eH, C5256kA1 c5256kA12, C3778eH c3778eH2, int i2, int i3, boolean z, int i4, int i5, C8765yD c8765yD, C9015zD c9015zD) {
        this.a = i;
        this.b = abstractC6998r82;
        this.c = c5256kA1;
        this.d = c3778eH;
        this.e = c5256kA12;
        this.f = c3778eH2;
        this.g = i2;
        this.h = i3;
        this.i = z;
        this.j = i4;
        this.k = i5;
        this.l = c8765yD;
        this.m = c9015zD;
    }
}
