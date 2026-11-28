package defpackage;

import android.graphics.Path;
import java.util.List;

/* renamed from: lq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5674lq1 extends AbstractC5437kt2 {
    public AbstractC1321Ms b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public AbstractC1321Ms g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public C2500Ya2 q;
    public final C0526Fb r;
    public C0526Fb s;
    public final InterfaceC6021nE0 t;

    public C5674lq1() {
        int i = AbstractC8936yt2.a;
        this.d = H30.N;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        C0526Fb a = TS2.a();
        this.r = a;
        this.s = a;
        this.t = AbstractC3102bZ2.d(C6864qb1.b0);
    }

    @Override // defpackage.AbstractC5437kt2
    public final void a(InterfaceC2712a10 interfaceC2712a10) {
        if (this.n) {
            H2.j(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        AbstractC1321Ms abstractC1321Ms = this.b;
        if (abstractC1321Ms != null) {
            InterfaceC2712a10.j(interfaceC2712a10, this.s, abstractC1321Ms, this.c, null, 56);
        }
        AbstractC1321Ms abstractC1321Ms2 = this.g;
        if (abstractC1321Ms2 != null) {
            C2500Ya2 c2500Ya2 = this.q;
            if (this.o || c2500Ya2 == null) {
                c2500Ya2 = new C2500Ya2(this.f, this.j, this.h, this.i, null, 16);
                this.q = c2500Ya2;
                this.o = false;
            }
            InterfaceC2712a10.j(interfaceC2712a10, this.s, abstractC1321Ms2, this.e, c2500Ya2, 48);
        }
    }

    public final void e() {
        Path path;
        float f = this.k;
        C0526Fb c0526Fb = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = c0526Fb;
            return;
        }
        if (TX2.b(this.s, c0526Fb)) {
            this.s = TS2.a();
        } else {
            int i = this.s.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.a.rewind();
            this.s.l(i);
        }
        InterfaceC6021nE0 interfaceC6021nE0 = this.t;
        C0734Hb c0734Hb = (C0734Hb) interfaceC6021nE0.getValue();
        if (c0526Fb != null) {
            c0734Hb.getClass();
            path = c0526Fb.a;
        } else {
            path = null;
        }
        c0734Hb.a.setPath(path, false);
        float length = ((C0734Hb) interfaceC6021nE0.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((C0734Hb) interfaceC6021nE0.getValue()).a(f4, f5, this.s);
        } else {
            ((C0734Hb) interfaceC6021nE0.getValue()).a(f4, length, this.s);
            ((C0734Hb) interfaceC6021nE0.getValue()).a(0.0f, f5, this.s);
        }
    }

    public final String toString() {
        return this.r.toString();
    }
}
