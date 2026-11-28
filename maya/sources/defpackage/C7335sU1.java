package defpackage;

/* renamed from: sU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7335sU1 implements InterfaceC8222w20 {
    public final C9119zd a;
    public final int b;

    public C7335sU1(String str, int i) {
        this.a = new C9119zd(6, str, null);
        this.b = i;
    }

    @Override // defpackage.InterfaceC8222w20
    public final void a(C20 c20) {
        int i = c20.d;
        boolean z = i != -1;
        C9119zd c9119zd = this.a;
        if (z) {
            c20.d(i, c9119zd.N, c20.e);
            String str = c9119zd.N;
            if (str.length() > 0) {
                c20.e(i, str.length() + i);
            }
        } else {
            int i2 = c20.b;
            c20.d(i2, c9119zd.N, c20.c);
            String str2 = c9119zd.N;
            if (str2.length() > 0) {
                c20.e(i2, str2.length() + i2);
            }
        }
        int i3 = c20.b;
        int i4 = c20.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int l = BU2.l(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - c9119zd.N.length(), 0, ((C7866uc0) c20.f).e());
        c20.f(l, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7335sU1)) {
            return false;
        }
        C7335sU1 c7335sU1 = (C7335sU1) obj;
        return TX2.b(this.a.N, c7335sU1.a.N) && this.b == c7335sU1.b;
    }

    public final int hashCode() {
        return (this.a.N.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.a.N);
        sb.append("', newCursorPosition=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
