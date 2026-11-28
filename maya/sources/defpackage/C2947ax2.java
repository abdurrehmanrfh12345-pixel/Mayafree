package defpackage;

import com.getmaya.android.R;

/* renamed from: ax2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2947ax2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2947ax2(C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2947ax2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2947ax2(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        while (((Boolean) this.T.getValue()).booleanValue()) {
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            C1964Sw2 j = C2172Uw2.j();
            boolean z = j.d;
            C6675pq2 c6675pq2 = this.S;
            if (z) {
                String str = j.a;
                boolean b = TX2.b(str, "Unknown");
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
                float f = j.c;
                if (!b) {
                    String str2 = j.b;
                    if (!TX2.b(str2, "unknown")) {
                        if (f < AS2.e(interfaceC1367Nd12)) {
                            float f2 = 100;
                            a = c6675pq2.a(new Object[]{str, AS2.h(c6675pq2, str2), String.valueOf((int) (f * f2)), String.valueOf((int) (((Number) interfaceC1367Nd1.getValue()).floatValue() * f2))}, R.string.settings_voice_guardian_live_held);
                        } else {
                            a = c6675pq2.a(new Object[]{str, AS2.h(c6675pq2, str2), String.valueOf((int) (f * 100))}, R.string.settings_voice_guardian_live_match);
                        }
                    }
                }
                float f3 = 100;
                a = c6675pq2.a(new Object[]{String.valueOf((int) (f * f3)), String.valueOf((int) (AS2.e(interfaceC1367Nd12) * f3)), String.valueOf((int) (((Number) interfaceC1367Nd1.getValue()).floatValue() * f3))}, R.string.settings_voice_guardian_live_unknown);
            } else {
                a = c6675pq2.a(new Object[0], R.string.settings_voice_guardian_live_none);
            }
            this.W.setValue(a);
            this.R = 1;
            if (AbstractC4040fJ2.d(700L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
