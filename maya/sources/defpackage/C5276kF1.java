package defpackage;

/* renamed from: kF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5276kF1 {
    public int a;
    public YO b;
    public C3245c9 c;
    public InterfaceC0959Jf0 d;
    public int e;
    public C8871yd1 f;
    public C0640Gd1 g;

    public C5276kF1(YO yo) {
        this.b = yo;
    }

    public final boolean a() {
        if (this.b == null) {
            return false;
        }
        C3245c9 c3245c9 = this.c;
        return c3245c9 != null ? c3245c9.a() : false;
    }

    public final int b(Object obj) {
        int q;
        YO yo = this.b;
        if (yo == null || (q = yo.q(this, obj)) == 0) {
            return 1;
        }
        return q;
    }

    public final void c() {
        YO yo = this.b;
        if (yo != null) {
            yo.x();
        }
        this.b = null;
        this.f = null;
        this.g = null;
    }

    public final void d(boolean z) {
        if (z) {
            this.a |= 32;
        } else {
            this.a &= -33;
        }
    }

    public final void e(InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.d = interfaceC0959Jf0;
    }
}
