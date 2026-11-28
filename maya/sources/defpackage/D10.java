package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class D10 implements InterfaceC2754aB1 {
    public final long a;
    public final PW b;
    public final int c;
    public final InterfaceC0959Jf0 d;
    public final C3496d9 e;
    public final C3496d9 f;
    public final JD2 g;
    public final JD2 h;
    public final C3746e9 i;
    public final C3746e9 j;
    public final C3746e9 k;
    public final KD2 l;
    public final KD2 m;

    public D10(long j, PW pw, C7225s3 c7225s3) {
        int T = pw.T(W81.a);
        this.a = j;
        this.b = pw;
        this.c = T;
        this.d = c7225s3;
        int T2 = pw.T(Float.intBitsToFloat((int) (j >> 32)));
        C2449Xo c2449Xo = C7363sb1.a0;
        this.e = new C3496d9(c2449Xo, c2449Xo, T2);
        C2449Xo c2449Xo2 = C7363sb1.c0;
        this.f = new C3496d9(c2449Xo2, c2449Xo2, T2);
        this.g = new JD2(AbstractC1417Nq.c, 0);
        this.h = new JD2(AbstractC1417Nq.d, 0);
        int T3 = pw.T(Float.intBitsToFloat((int) (j & 4294967295L)));
        C2553Yo c2553Yo = C7363sb1.X;
        C2553Yo c2553Yo2 = C7363sb1.Z;
        this.i = new C3746e9(c2553Yo, c2553Yo2, T3);
        this.j = new C3746e9(c2553Yo2, c2553Yo, T3);
        this.k = new C3746e9(C7363sb1.Y, c2553Yo, T3);
        this.l = new KD2(c2553Yo, T);
        this.m = new KD2(c2553Yo2, T);
    }

    @Override // defpackage.InterfaceC2754aB1
    public final long a(C0099Ay0 c0099Ay0, long j, HD0 hd0, long j2) {
        int i;
        int i2;
        int i3;
        int i4 = (int) (j >> 32);
        List m = TK.m(this.e, this.f, ((int) (c0099Ay0.a() >> 32)) < i4 / 2 ? this.g : this.h);
        int size = m.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i = 0;
                break;
            }
            int i6 = (int) (j2 >> 32);
            int i7 = size;
            int i8 = i5;
            List list = m;
            int i9 = i4;
            i = ((InterfaceC4250g91) m.get(i5)).a(c0099Ay0, j, i6, hd0);
            if (i8 == TK.l(list) || (i >= 0 && i6 + i <= i9)) {
                break;
            }
            i5 = i8 + 1;
            size = i7;
            i4 = i9;
            m = list;
        }
        int i10 = (int) (j & 4294967295L);
        List m2 = TK.m(this.i, this.j, this.k, ((int) (c0099Ay0.a() & 4294967295L)) < i10 / 2 ? this.l : this.m);
        int size2 = m2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                i2 = 0;
                break;
            }
            int i12 = (int) (j2 & 4294967295L);
            i2 = ((InterfaceC4501h91) m2.get(i11)).a(c0099Ay0, j, i12);
            if (i11 == TK.l(m2) || (i2 >= (i3 = this.c) && i12 + i2 <= i10 - i3)) {
                break;
            }
            i11++;
        }
        long a = MX2.a(i, i2);
        this.d.j(c0099Ay0, NX2.a(a, j2));
        return a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D10)) {
            return false;
        }
        D10 d10 = (D10) obj;
        return this.a == d10.a && TX2.b(this.b, d10.b) && this.c == d10.c && TX2.b(this.d, d10.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) NZ.a(this.a)) + ", density=" + this.b + ", verticalMargin=" + this.c + ", onPositionCalculated=" + this.d + ')';
    }
}
