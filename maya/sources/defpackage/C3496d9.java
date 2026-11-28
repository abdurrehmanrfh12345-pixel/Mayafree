package defpackage;

/* renamed from: d9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3496d9 implements InterfaceC4250g91 {
    public final O8 a;
    public final O8 b;
    public final int c;

    public C3496d9(C2449Xo c2449Xo, C2449Xo c2449Xo2, int i) {
        this.a = c2449Xo;
        this.b = c2449Xo2;
        this.c = i;
    }

    @Override // defpackage.InterfaceC4250g91
    public final int a(C0099Ay0 c0099Ay0, long j, int i, HD0 hd0) {
        int i2 = c0099Ay0.c;
        int i3 = c0099Ay0.a;
        int a = this.b.a(0, i2 - i3, hd0);
        int i4 = -this.a.a(0, i, hd0);
        HD0 hd02 = HD0.N;
        int i5 = this.c;
        if (hd0 != hd02) {
            i5 = -i5;
        }
        return i3 + a + i4 + i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3496d9)) {
            return false;
        }
        C3496d9 c3496d9 = (C3496d9) obj;
        return TX2.b(this.a, c3496d9.a) && TX2.b(this.b, c3496d9.b) && this.c == c3496d9.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return AbstractC5894mj.l(sb, this.c, ')');
    }
}
