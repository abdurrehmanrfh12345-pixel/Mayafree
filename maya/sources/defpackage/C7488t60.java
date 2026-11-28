package defpackage;

import java.util.List;

/* renamed from: t60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7488t60 implements InterfaceC2754aB1 {
    public final int a;
    public final J92 b;
    public final InterfaceC0959Jf0 c;
    public final C3496d9 d;
    public final C3496d9 e;
    public final JD2 f;
    public final JD2 g;
    public final C3746e9 h;
    public final C3746e9 i;
    public final KD2 j;
    public final KD2 k;

    public C7488t60(PW pw, int i, InterfaceC1367Nd1 interfaceC1367Nd1, C7225s3 c7225s3) {
        int T = pw.T(W81.a);
        this.a = i;
        this.b = interfaceC1367Nd1;
        this.c = c7225s3;
        C2449Xo c2449Xo = C7363sb1.a0;
        this.d = new C3496d9(c2449Xo, c2449Xo, 0);
        C2449Xo c2449Xo2 = C7363sb1.c0;
        this.e = new C3496d9(c2449Xo2, c2449Xo2, 0);
        this.f = new JD2(AbstractC1417Nq.c, 0);
        this.g = new JD2(AbstractC1417Nq.d, 0);
        C2553Yo c2553Yo = C7363sb1.X;
        C2553Yo c2553Yo2 = C7363sb1.Z;
        this.h = new C3746e9(c2553Yo, c2553Yo2, 0);
        this.i = new C3746e9(c2553Yo2, c2553Yo, 0);
        this.j = new KD2(c2553Yo, T);
        this.k = new KD2(c2553Yo2, T);
    }

    @Override // defpackage.InterfaceC2754aB1
    public final long a(C0099Ay0 c0099Ay0, long j, HD0 hd0, long j2) {
        long j3;
        int i;
        int i2;
        J92 j92 = this.b;
        if (j92 != null) {
            j92.getValue();
        }
        char c = ' ';
        long a = OX2.a((int) (j >> 32), ((int) (j & 4294967295L)) + this.a);
        int i3 = (int) (a >> 32);
        List m = TK.m(this.d, this.e, ((int) (c0099Ay0.a() >> 32)) < i3 / 2 ? this.f : this.g);
        int size = m.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                j3 = a;
                i = 0;
                break;
            }
            int i5 = (int) (j2 >> c);
            int i6 = i4;
            int i7 = i3;
            int i8 = size;
            j3 = a;
            i = ((InterfaceC4250g91) m.get(i4)).a(c0099Ay0, a, i5, hd0);
            if (i6 == TK.l(m) || (i >= 0 && i5 + i <= i7)) {
                break;
            }
            i4 = i6 + 1;
            i3 = i7;
            size = i8;
            a = j3;
            c = ' ';
        }
        long j4 = j3;
        int i9 = (int) (j4 & 4294967295L);
        List m2 = TK.m(this.h, this.i, ((int) (c0099Ay0.a() & 4294967295L)) < i9 / 2 ? this.j : this.k);
        int size2 = m2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            int i11 = (int) (j2 & 4294967295L);
            int a2 = ((InterfaceC4501h91) m2.get(i10)).a(c0099Ay0, j4, i11);
            if (i10 == TK.l(m2) || (a2 >= 0 && i11 + a2 <= i9)) {
                i2 = a2;
                break;
            }
        }
        i2 = 0;
        long a3 = MX2.a(i, i2);
        this.c.j(c0099Ay0, NX2.a(a3, j2));
        return a3;
    }
}
