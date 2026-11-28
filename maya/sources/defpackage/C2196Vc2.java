package defpackage;

import android.util.Size;

/* renamed from: Vc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2196Vc2 extends AbstractC4842iW {
    public final C2477Xv n;
    public C2165Uv o;
    public AbstractC4842iW p;

    public C2196Vc2(Size size, int i) {
        super(size, i);
        this.n = AbstractC4853iY2.b(new N2(this, 25));
    }

    @Override // defpackage.AbstractC4842iW
    public final InterfaceFutureC8790yJ0 e() {
        return this.n;
    }

    public final boolean f(AbstractC4842iW abstractC4842iW, Runnable runnable) {
        boolean z;
        AbstractC2811aP2.a();
        abstractC4842iW.getClass();
        AbstractC4842iW abstractC4842iW2 = this.p;
        if (abstractC4842iW2 == abstractC4842iW) {
            return false;
        }
        AbstractC9082zT2.h("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", abstractC4842iW2 == null);
        AbstractC9082zT2.d("The provider's size must match the parent", this.h.equals(abstractC4842iW.h));
        AbstractC9082zT2.d("The provider's format must match the parent", this.i == abstractC4842iW.i);
        synchronized (this.a) {
            z = this.c;
        }
        AbstractC9082zT2.h("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.p = abstractC4842iW;
        OJ2.h(true, abstractC4842iW.c(), this.o, AbstractC7102rY2.k());
        abstractC4842iW.d();
        OJ2.g(this.e).a(new RunnableC4340gW(abstractC4842iW, 2), AbstractC7102rY2.k());
        OJ2.g(abstractC4842iW.g).a(runnable, AbstractC7102rY2.n());
        return true;
    }
}
