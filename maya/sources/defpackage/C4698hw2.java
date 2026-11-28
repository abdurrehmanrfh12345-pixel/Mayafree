package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* renamed from: hw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4698hw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C6675pq2 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ IW1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC0439Ef0 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC7329sT f0;
    public final /* synthetic */ InterfaceC1367Nd1 g0;
    public final /* synthetic */ InterfaceC1367Nd1 h0;
    public final /* synthetic */ InterfaceC1367Nd1 i0;
    public final /* synthetic */ InterfaceC1367Nd1 j0;
    public final /* synthetic */ InterfaceC1367Nd1 k0;
    public final /* synthetic */ C3233c6 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4698hw2(Context context, String str, C6675pq2 c6675pq2, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd16, AS as, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, C3233c6 c3233c6, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = str;
        this.V = c6675pq2;
        this.W = z;
        this.X = interfaceC1367Nd1;
        this.Y = iw1;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
        this.b0 = interfaceC1367Nd14;
        this.c0 = interfaceC1367Nd15;
        this.d0 = c3417cq;
        this.e0 = interfaceC1367Nd16;
        this.f0 = as;
        this.g0 = interfaceC1367Nd17;
        this.h0 = interfaceC1367Nd18;
        this.i0 = interfaceC1367Nd19;
        this.j0 = interfaceC1367Nd110;
        this.k0 = interfaceC1367Nd111;
        this.l0 = c3233c6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4698hw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4698hw2 c4698hw2 = new C4698hw2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (C3417cq) this.d0, this.e0, (AS) this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, cs);
        c4698hw2.S = obj;
        return c4698hw2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        AbstractC0382Dr abstractC0382Dr;
        Object obj2;
        Object h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0174Br c0174Br = C0174Br.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.a0;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Z;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.X;
        Context context = this.T;
        C6675pq2 c6675pq2 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.c0;
        InterfaceC1367Nd1 interfaceC1367Nd15 = this.b0;
        String str = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.S = (InterfaceC7329sT) this.S;
                this.R = 1;
                h = KX2.h(AbstractC7349sY.b, new C0590Fr(null, context, str), this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                h = obj;
            }
            abstractC0382Dr = (AbstractC0382Dr) h;
        } catch (CancellationException e) {
            ArrayList arrayList = AbstractC1444Nw2.a;
            interfaceC1367Nd13.setValue(Boolean.FALSE);
            IW1 iw1 = this.Y;
            try {
                String E = iw1.E("agentic_llm_key_hint");
                String str2 = E;
                if (E == null) {
                    str2 = "";
                }
                int length = str2.length();
                obj2 = str2;
                if (length == 0) {
                    String E2 = iw1.E("agentic_llm_api_key");
                    if (E2 == null) {
                        E2 = "";
                    }
                    obj2 = AbstractC1564Pa2.q0(4, E2);
                }
            } catch (Throwable th) {
                obj2 = new RK1(th);
            }
            boolean z = obj2 instanceof RK1;
            Object obj3 = obj2;
            if (z) {
                obj3 = "";
            }
            String str3 = (String) obj3;
            if (str3.length() <= 0 || !str3.equals(AbstractC1564Pa2.q0(4, AbstractC1564Pa2.s0(str).toString()))) {
                interfaceC1367Nd14.setValue(c6675pq2.a(new Object[0], R.string.settings_voice_brain_save_cancelled));
                throw e;
            }
            interfaceC1367Nd12.setValue(str3);
            interfaceC1367Nd1.setValue("");
            AbstractC1444Nw2.k(interfaceC1367Nd15, true);
            throw e;
        } catch (Exception unused) {
            abstractC0382Dr = c0174Br;
        }
        ArrayList arrayList2 = AbstractC1444Nw2.a;
        interfaceC1367Nd13.setValue(Boolean.FALSE);
        boolean b = TX2.b(abstractC0382Dr, C0174Br.b);
        InterfaceC1367Nd1 interfaceC1367Nd16 = this.e0;
        if (b) {
            interfaceC1367Nd12.setValue(AbstractC1564Pa2.q0(4, AbstractC1564Pa2.s0(str).toString()));
            interfaceC1367Nd1.setValue("");
            AbstractC1444Nw2.k(interfaceC1367Nd15, true);
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.d0;
            AbstractC1444Nw2.g(interfaceC0439Ef0, context, interfaceC1367Nd16);
            InterfaceC7329sT interfaceC7329sT = this.f0;
            boolean z2 = this.W;
            if (z2) {
                AbstractC1444Nw2.i((AS) interfaceC7329sT, this.g0, this.h0, this.V, this.Y, this.T, this.a0, this.i0, this.j0, this.e0, false);
            } else {
                String obj4 = AbstractC1564Pa2.s0(str).toString();
                AbstractC1444Nw2.h(z2, (AS) interfaceC7329sT, this.i0, this.k0, this.l0, this.T, this.a0, (C3417cq) interfaceC0439Ef0, this.e0, obj4);
            }
        } else if (abstractC0382Dr instanceof C0278Cr) {
            AbstractC1444Nw2.k(interfaceC1367Nd15, false);
            C0278Cr c0278Cr = (C0278Cr) abstractC0382Dr;
            interfaceC1367Nd14.setValue(c6675pq2.a(new Object[]{AbstractC1444Nw2.p(c6675pq2, C0767Hj0.T(c0278Cr.a), c0278Cr.a, null)}, R.string.settings_voice_brain_not_saved));
            interfaceC1367Nd16.setValue(Integer.valueOf(((Number) interfaceC1367Nd16.getValue()).intValue() + 1));
        } else if (TX2.b(abstractC0382Dr, c0174Br)) {
            AbstractC1444Nw2.k(interfaceC1367Nd15, false);
            interfaceC1367Nd14.setValue(c6675pq2.a(new Object[0], R.string.settings_voice_brain_save_failed));
        }
        return C0589Fq2.a;
    }
}
