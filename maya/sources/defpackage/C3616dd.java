package defpackage;

import androidx.compose.animation.a;

/* renamed from: dd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3616dd extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1620Po2 O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ W40 R;
    public final /* synthetic */ C6489p60 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ InterfaceC1063Kf0 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3616dd(C1620Po2 c1620Po2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, int i) {
        super(2);
        this.O = c1620Po2;
        this.P = interfaceC0543Ff0;
        this.Q = interfaceC0216Cb1;
        this.R = w40;
        this.S = c6489p60;
        this.T = interfaceC0959Jf0;
        this.U = c5802mM;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.T;
        C5802mM c5802mM = (C5802mM) this.U;
        a.a(this.O, this.P, this.Q, this.R, this.S, interfaceC0959Jf0, c5802mM, (TO) obj, h);
        return C0589Fq2.a;
    }
}
