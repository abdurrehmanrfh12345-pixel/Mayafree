package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: bk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3144bk0 extends AbstractC5437kt2 {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = ZK.h;
    public List f;
    public boolean g;
    public C0526Fb h;
    public InterfaceC0543Ff0 i;
    public final C2893ak0 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public C3144bk0() {
        int i = AbstractC8936yt2.a;
        this.f = H30.N;
        this.g = true;
        this.j = new C2893ak0(this, 0);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // defpackage.AbstractC5437kt2
    public final void a(InterfaceC2712a10 interfaceC2712a10) {
        if (this.s) {
            float[] fArr = this.b;
            if (fArr == null) {
                fArr = C4329gT0.a();
                this.b = fArr;
            } else {
                C4329gT0.d(fArr);
            }
            C4329gT0.h(this.q + this.m, this.r + this.n, 0.0f, fArr);
            C4329gT0.e(fArr, this.l);
            C4329gT0.f(this.o, this.p, 1.0f, fArr);
            C4329gT0.h(-this.m, -this.n, 0.0f, fArr);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                C0526Fb c0526Fb = this.h;
                if (c0526Fb == null) {
                    c0526Fb = TS2.a();
                    this.h = c0526Fb;
                }
                H2.j(this.f, c0526Fb);
            }
            this.g = false;
        }
        C4526hF2 F = interfaceC2712a10.F();
        long C = F.C();
        F.t().o();
        try {
            CP cp = (CP) F.O;
            float[] fArr2 = this.b;
            if (fArr2 != null) {
                ((C4526hF2) cp.O).t().t(fArr2);
            }
            C0526Fb c0526Fb2 = this.h;
            if ((!this.f.isEmpty()) && c0526Fb2 != null) {
                ((C4526hF2) cp.O).t().d(c0526Fb2, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC5437kt2) arrayList.get(i)).a(interfaceC2712a10);
            }
        } finally {
            AbstractC5894mj.r(F, C);
        }
    }

    @Override // defpackage.AbstractC5437kt2
    public final InterfaceC0543Ff0 b() {
        return this.i;
    }

    @Override // defpackage.AbstractC5437kt2
    public final void d(C2893ak0 c2893ak0) {
        this.i = c2893ak0;
    }

    public final void e(int i, AbstractC5437kt2 abstractC5437kt2) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, abstractC5437kt2);
        } else {
            arrayList.add(abstractC5437kt2);
        }
        g(abstractC5437kt2);
        abstractC5437kt2.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = AbstractC8936yt2.a;
            if (ZK.h(j2) == ZK.h(j) && ZK.g(j2) == ZK.g(j) && ZK.e(j2) == ZK.e(j)) {
                return;
            }
            this.d = false;
            this.e = ZK.h;
        }
    }

    public final void g(AbstractC5437kt2 abstractC5437kt2) {
        if (!(abstractC5437kt2 instanceof C5674lq1)) {
            if (abstractC5437kt2 instanceof C3144bk0) {
                C3144bk0 c3144bk0 = (C3144bk0) abstractC5437kt2;
                if (c3144bk0.d && this.d) {
                    f(c3144bk0.e);
                    return;
                } else {
                    this.d = false;
                    this.e = ZK.h;
                    return;
                }
            }
            return;
        }
        C5674lq1 c5674lq1 = (C5674lq1) abstractC5437kt2;
        AbstractC1321Ms abstractC1321Ms = c5674lq1.b;
        if (this.d && abstractC1321Ms != null) {
            if (abstractC1321Ms instanceof L62) {
                f(((L62) abstractC1321Ms).a);
            } else {
                this.d = false;
                this.e = ZK.h;
            }
        }
        AbstractC1321Ms abstractC1321Ms2 = c5674lq1.g;
        if (this.d && abstractC1321Ms2 != null) {
            if (abstractC1321Ms2 instanceof L62) {
                f(((L62) abstractC1321Ms2).a);
            } else {
                this.d = false;
                this.e = ZK.h;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC5437kt2 abstractC5437kt2 = (AbstractC5437kt2) arrayList.get(i);
            sb.append("\t");
            sb.append(abstractC5437kt2.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
