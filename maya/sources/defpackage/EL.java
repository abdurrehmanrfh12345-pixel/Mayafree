package defpackage;

/* loaded from: classes.dex */
public final class EL implements InterfaceC8222w20 {
    public final C9119zd a;
    public final int b;

    public EL(C9119zd c9119zd, int i) {
        this.a = c9119zd;
        this.b = i;
    }

    @Override // defpackage.InterfaceC8222w20
    public final void a(C20 c20) {
        int i = c20.d;
        boolean z = i != -1;
        C9119zd c9119zd = this.a;
        if (z) {
            c20.d(i, c9119zd.N, c20.e);
        } else {
            c20.d(c20.b, c9119zd.N, c20.c);
        }
        int i2 = c20.b;
        int i3 = c20.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int l = BU2.l(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - c9119zd.N.length(), 0, ((C7866uc0) c20.f).e());
        c20.f(l, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EL)) {
            return false;
        }
        EL el = (EL) obj;
        return TX2.b(this.a.N, el.a.N) && this.b == el.b;
    }

    public final int hashCode() {
        return (this.a.N.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.a.N);
        sb.append("', newCursorPosition=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }

    public EL(String str, int i) {
        this(new C9119zd(6, str, null), i);
    }
}
