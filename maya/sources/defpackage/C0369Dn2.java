package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: Dn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0369Dn2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0993Jn2 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ C2663Zp1 d0;
    public final /* synthetic */ C2663Zp1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0369Dn2(C0993Jn2 c0993Jn2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, C2663Zp1 c2663Zp1, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd113, int i) {
        super(1);
        this.O = i;
        this.P = c0993Jn2;
        this.Q = context;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.a0 = interfaceC1367Nd110;
        this.b0 = interfaceC1367Nd111;
        this.c0 = interfaceC1367Nd112;
        this.d0 = c2663Zp1;
        this.e0 = c2663Zp12;
        this.f0 = interfaceC1367Nd113;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.Q;
        C0993Jn2 c0993Jn2 = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                interfaceC1367Nd1.setValue(bool);
                AbstractC4244g8.p(c0993Jn2.b, "master", booleanValue);
                if (!booleanValue) {
                    c0993Jn2.e(false);
                }
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.t(context);
                HP2.f(this.P, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0);
                return c0589Fq2;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                interfaceC1367Nd1.setValue(bool2);
                c0993Jn2.e(booleanValue2);
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C3160bo0.t(context);
                HP2.f(this.P, this.S, this.R, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0);
                return c0589Fq2;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue3 = bool3.booleanValue();
                interfaceC1367Nd1.setValue(bool3);
                AbstractC4244g8.p(c0993Jn2.b, "god_mode", booleanValue3);
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                C3160bo0.t(context);
                HP2.f(this.P, this.S, this.T, this.R, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0);
                return c0589Fq2;
        }
    }
}
