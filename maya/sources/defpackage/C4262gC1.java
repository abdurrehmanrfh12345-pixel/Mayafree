package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* renamed from: gC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4262gC1 implements InterfaceC3638di1 {
    public final InterfaceC0822Hx a;
    public final C7371sd1 b;
    public EnumC6014nC1 c;
    public final AbstractC6514pC1 d;
    public C2414Xf0 e;
    public boolean f = false;

    public C4262gC1(InterfaceC0822Hx interfaceC0822Hx, C7371sd1 c7371sd1, AbstractC6514pC1 abstractC6514pC1) {
        this.a = interfaceC0822Hx;
        this.b = c7371sd1;
        this.d = abstractC6514pC1;
        synchronized (this) {
            this.c = (EnumC6014nC1) c7371sd1.c();
        }
    }

    @Override // defpackage.InterfaceC3638di1
    public final void a(Throwable th) {
        C2414Xf0 c2414Xf0 = this.e;
        if (c2414Xf0 != null) {
            c2414Xf0.cancel(false);
            this.e = null;
        }
        c(EnumC6014nC1.N);
    }

    @Override // defpackage.InterfaceC3638di1
    public final void b(Object obj) {
        EnumC0926Ix enumC0926Ix = (EnumC0926Ix) obj;
        EnumC0926Ix enumC0926Ix2 = EnumC0926Ix.CLOSING;
        EnumC6014nC1 enumC6014nC1 = EnumC6014nC1.N;
        if (enumC0926Ix == enumC0926Ix2 || enumC0926Ix == EnumC0926Ix.CLOSED || enumC0926Ix == EnumC0926Ix.RELEASING || enumC0926Ix == EnumC0926Ix.RELEASED) {
            c(enumC6014nC1);
            if (this.f) {
                this.f = false;
                C2414Xf0 c2414Xf0 = this.e;
                if (c2414Xf0 != null) {
                    c2414Xf0.cancel(false);
                    this.e = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((enumC0926Ix == EnumC0926Ix.OPENING || enumC0926Ix == EnumC0926Ix.OPEN || enumC0926Ix == EnumC0926Ix.PENDING_OPEN) && !this.f) {
            c(enumC6014nC1);
            ArrayList arrayList = new ArrayList();
            InterfaceC0822Hx interfaceC0822Hx = this.a;
            C2414Xf0 b = C2414Xf0.b(AbstractC4853iY2.b(new C6958qz(this, interfaceC0822Hx, arrayList, 2)));
            N2 n2 = new N2(this, 20);
            ExecutorC5600lY k = AbstractC7102rY2.k();
            b.getClass();
            RunnableC3508dC j = OJ2.j(b, n2, k);
            C4011fC1 c4011fC1 = new C4011fC1(this, 0);
            RunnableC3508dC j2 = OJ2.j(j, new C0123Be0(c4011fC1, 1), AbstractC7102rY2.k());
            this.e = j2;
            OJ2.a(j2, new C0556Fi1(this, arrayList, interfaceC0822Hx, 2, false), AbstractC7102rY2.k());
            this.f = true;
        }
    }

    public final void c(EnumC6014nC1 enumC6014nC1) {
        synchronized (this) {
            try {
                if (this.c.equals(enumC6014nC1)) {
                    return;
                }
                this.c = enumC6014nC1;
                Objects.toString(enumC6014nC1);
                this.b.i(enumC6014nC1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
