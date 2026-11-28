package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: yQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8819yQ1 extends AbstractC0112Bb1 implements OD0 {
    public C3816eQ1 a0;
    public boolean b0;
    public boolean c0;

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.c0 ? f61.d0(Reader.READ_DONE) : f61.d0(i);
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.c0 ? f61.X(Reader.READ_DONE) : f61.X(i);
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.c0 ? f61.i0(i) : f61.i0(Reader.READ_DONE);
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC7356sZ2.a(j, this.c0 ? EnumC2135Un1.N : EnumC2135Un1.O);
        boolean z = this.c0;
        int i = Reader.READ_DONE;
        int h = z ? Integer.MAX_VALUE : JQ.h(j);
        if (this.c0) {
            i = JQ.i(j);
        }
        AbstractC8693xv1 b = f61.b(JQ.b(j, 0, i, 0, h, 5));
        int i2 = b.N;
        int i3 = JQ.i(j);
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = b.O;
        int h2 = JQ.h(j);
        if (i4 > h2) {
            i4 = h2;
        }
        int i5 = b.O - i4;
        int i6 = b.N - i2;
        if (!this.c0) {
            i5 = i6;
        }
        C3816eQ1 c3816eQ1 = this.a0;
        C2663Zp1 c2663Zp1 = c3816eQ1.d;
        C2663Zp1 c2663Zp12 = c3816eQ1.a;
        c2663Zp1.i(i5);
        V42 c = AbstractC4965j03.c();
        InterfaceC0543Ff0 f = c != null ? c.f() : null;
        V42 d = AbstractC4965j03.d(c);
        try {
            if (c2663Zp12.h() > i5) {
                c2663Zp12.i(i5);
            }
            AbstractC4965j03.f(c, d, f);
            this.a0.b.i(this.c0 ? i4 : i2);
            return k61.o(i2, i4, I30.N, new C8640xi0(this, i5, b, 3));
        } catch (Throwable th) {
            AbstractC4965j03.f(c, d, f);
            throw th;
        }
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.c0 ? f61.e(i) : f61.e(Reader.READ_DONE);
    }
}
