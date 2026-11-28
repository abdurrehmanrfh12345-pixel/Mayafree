package defpackage;

import android.content.Context;

/* renamed from: Hr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0799Hr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2150Ur0 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0799Hr0(C2150Ur0 c2150Ur0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, InterfaceC1367Nd1 interfaceC1367Nd13, boolean z, C8758yB0 c8758yB0, Context context, Object obj, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.R = c2150Ur0;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = as;
        this.V = interfaceC1367Nd13;
        this.W = z;
        this.X = c8758yB0;
        this.Y = context;
        this.Z = obj;
        this.a0 = interfaceC1367Nd14;
        this.b0 = interfaceC1367Nd15;
        this.c0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0799Hr0 c0799Hr0 = (C0799Hr0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0799Hr0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0799Hr0(this.R, this.S, this.T, (AS) this.U, this.V, this.W, (C8758yB0) this.X, this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (this.R.a == EnumC2254Vr0.U) {
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
            if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && !FU2.e(this.T)) {
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                FU2.i(this.U, this.T, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0);
            }
        }
        return C0589Fq2.a;
    }
}
