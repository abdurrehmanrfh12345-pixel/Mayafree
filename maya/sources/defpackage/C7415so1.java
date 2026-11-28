package defpackage;

import androidx.compose.foundation.layout.a;

/* renamed from: so1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7415so1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC8693xv1 Q;
    public final /* synthetic */ AbstractC8693xv1 R;
    public final /* synthetic */ AbstractC8693xv1 S;
    public final /* synthetic */ AbstractC8693xv1 T;
    public final /* synthetic */ AbstractC8693xv1 U;
    public final /* synthetic */ AbstractC8693xv1 V;
    public final /* synthetic */ AbstractC8693xv1 W;
    public final /* synthetic */ AbstractC8693xv1 X;
    public final /* synthetic */ AbstractC8693xv1 Y;
    public final /* synthetic */ C7665to1 Z;
    public final /* synthetic */ K61 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7415so1(int i, int i2, AbstractC8693xv1 abstractC8693xv1, AbstractC8693xv1 abstractC8693xv12, AbstractC8693xv1 abstractC8693xv13, AbstractC8693xv1 abstractC8693xv14, AbstractC8693xv1 abstractC8693xv15, AbstractC8693xv1 abstractC8693xv16, AbstractC8693xv1 abstractC8693xv17, AbstractC8693xv1 abstractC8693xv18, AbstractC8693xv1 abstractC8693xv19, C7665to1 c7665to1, K61 k61) {
        super(1);
        this.O = i;
        this.P = i2;
        this.Q = abstractC8693xv1;
        this.R = abstractC8693xv12;
        this.S = abstractC8693xv13;
        this.T = abstractC8693xv14;
        this.U = abstractC8693xv15;
        this.V = abstractC8693xv16;
        this.W = abstractC8693xv17;
        this.X = abstractC8693xv18;
        this.Y = abstractC8693xv19;
        this.Z = c7665to1;
        this.a0 = k61;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        float f;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        C7665to1 c7665to1 = this.Z;
        float f2 = c7665to1.c;
        K61 k61 = this.a0;
        float a = k61.a();
        HD0 layoutDirection = k61.getLayoutDirection();
        float f3 = AbstractC7165ro1.a;
        AbstractC8443wv1.e(abstractC8443wv1, this.X, 0L);
        AbstractC8693xv1 abstractC8693xv1 = this.Y;
        int e = this.O - AbstractC5401kk2.e(abstractC8693xv1);
        InterfaceC8669xp1 interfaceC8669xp1 = c7665to1.d;
        int e2 = AbstractC4078fT0.e(interfaceC8669xp1.d() * a);
        int e3 = AbstractC4078fT0.e(a.g(interfaceC8669xp1, layoutDirection) * a);
        float f4 = AbstractC5401kk2.c * a;
        AbstractC8693xv1 abstractC8693xv12 = this.Q;
        if (abstractC8693xv12 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv12, 0, Math.round((1 + 0.0f) * ((e - abstractC8693xv12.O) / 2.0f)));
        }
        boolean z = c7665to1.b;
        AbstractC8693xv1 abstractC8693xv13 = this.V;
        if (abstractC8693xv13 != null) {
            if (z) {
                i = Math.round((1 + 0.0f) * ((e - abstractC8693xv13.O) / 2.0f));
            } else {
                i = e2;
            }
            int l = G03.l(f2, i, -(abstractC8693xv13.O / 2));
            if (abstractC8693xv12 == null) {
                f = 0.0f;
            } else {
                f = (1 - f2) * (AbstractC5401kk2.f(abstractC8693xv12) - f4);
            }
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv13, AbstractC4078fT0.e(f) + e3, l);
        }
        AbstractC8693xv1 abstractC8693xv14 = this.S;
        if (abstractC8693xv14 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv14, AbstractC5401kk2.f(abstractC8693xv12), AbstractC7165ro1.e(z, e, e2, abstractC8693xv13, abstractC8693xv14));
        }
        int f5 = AbstractC5401kk2.f(abstractC8693xv14) + AbstractC5401kk2.f(abstractC8693xv12);
        AbstractC8693xv1 abstractC8693xv15 = this.U;
        AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv15, f5, AbstractC7165ro1.e(z, e, e2, abstractC8693xv13, abstractC8693xv15));
        AbstractC8693xv1 abstractC8693xv16 = this.W;
        if (abstractC8693xv16 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv16, f5, AbstractC7165ro1.e(z, e, e2, abstractC8693xv13, abstractC8693xv16));
        }
        int i2 = this.P;
        AbstractC8693xv1 abstractC8693xv17 = this.R;
        AbstractC8693xv1 abstractC8693xv18 = this.T;
        if (abstractC8693xv18 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv18, (i2 - AbstractC5401kk2.f(abstractC8693xv17)) - abstractC8693xv18.N, AbstractC7165ro1.e(z, e, e2, abstractC8693xv13, abstractC8693xv18));
        }
        if (abstractC8693xv17 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv17, i2 - abstractC8693xv17.N, Math.round((1 + 0.0f) * ((e - abstractC8693xv17.O) / 2.0f)));
        }
        if (abstractC8693xv1 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, 0, e);
        }
        return C0589Fq2.a;
    }
}
