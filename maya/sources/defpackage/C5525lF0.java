package defpackage;

/* renamed from: lF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5525lF0 {
    public final Object a;
    public final C5775mF0 b;
    public final C2663Zp1 c = AbstractC5717m03.i(-1);
    public final C2663Zp1 d = AbstractC5717m03.i(0);
    public final C3419cq1 e;
    public final C3419cq1 f;

    public C5525lF0(Object obj, C5775mF0 c5775mF0) {
        this.a = obj;
        this.b = c5775mF0;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.e = AbstractC6217o03.g(null, c7562tO2);
        this.f = AbstractC6217o03.g(null, c7562tO2);
    }

    public final int a() {
        return this.d.h();
    }

    public final C5525lF0 b() {
        C2663Zp1 c2663Zp1 = this.d;
        if (c2663Zp1.h() == 0) {
            this.b.N.add(this);
            C5525lF0 c5525lF0 = (C5525lF0) this.f.getValue();
            if (c5525lF0 != null) {
                c5525lF0.b();
            } else {
                c5525lF0 = null;
            }
            this.e.setValue(c5525lF0);
        }
        c2663Zp1.i(c2663Zp1.h() + 1);
        return this;
    }

    public final void c() {
        C2663Zp1 c2663Zp1 = this.d;
        if (c2663Zp1.h() <= 0) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        c2663Zp1.i(c2663Zp1.h() - 1);
        if (c2663Zp1.h() == 0) {
            this.b.N.remove(this);
            C3419cq1 c3419cq1 = this.e;
            C5525lF0 c5525lF0 = (C5525lF0) c3419cq1.getValue();
            if (c5525lF0 != null) {
                c5525lF0.c();
            }
            c3419cq1.setValue(null);
        }
    }
}
