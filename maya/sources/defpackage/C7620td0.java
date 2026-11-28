package defpackage;

/* renamed from: td0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7620td0 implements InterfaceC8370wd0 {
    public final C6121nd0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C7620td0(C6121nd0 c6121nd0, int i, int i2, int i3, int i4, int i5) {
        this.a = c6121nd0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7620td0)) {
            return false;
        }
        C7620td0 c7620td0 = (C7620td0) obj;
        return TX2.b(this.a, c7620td0.a) && this.b == c7620td0.b && this.c == c7620td0.c && this.d == c7620td0.d && this.e == c7620td0.e && this.f == c7620td0.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(req=");
        sb.append(this.a);
        sb.append(", reason=");
        switch (this.b) {
            case 1:
                str = "NO_PERMISSION";
                break;
            case 2:
                str = "NO_MODEL";
                break;
            case 3:
                str = "NO_FACES_SAVED";
                break;
            case 4:
                str = "LOW_BATTERY";
                break;
            case 5:
                str = "CANCELLED";
                break;
            case 6:
                str = "EMPTY_FOLDER";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", done=");
        sb.append(this.c);
        sb.append(", total=");
        sb.append(this.d);
        sb.append(", found=");
        sb.append(this.e);
        sb.append(", inAlbum=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
