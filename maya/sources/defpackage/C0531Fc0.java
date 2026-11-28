package defpackage;

/* renamed from: Fc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0531Fc0 {
    public final InterfaceC0543Ff0 a;
    public final InterfaceC0439Ef0 b;
    public final C1056Kd1 c;
    public final C1056Kd1 d;
    public final C1056Kd1 e;
    public final C1056Kd1 f;

    public C0531Fc0(U9 u9, T9 t9) {
        this.a = u9;
        this.b = t9;
        int i = XN1.a;
        this.c = new C1056Kd1();
        this.d = new C1056Kd1();
        this.e = new C1056Kd1();
        this.f = new C1056Kd1();
    }

    public final boolean a() {
        return this.c.h() || this.e.h() || this.d.h();
    }

    public final void b(C1056Kd1 c1056Kd1, Object obj) {
        if (c1056Kd1.a(obj) && this.c.d + this.d.d + this.e.d == 1) {
            this.a.l(new T9(0, this, C0531Fc0.class, "invalidateNodes", "invalidateNodes()V", 0, 3));
        }
    }
}
