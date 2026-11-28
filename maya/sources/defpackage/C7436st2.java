package defpackage;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* renamed from: st2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7436st2 extends AbstractC5437kt2 {
    public final C3144bk0 b;
    public String c;
    public boolean d;
    public final U00 e;
    public InterfaceC0439Ef0 f;
    public final C3419cq1 g;
    public C1725Qp h;
    public final C3419cq1 i;
    public long j;
    public float k;
    public float l;
    public final C7186rt2 m;

    public C7436st2(C3144bk0 c3144bk0) {
        this.b = c3144bk0;
        c3144bk0.i = new C7186rt2(this, 0);
        this.c = "";
        this.d = true;
        this.e = new U00();
        this.f = C5253k92.q0;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.g = AbstractC6217o03.g(null, c7562tO2);
        this.i = AbstractC6217o03.g(new C5716m02(0L), c7562tO2);
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new C7186rt2(this, 1);
    }

    @Override // defpackage.AbstractC5437kt2
    public final void a(InterfaceC2712a10 interfaceC2712a10) {
        e(interfaceC2712a10, 1.0f, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(InterfaceC2712a10 interfaceC2712a10, float f, AbstractC3043bL abstractC3043bL) {
        C1725Qp c1725Qp;
        H9 a;
        AbstractC3043bL abstractC3043bL2;
        C4109fb c4109fb;
        C3144bk0 c3144bk0 = this.b;
        boolean z = c3144bk0.d;
        C3419cq1 c3419cq1 = this.g;
        int i = (z && c3144bk0.e != 16 && AbstractC8936yt2.a((AbstractC3043bL) c3419cq1.getValue()) && AbstractC8936yt2.a(abstractC3043bL)) ? 1 : 0;
        boolean z2 = this.d;
        U00 u00 = this.e;
        if (!z2 && C5716m02.a(this.j, interfaceC2712a10.d())) {
            C4109fb c4109fb2 = (C4109fb) u00.c;
            if (C2674Zs0.a(i, c4109fb2 != null ? c4109fb2.a() : 0)) {
                if (abstractC3043bL != null) {
                    abstractC3043bL2 = abstractC3043bL;
                } else {
                    abstractC3043bL2 = ((AbstractC3043bL) c3419cq1.getValue()) != null ? (AbstractC3043bL) c3419cq1.getValue() : this.h;
                }
                c4109fb = (C4109fb) u00.c;
                if (c4109fb != null) {
                    InterfaceC2712a10.s(interfaceC2712a10, c4109fb, 0L, u00.b, 0L, 0L, f, abstractC3043bL2, 0, 858);
                    return;
                } else {
                    EX2.e("drawCachedImage must be invoked first before attempting to draw the result into another destination");
                    throw null;
                }
            }
        }
        if (C2674Zs0.a(i, 1)) {
            long j = c3144bk0.e;
            c1725Qp = new C1725Qp(j, 5, Build.VERSION.SDK_INT >= 29 ? C1829Rp.a.a(j, 5) : new PorterDuffColorFilter(AbstractC5216k03.j(j), AbstractC8078vS2.d(5)));
        } else {
            c1725Qp = null;
        }
        this.h = c1725Qp;
        float d = C5716m02.d(interfaceC2712a10.d());
        C3419cq1 c3419cq12 = this.i;
        this.k = d / C5716m02.d(((C5716m02) c3419cq12.getValue()).a);
        this.l = C5716m02.b(interfaceC2712a10.d()) / C5716m02.b(((C5716m02) c3419cq12.getValue()).a);
        long a2 = OX2.a((int) Math.ceil(C5716m02.d(interfaceC2712a10.d())), (int) Math.ceil(C5716m02.b(interfaceC2712a10.d())));
        HD0 layoutDirection = interfaceC2712a10.getLayoutDirection();
        C4109fb c4109fb3 = (C4109fb) u00.c;
        H9 h9 = (H9) u00.d;
        if (c4109fb3 != null && h9 != null) {
            int i2 = (int) (a2 >> 32);
            Bitmap bitmap = c4109fb3.a;
            if (i2 <= bitmap.getWidth() && ((int) (a2 & 4294967295L)) <= bitmap.getHeight() && C2674Zs0.a(u00.a, i)) {
                a = h9;
                u00.b = a2;
                long c = OX2.c(a2);
                C3954ez c3954ez = (C3954ez) u00.e;
                C3703dz c3703dz = c3954ez.N;
                PW pw = c3703dz.a;
                HD0 hd0 = c3703dz.b;
                InterfaceC2489Xy interfaceC2489Xy = c3703dz.c;
                long j2 = c3703dz.d;
                c3703dz.a = interfaceC2712a10;
                c3703dz.b = layoutDirection;
                c3703dz.c = a;
                c3703dz.d = c;
                a.o();
                InterfaceC2712a10.b0(c3954ez, ZK.b, 0L, 0L, 0.0f, null, 62);
                this.m.l(c3954ez);
                a.k();
                C3703dz c3703dz2 = c3954ez.N;
                c3703dz2.a = pw;
                c3703dz2.b = hd0;
                c3703dz2.c = interfaceC2489Xy;
                c3703dz2.d = j2;
                c4109fb3.a.prepareToDraw();
                this.d = false;
                this.j = interfaceC2712a10.d();
                if (abstractC3043bL != null) {
                }
                c4109fb = (C4109fb) u00.c;
                if (c4109fb != null) {
                }
            }
        }
        c4109fb3 = PU2.b((int) (a2 >> 32), (int) (a2 & 4294967295L), i);
        a = EY2.a(c4109fb3);
        u00.c = c4109fb3;
        u00.d = a;
        u00.a = i;
        u00.b = a2;
        long c2 = OX2.c(a2);
        C3954ez c3954ez2 = (C3954ez) u00.e;
        C3703dz c3703dz3 = c3954ez2.N;
        PW pw2 = c3703dz3.a;
        HD0 hd02 = c3703dz3.b;
        InterfaceC2489Xy interfaceC2489Xy2 = c3703dz3.c;
        long j22 = c3703dz3.d;
        c3703dz3.a = interfaceC2712a10;
        c3703dz3.b = layoutDirection;
        c3703dz3.c = a;
        c3703dz3.d = c2;
        a.o();
        InterfaceC2712a10.b0(c3954ez2, ZK.b, 0L, 0L, 0.0f, null, 62);
        this.m.l(c3954ez2);
        a.k();
        C3703dz c3703dz22 = c3954ez2.N;
        c3703dz22.a = pw2;
        c3703dz22.b = hd02;
        c3703dz22.c = interfaceC2489Xy2;
        c3703dz22.d = j22;
        c4109fb3.a.prepareToDraw();
        this.d = false;
        this.j = interfaceC2712a10.d();
        if (abstractC3043bL != null) {
        }
        c4109fb = (C4109fb) u00.c;
        if (c4109fb != null) {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        C3419cq1 c3419cq1 = this.i;
        sb.append(C5716m02.d(((C5716m02) c3419cq1.getValue()).a));
        sb.append("\n\tviewportHeight: ");
        sb.append(C5716m02.b(((C5716m02) c3419cq1.getValue()).a));
        sb.append("\n");
        return sb.toString();
    }
}
