package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* renamed from: ic, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4866ic extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4866ic(long j, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z) {
        super(1);
        this.Q = j;
        this.R = interfaceC0439Ef0;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C3934eu c3934eu = (C3934eu) obj;
                C4109fb m = VS2.m(c3934eu, C5716m02.d(c3934eu.N.d()) / 2.0f);
                int i = Build.VERSION.SDK_INT;
                long j = this.Q;
                return c3934eu.b(new C4615hc((InterfaceC0439Ef0) this.R, this.P, m, new C1725Qp(j, 5, i >= 29 ? C1829Rp.a.a(j, 5) : new PorterDuffColorFilter(AbstractC5216k03.j(j), AbstractC8078vS2.d(5)))));
            case 1:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                boolean z = this.P;
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) this.R;
                AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, z ? JQ.i(this.Q) - abstractC8693xv1.N : 0, 0);
                return C0589Fq2.a;
            default:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                interfaceC2712a10.D(ZK.b(((Number) ((J92) this.R).getValue()).floatValue(), this.Q), (C5716m02.c(interfaceC2712a10.d()) / 2.0f) * (this.P ? 0.92f : 0.8f), (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4866ic(long j, boolean z, C2945ax0 c2945ax0) {
        super(1);
        this.Q = j;
        this.P = z;
        this.R = c2945ax0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4866ic(AbstractC8693xv1 abstractC8693xv1, boolean z, long j) {
        super(1);
        this.R = abstractC8693xv1;
        this.P = z;
        this.Q = j;
    }
}
