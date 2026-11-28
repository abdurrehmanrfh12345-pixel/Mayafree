package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Or0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1526Or0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C2150Ur0 O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ C6675pq2 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1526Or0(C2150Ur0 c2150Ur0, InterfaceC1367Nd1 interfaceC1367Nd1, Object obj, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, InterfaceC1367Nd1 interfaceC1367Nd15, boolean z, C8758yB0 c8758yB0, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, C6675pq2 c6675pq2) {
        super(3);
        this.O = c2150Ur0;
        this.P = interfaceC1367Nd1;
        this.Q = obj;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = context;
        this.U = interfaceC1367Nd14;
        this.V = as;
        this.W = interfaceC1367Nd15;
        this.X = z;
        this.Y = c8758yB0;
        this.Z = interfaceC1367Nd16;
        this.a0 = interfaceC1367Nd17;
        this.b0 = interfaceC1367Nd18;
        this.c0 = interfaceC1367Nd19;
        this.d0 = c6675pq2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
            boolean e = FU2.e(interfaceC1367Nd1);
            InterfaceC7329sT interfaceC7329sT = this.V;
            C2150Ur0 c2150Ur0 = this.O;
            if (e) {
                to.b0(444721804);
                OV0.c(p13.g(R.string.settings_voice_common_cancel, to), new C6246o8(this.Q, this.R, interfaceC1367Nd1, this.S, 19), null, null, false, 0L, to, 0, 60);
                to.r(false);
            } else {
                to.b0(901660782);
                int C = AbstractC8195vw.C(c2150Ur0.c);
                Context context = this.T;
                switch (C) {
                    case 0:
                        to.b0(444784323);
                        to.r(false);
                        break;
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                        to.b0(444733091);
                        OV0.c(c2150Ur0.d, new C3417cq(7, this.U, context), null, null, false, 0L, to, 0, 60);
                        to.r(false);
                        break;
                    case 2:
                        to.b0(444737775);
                        OV0.c(c2150Ur0.d, C0995Jo0.Y, null, null, false, 0L, to, 48, 60);
                        to.r(false);
                        break;
                    case 6:
                    case 7:
                        to.b0(444743936);
                        OV0.c(c2150Ur0.d, new U4((AS) interfaceC7329sT, this.P, this.W, this.X, (C8758yB0) this.Y, this.T, this.Q, this.S, this.Z, this.R), null, null, false, 0L, to, 0, 60);
                        to.r(false);
                        break;
                    case 8:
                        Object h = AbstractC4244g8.h(444748548, 444750035, to);
                        if (h == OO.a) {
                            h = new C8750y90(this.a0, 15);
                            to.l0(h);
                        }
                        to.r(false);
                        OV0.c(c2150Ur0.d, (InterfaceC0439Ef0) h, null, null, false, 0L, to, 48, 60);
                        to.r(false);
                        break;
                    case 9:
                        to.b0(902752106);
                        to.b0(444764242);
                        InterfaceC1367Nd1 interfaceC1367Nd12 = this.b0;
                        String g = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? p13.g(R.string.settings_voice_common_checking, to) : c2150Ur0.d;
                        to.r(false);
                        OV0.c(g, new XC((AS) interfaceC7329sT, interfaceC1367Nd12, context, this.Z), null, null, !((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), 0L, to, 0, 44);
                        to.r(false);
                        break;
                    case 10:
                        to.b0(444756986);
                        OV0.c(c2150Ur0.d, new C1007Jr0((AS) interfaceC7329sT, context, 0), null, null, false, 0L, to, 0, 60);
                        to.r(false);
                        break;
                    default:
                        to.b0(903433827);
                        to.r(false);
                        break;
                }
                to.r(false);
            }
            if (c2150Ur0.a == EnumC2254Vr0.N && !((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                OV0.c(p13.g(((Boolean) this.c0.getValue()).booleanValue() ? R.string.settings_voice_common_speaking : R.string.settings_voice_common_speak_test, to), new C4316gQ((AS) interfaceC7329sT, this.c0, this.W, (Object) this.T, this.Q, (Object) this.d0, this.Z, 3), null, null, !((Boolean) r1.getValue()).booleanValue(), 0L, to, 0, 44);
            }
        }
        return C0589Fq2.a;
    }
}
