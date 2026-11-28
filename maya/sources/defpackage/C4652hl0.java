package defpackage;

import java.util.List;

/* renamed from: hl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4652hl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ C6655pl2 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4652hl0(List list, int i, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, C6655pl2 c6655pl2, int i2, int i3) {
        super(2);
        this.O = list;
        this.P = i;
        this.Q = interfaceC0543Ff0;
        this.R = interfaceC0216Cb1;
        this.S = c6655pl2;
        this.T = i2;
        this.U = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.T | 1);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.R;
        C6655pl2 c6655pl2 = this.S;
        AbstractC5833mT2.c(this.O, this.P, this.Q, interfaceC0216Cb1, c6655pl2, (TO) obj, h, this.U);
        return C0589Fq2.a;
    }
}
