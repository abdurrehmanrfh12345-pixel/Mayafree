package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;

/* loaded from: classes.dex */
public final class OU0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5129jf1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ EnumC0392Dt1 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C5218k10 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ C4536hI0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OU0(C5129jf1 c5129jf1, boolean z, boolean z2, IW1 iw1, EnumC0392Dt1 enumC0392Dt1, C7450sx0 c7450sx0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC7329sT interfaceC7329sT, String str, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd13, boolean z3, long j, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, C4536hI0 c4536hI0) {
        super(2);
        this.O = c5129jf1;
        this.P = z;
        this.Q = z2;
        this.R = iw1;
        this.S = enumC0392Dt1;
        this.T = c7450sx0;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC7329sT;
        this.X = str;
        this.Y = c5218k10;
        this.Z = interfaceC1367Nd13;
        this.a0 = z3;
        this.b0 = j;
        this.c0 = context;
        this.d0 = interfaceC1367Nd14;
        this.e0 = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            if (this.P || this.Q) {
                interfaceC0216Cb1 = AbstractC6832qT1.a(interfaceC0216Cb1, ZR0.Y);
            }
            InterfaceC0216Cb1 k = fillElement.k(interfaceC0216Cb1);
            C4536hI0 c4536hI0 = this.e0;
            C7450sx0 c7450sx0 = (C7450sx0) this.T;
            IW1 iw1 = this.R;
            EnumC0392Dt1 enumC0392Dt1 = this.S;
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            InterfaceC7329sT interfaceC7329sT = this.W;
            String str = this.X;
            C5129jf1 c5129jf1 = this.O;
            AbstractC3042bK2.b(c5129jf1, k, null, null, null, null, null, null, new NU0(iw1, enumC0392Dt1, c7450sx0, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC7329sT, str, c5129jf1, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, c4536hI0), to, 56);
        }
        return C0589Fq2.a;
    }
}
