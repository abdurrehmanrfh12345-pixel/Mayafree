package defpackage;

/* loaded from: classes.dex */
public final class GI0 implements OD2 {
    public final OD2 a;
    public final int b;

    public GI0(OD2 od2, int i) {
        this.a = od2;
        this.b = i;
    }

    @Override // defpackage.OD2
    public final int a(PW pw) {
        if ((this.b & 32) != 0) {
            return this.a.a(pw);
        }
        return 0;
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        if ((this.b & 16) != 0) {
            return this.a.b(pw);
        }
        return 0;
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        if (((hd0 == HD0.N ? 4 : 1) & this.b) != 0) {
            return this.a.c(pw, hd0);
        }
        return 0;
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        if (((hd0 == HD0.N ? 8 : 2) & this.b) != 0) {
            return this.a.d(pw, hd0);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GI0)) {
            return false;
        }
        GI0 gi0 = (GI0) obj;
        if (TX2.b(this.a, gi0.a)) {
            if (this.b == gi0.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i = this.b;
        int i2 = ZT2.a;
        if ((i & i2) == i2) {
            ZT2.d(sb3, "Start");
        }
        int i3 = ZT2.c;
        if ((i & i3) == i3) {
            ZT2.d(sb3, "Left");
        }
        if ((i & 16) == 16) {
            ZT2.d(sb3, "Top");
        }
        int i4 = ZT2.b;
        if ((i & i4) == i4) {
            ZT2.d(sb3, "End");
        }
        int i5 = ZT2.d;
        if ((i & i5) == i5) {
            ZT2.d(sb3, "Right");
        }
        if ((i & 32) == 32) {
            ZT2.d(sb3, "Bottom");
        }
        sb2.append(sb3.toString());
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
