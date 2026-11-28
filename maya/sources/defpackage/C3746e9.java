package defpackage;

/* renamed from: e9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3746e9 implements InterfaceC4501h91 {
    public final C2553Yo a;
    public final C2553Yo b;
    public final int c;

    public C3746e9(C2553Yo c2553Yo, C2553Yo c2553Yo2, int i) {
        this.a = c2553Yo;
        this.b = c2553Yo2;
        this.c = i;
    }

    @Override // defpackage.InterfaceC4501h91
    public final int a(C0099Ay0 c0099Ay0, long j, int i) {
        int a = this.b.a(0, c0099Ay0.b());
        return c0099Ay0.b + a + (-this.a.a(0, i)) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3746e9)) {
            return false;
        }
        C3746e9 c3746e9 = (C3746e9) obj;
        return TX2.b(this.a, c3746e9.a) && TX2.b(this.b, c3746e9.b) && this.c == c3746e9.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return AbstractC5894mj.l(sb, this.c, ')');
    }
}
