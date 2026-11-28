package defpackage;

/* renamed from: rc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7116rc0 {
    public final int a = 2;
    public final int b;
    public final int c;
    public F61 d;
    public AbstractC8693xv1 e;
    public F61 f;
    public AbstractC8693xv1 g;
    public C7454sy0 h;
    public C7454sy0 i;

    public C7116rc0(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public final C7454sy0 a(int i, int i2, boolean z) {
        int C = AbstractC8195vw.C(this.a);
        if (C == 0 || C == 1) {
            return null;
        }
        if (C == 2) {
            if (z) {
                return this.h;
            }
            return null;
        }
        if (C != 3) {
            throw new RuntimeException();
        }
        if (z) {
            return this.h;
        }
        if (i + 1 < this.b || i2 < this.c) {
            return null;
        }
        return this.i;
    }

    public final void b(F61 f61, F61 f612, long j) {
        long e = AbstractC7070rQ2.e(1, j);
        if (f61 != null) {
            int h = JQ.h(e);
            QT qt = AbstractC6617pc0.a;
            int X = f61.X(h);
            this.h = new C7454sy0(C7454sy0.a(X, f61.i0(X)));
            this.d = f61;
            this.e = null;
        }
        if (f612 != null) {
            int h2 = JQ.h(e);
            QT qt2 = AbstractC6617pc0.a;
            int X2 = f612.X(h2);
            this.i = new C7454sy0(C7454sy0.a(X2, f612.i0(X2)));
            this.f = f612;
            this.g = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7116rc0)) {
            return false;
        }
        C7116rc0 c7116rc0 = (C7116rc0) obj;
        return this.a == c7116rc0.a && this.b == c7116rc0.b && this.c == c7116rc0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, AbstractC8195vw.C(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlowLayoutOverflowState(type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "ExpandOrCollapseIndicator" : "ExpandIndicator" : "Clip" : "Visible");
        sb.append(", minLinesToShowCollapse=");
        sb.append(this.b);
        sb.append(", minCrossAxisSizeToShowCollapse=");
        return AbstractC5894mj.l(sb, this.c, ')');
    }
}
