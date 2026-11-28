package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class IM0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8060vO0 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ C5807mN0 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0216Cb1 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IM0(C8060vO0 c8060vO0, int i, List list, int i2, C5807mN0 c5807mN0, long j, String str, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, int i3, int i4) {
        super(2);
        this.O = c8060vO0;
        this.P = i;
        this.Q = list;
        this.R = i2;
        this.S = c5807mN0;
        this.T = j;
        this.U = str;
        this.V = interfaceC0216Cb1;
        this.W = interfaceC0543Ff0;
        this.X = i3;
        this.Y = i4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.V;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.W;
        NM0.a(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, interfaceC0216Cb1, interfaceC0543Ff0, (TO) obj, h, this.Y);
        return C0589Fq2.a;
    }
}
