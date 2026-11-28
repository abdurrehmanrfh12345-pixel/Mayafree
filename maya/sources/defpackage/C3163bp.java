package defpackage;

/* renamed from: bp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3163bp extends AbstractC1519Op1 {
    public final C4109fb e;
    public final long f;
    public final long g;
    public int h = 1;
    public final long i;
    public float j;
    public AbstractC3043bL k;

    public C3163bp(C4109fb c4109fb, long j, long j2) {
        int i;
        int i2;
        this.e = c4109fb;
        this.f = j;
        this.g = j2;
        if (((int) (j >> 32)) < 0 || ((int) (j & 4294967295L)) < 0 || (i = (int) (j2 >> 32)) < 0 || (i2 = (int) (j2 & 4294967295L)) < 0 || i > c4109fb.a.getWidth() || i2 > c4109fb.a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.i = j2;
        this.j = 1.0f;
    }

    @Override // defpackage.AbstractC1519Op1
    public final void a(float f) {
        this.j = f;
    }

    @Override // defpackage.AbstractC1519Op1
    public final void b(AbstractC3043bL abstractC3043bL) {
        this.k = abstractC3043bL;
    }

    @Override // defpackage.AbstractC1519Op1
    public final long d() {
        return OX2.c(this.i);
    }

    @Override // defpackage.AbstractC1519Op1
    public final void e(InterfaceC2712a10 interfaceC2712a10) {
        long a = OX2.a(Math.round(C5716m02.d(interfaceC2712a10.d())), Math.round(C5716m02.b(interfaceC2712a10.d())));
        float f = this.j;
        AbstractC3043bL abstractC3043bL = this.k;
        int i = this.h;
        InterfaceC2712a10.s(interfaceC2712a10, this.e, this.f, this.g, 0L, a, f, abstractC3043bL, i, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3163bp)) {
            return false;
        }
        C3163bp c3163bp = (C3163bp) obj;
        return TX2.b(this.e, c3163bp.e) && C8454wy0.a(this.f, c3163bp.f) && C0411Dy0.a(this.g, c3163bp.g) && AbstractC3567dQ2.a(this.h, c3163bp.h);
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + YK1.b(this.g, YK1.b(this.f, this.e.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.e);
        sb.append(", srcOffset=");
        sb.append((Object) C8454wy0.d(this.f));
        sb.append(", srcSize=");
        sb.append((Object) C0411Dy0.d(this.g));
        sb.append(", filterQuality=");
        int i = this.h;
        sb.append((Object) (AbstractC3567dQ2.a(i, 0) ? "None" : AbstractC3567dQ2.a(i, 1) ? "Low" : AbstractC3567dQ2.a(i, 2) ? "Medium" : AbstractC3567dQ2.a(i, 3) ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
