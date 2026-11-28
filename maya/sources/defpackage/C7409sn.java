package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Arrays;

/* renamed from: sn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7409sn extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC1367Nd1 O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ C2663Zp1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ C6675pq2 e0;
    public final /* synthetic */ Context f0;
    public final /* synthetic */ C2663Zp1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7409sn(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, InterfaceC1367Nd1 interfaceC1367Nd113, C6675pq2 c6675pq2, Context context, C2663Zp1 c2663Zp12) {
        super(2);
        this.O = interfaceC1367Nd1;
        this.P = interfaceC1367Nd12;
        this.Q = as;
        this.R = iw1;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = c2663Zp1;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.a0 = interfaceC1367Nd110;
        this.b0 = interfaceC1367Nd111;
        this.c0 = interfaceC1367Nd112;
        this.d0 = interfaceC1367Nd113;
        this.e0 = c6675pq2;
        this.f0 = context;
        this.g0 = c2663Zp12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v85 */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String f;
        C9113zb1 c9113zb1;
        TO to;
        C9113zb1 c9113zb12;
        ?? r1;
        TO to2 = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
            to2.V();
        } else if (((Boolean) this.O.getValue()).booleanValue()) {
            String g = p13.g(R.string.settings_voice_awareness_toggle, to2);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            String g2 = p13.g(R.string.settings_voice_awareness_toggle_note, to2);
            InterfaceC7329sT interfaceC7329sT = this.Q;
            AS as = (AS) interfaceC7329sT;
            AbstractC5106jZ2.l(g, booleanValue, new F3(12, as, interfaceC1367Nd1, this.R), g2, null, false, "", to2, 1572864, 48);
            to2.b0(-1359980308);
            boolean booleanValue2 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            C9113zb1 c9113zb13 = C9113zb1.b;
            if (booleanValue2) {
                to2.r(false);
                AbstractC8216w03.a(to2, d.f(c9113zb13, 12));
                int ordinal = ((EnumC1467Oc1) this.S.getValue()).ordinal();
                if (ordinal == 0) {
                    to2.b0(-1359963930);
                    J92 j92 = this.T;
                    if (!AbstractC2396Xa2.p((String) j92.getValue())) {
                        to2.b0(-1359963118);
                        f = p13.h(R.string.settings_voice_awareness_not_running_why, new Object[]{(String) j92.getValue()}, to2);
                        to2.r(false);
                    } else {
                        f = AT0.f(to2, -1359959838, R.string.settings_voice_awareness_not_running, to2, false);
                    }
                    to2.r(false);
                } else if (ordinal == 1) {
                    f = AT0.f(to2, -1359956640, R.string.settings_voice_awareness_listening, to2, false);
                } else if (ordinal == 2) {
                    f = AT0.f(to2, -1359953537, R.string.settings_voice_awareness_thinking, to2, false);
                } else if (ordinal == 3) {
                    f = AT0.f(to2, -1359950399, R.string.settings_voice_awareness_forwarding, to2, false);
                } else {
                    if (ordinal != 4) {
                        throw AbstractC5894mj.e(-1360156731, to2, false);
                    }
                    f = AT0.f(to2, -1359947199, R.string.settings_voice_awareness_suppressed, to2, false);
                }
                String str = f;
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                C7337sV c7337sV = (C7337sV) this.U.getValue();
                to2.b0(-1359940793);
                if (c7337sV == null) {
                    to = to2;
                    c9113zb1 = c9113zb13;
                } else {
                    AbstractC8216w03.a(to2, d.f(c9113zb13, 4));
                    String h = p13.h(R.string.settings_voice_awareness_last, new Object[]{c7337sV.d.toString(), String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.g)}, 1)), String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.h)}, 1)), c7337sV.c.toString(), c7337sV.p}, to2);
                    c1589Ph.a();
                    c9113zb1 = c9113zb13;
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                    to = to2;
                }
                to.r(false);
                AbstractC5106jZ2.g(null, to, 0);
                AbstractC5106jZ2.b(p13.g(R.string.settings_voice_awareness_sensitivity, to), null, to, 0, 2);
                float f2 = 8;
                AbstractC6617pc0.a(null, AbstractC3385ci.g(f2), null, 0, 0, null, AbstractC1416Np2.o(-981741865, to, new C5159jn(this.V, (AS) interfaceC7329sT, this.R, this.W, this.X, this.Y, this.Z, this.a0, this.b0)), to, 1572912, 61);
                float f3 = 4;
                C9113zb1 c9113zb14 = c9113zb1;
                String h2 = IB0.h(c9113zb14, f3, to, R.string.settings_voice_awareness_sensitivity_note, to);
                c1589Ph.a();
                TO to3 = to;
                AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to3, 0, 0, 65530);
                AbstractC8216w03.a(to3, d.f(c9113zb14, 14));
                AbstractC5106jZ2.b(p13.h(R.string.settings_voice_awareness_followup, new Object[]{AbstractC8195vw.f(this.W.h(), "s")}, to3), null, to3, 0, 2);
                AbstractC6617pc0.a(null, AbstractC3385ci.g(f2), null, 0, 0, null, AbstractC1416Np2.o(-23501298, to3, new C5159jn(this.W, (AS) interfaceC7329sT, this.R, this.V, this.X, this.Y, this.Z, this.a0, this.b0)), to3, 1572912, 61);
                String h3 = IB0.h(c9113zb14, f3, to3, R.string.settings_voice_awareness_followup_note, to3);
                c1589Ph.a();
                AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to3, 0, 0, 65530);
                AbstractC5106jZ2.g(null, to3, 0);
                int i = 0;
                AbstractC5106jZ2.l(p13.g(R.string.settings_voice_awareness_owner_only, to3), ((Boolean) this.X.getValue()).booleanValue(), new C6160nn(i, (AS) interfaceC7329sT, this.X, this.V, this.Y, this.Z, this.a0, this.b0, this.W, this.R), p13.g(R.string.settings_voice_awareness_owner_only_note, to3), null, false, "", to3, 1572864, 48);
                int i2 = 1;
                AbstractC5106jZ2.l(p13.g(R.string.settings_voice_awareness_mute_media, to3), ((Boolean) this.Y.getValue()).booleanValue(), new C6160nn(i2, (AS) interfaceC7329sT, this.Y, this.V, this.X, this.Z, this.a0, this.b0, this.W, this.R), p13.g(R.string.settings_voice_awareness_mute_media_note, to3), null, false, "", to3, 1572864, 48);
                String g3 = p13.g(R.string.settings_voice_awareness_ambient, to3);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Z;
                int i3 = 2;
                AbstractC5106jZ2.l(g3, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new C6160nn(i3, (AS) interfaceC7329sT, this.Z, this.V, this.X, this.Y, this.a0, this.b0, this.W, this.R), p13.g(R.string.settings_voice_awareness_ambient_note, to3), null, false, "", to3, 1572864, 48);
                to3.b0(-1359786278);
                boolean booleanValue3 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.a0;
                if (booleanValue3) {
                    c9113zb12 = c9113zb14;
                    int i4 = 3;
                    AbstractC5106jZ2.l(IB0.h(c9113zb12, 10, to3, R.string.settings_voice_awareness_cloud, to3), ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new C6160nn(i4, (AS) interfaceC7329sT, this.a0, this.V, this.X, this.Y, this.Z, this.b0, this.W, this.R), p13.g(R.string.settings_voice_awareness_cloud_note, to3), null, false, "", to3, 1572864, 48);
                    if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                        AbstractC5106jZ2.a(IB0.h(c9113zb12, f2, to3, R.string.settings_voice_awareness_cloud_warning, to3), null, EnumC2685Zv.O, to3, 384, 2);
                    }
                    r1 = 0;
                } else {
                    c9113zb12 = c9113zb14;
                    r1 = 0;
                }
                to3.r(r1);
                AbstractC5106jZ2.g(null, to3, r1);
                String g4 = p13.g(R.string.settings_voice_awareness_interjections, to3);
                boolean booleanValue4 = ((Boolean) this.b0.getValue()).booleanValue();
                int i5 = 4;
                AbstractC5106jZ2.l(g4, booleanValue4, new C6160nn(i5, (AS) interfaceC7329sT, this.b0, this.V, this.X, this.Y, this.Z, this.a0, this.W, this.R), p13.g(((Boolean) interfaceC1367Nd13.getValue()).booleanValue() ? R.string.settings_voice_awareness_interjections_note : R.string.settings_voice_awareness_interjections_needs, to3), null, false, "", to3, 1572864, 48);
                AbstractC5106jZ2.g(null, to3, 0);
                AbstractC5106jZ2.b(p13.g(R.string.settings_voice_awareness_tuning, to3), null, to3, 0, 2);
                String g5 = p13.g(R.string.settings_voice_awareness_tuning_note, to3);
                c1589Ph.a();
                C9113zb1 c9113zb15 = c9113zb12;
                AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to3, 0, 0, 65530);
                AbstractC8216w03.a(to3, d.f(c9113zb15, 6));
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
                int i6 = to3.P;
                InterfaceC3431ct1 n = to3.n();
                InterfaceC0216Cb1 h4 = CP0.h(to3, c9113zb15);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (!(to3.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to3.f0();
                if (to3.O) {
                    to3.m(c0995Jo0);
                } else {
                    to3.o0();
                }
                YQ2.c(to3, JO.f, b);
                YQ2.c(to3, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to3, i6, c6060nO);
                }
                YQ2.c(to3, JO.d, h4);
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.c0;
                boolean z = !((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
                AS as2 = (AS) interfaceC7329sT;
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.d0;
                C6675pq2 c6675pq2 = this.e0;
                Context context = this.f0;
                RX2.c(new C3155bn(as2, interfaceC1367Nd14, interfaceC1367Nd15, c6675pq2, context, this.V, this.W, this.X, this.Y), null, z, null, null, null, null, null, null, AbstractC1416Np2.o(-1192013741, to3, new C1689Qg(interfaceC1367Nd14, 1)), to3, 805306368, 506);
                C2663Zp1 c2663Zp1 = this.g0;
                RX2.c(new C1461Ob(as2, context, c6675pq2, c2663Zp1, interfaceC1367Nd15, 1), null, false, null, null, null, null, null, null, AbstractC1416Np2.o(-447870646, to3, new C4384gh(1, c2663Zp1)), to3, 805306368, 510);
                to3.r(true);
                C6675pq2 c6675pq22 = this.e0;
                Context context2 = this.f0;
                InterfaceC1367Nd1 interfaceC1367Nd16 = this.d0;
                RX2.c(new C6246o8((Object) as, (Object) c6675pq22, context2, interfaceC1367Nd16, 3), null, false, null, null, null, null, null, null, AbstractC9051zM.a, to3, 805306368, 510);
                if (!AbstractC2396Xa2.p((String) interfaceC1367Nd16.getValue())) {
                    String str2 = (String) AbstractC4244g8.i(c9113zb15, f3, to3, interfaceC1367Nd16);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to3, 0, 0, 65530);
                }
            } else {
                String h5 = IB0.h(c9113zb13, 8, to2, R.string.settings_voice_awareness_needs, to2);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(h5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                to2.r(false);
            }
        }
        return C0589Fq2.a;
    }
}
