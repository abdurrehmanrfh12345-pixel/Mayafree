package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Kw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1133Kw2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1133Kw2(boolean z, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, boolean z2, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.O = z;
        this.P = context;
        this.Q = interfaceC1367Nd1;
        this.R = z2;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_voice_engine_normal, to);
            boolean z = this.O;
            AbstractC5106jZ2.f(g, null, !z, new C0925Iw2(z, this.P, this.Q, 1), null, false, null, null, false, null, "voice_engine.mode", to, 48, 6, 1008);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 6;
            String g2 = AT0.g(c9113zb1, f, to, R.string.settings_voice_engine_agentic, to);
            Context context = this.P;
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
            boolean z2 = this.R;
            boolean z3 = this.O;
            AbstractC5106jZ2.f(g2, null, z3, new C1029Jw2(z2, z3, this.S, context, interfaceC1367Nd1, 1), null, false, null, null, false, null, "voice_engine.agentic", to, 48, 6, 1008);
            AbstractC4817iP2.a(EnumC8263wC1.Q, p13.g(R.string.settings_voice_engine_agentic_title, to), null, to, 6);
            if (((Boolean) ((InterfaceC1367Nd1) this.T).getValue()).booleanValue()) {
                String g3 = AT0.g(c9113zb1, f, to, R.string.settings_voice_common_switching, to);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            }
        }
        return C0589Fq2.a;
    }
}
