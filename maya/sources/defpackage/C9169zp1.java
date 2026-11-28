package defpackage;

/* renamed from: zp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9169zp1 implements InterfaceC8669xp1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C9169zp1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative".toString());
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative".toString());
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative".toString());
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative".toString());
        }
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float a(HD0 hd0) {
        return hd0 == HD0.N ? this.a : this.c;
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float b(HD0 hd0) {
        return hd0 == HD0.N ? this.c : this.a;
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9169zp1)) {
            return false;
        }
        C9169zp1 c9169zp1 = (C9169zp1) obj;
        return LZ.a(this.a, c9169zp1.a) && LZ.a(this.b, c9169zp1.b) && LZ.a(this.c, c9169zp1.c) && LZ.a(this.d, c9169zp1.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) LZ.b(this.a)) + ", top=" + ((Object) LZ.b(this.b)) + ", end=" + ((Object) LZ.b(this.c)) + ", bottom=" + ((Object) LZ.b(this.d)) + ')';
    }
}
