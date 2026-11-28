package defpackage;

/* loaded from: classes2.dex */
public final class FR1 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public FR1 f;
    public FR1 g;

    public FR1() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final FR1 a() {
        FR1 fr1 = this.f;
        FR1 fr12 = fr1 != this ? fr1 : null;
        FR1 fr13 = this.g;
        fr13.f = fr1;
        this.f.g = fr13;
        this.f = null;
        this.g = null;
        return fr12;
    }

    public final void b(FR1 fr1) {
        fr1.g = this;
        fr1.f = this.f;
        this.f.g = fr1;
        this.f = fr1;
    }

    public final FR1 c() {
        this.d = true;
        return new FR1(this.a, this.b, this.c, true, false);
    }

    public final void d(FR1 fr1, int i) {
        if (!fr1.e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = fr1.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (fr1.d) {
                throw new IllegalArgumentException();
            }
            int i4 = fr1.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = fr1.a;
            AbstractC6140ni.k(bArr, bArr, 0, i4, i2, 2);
            fr1.c -= fr1.b;
            fr1.b = 0;
        }
        int i5 = fr1.c;
        int i6 = this.b;
        System.arraycopy(this.a, i6, fr1.a, i5, (i6 + i) - i6);
        fr1.c += i;
        this.b += i;
    }

    public FR1(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
