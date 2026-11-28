package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Vw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2276Vw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1727Qp1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C6986r52 T;
    public final /* synthetic */ C6986r52 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2276Vw2(C1727Qp1 c1727Qp1, Context context, C6986r52 c6986r52, C6986r52 c6986r522, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.R = c1727Qp1;
        this.S = context;
        this.T = c6986r52;
        this.U = c6986r522;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2276Vw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2276Vw2(this.R, this.S, this.T, this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C1727Qp1 c1727Qp1;
        int ordinal;
        Object c7148rk0;
        LX2.c(obj);
        C1727Qp1 c1727Qp12 = this.R;
        C6986r52 c6986r52 = this.U;
        C6986r52 c6986r522 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        Context context = this.S;
        if (c1727Qp12 == null) {
            List list = AbstractC8898yk0.a;
            String obj2 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
            String str = (String) interfaceC1367Nd1.getValue();
            AbstractC5463l0 abstractC5463l0 = c6986r522.h().c;
            AbstractC5463l0<float[]> abstractC5463l02 = c6986r52.h().c;
            I72 g = I72.g.g(context);
            if (g == null) {
                return new C7148rk0("Speaker model nahi mila.");
            }
            if (abstractC5463l0.isEmpty()) {
                return new C7148rk0("Koi acchi recording nahi mili.");
            }
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            C2172Uw2.g(obj2);
            C1727Qp1 o = C2172Uw2.o(obj2, str, abstractC5463l0, g.d, 0.4f, "");
            String str2 = (String) o.N;
            String str3 = (String) o.O;
            for (float[] fArr : abstractC5463l02) {
                C2172Uw2 c2172Uw22 = C2172Uw2.a;
                C2172Uw2.R(str2, fArr);
            }
            C2172Uw2 c2172Uw23 = C2172Uw2.a;
            if (!C2172Uw2.z()) {
                C2172Uw2.U(true);
            }
            return new C7398sk0(str2, str3);
        }
        List list2 = AbstractC8898yk0.a;
        String obj3 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
        String str4 = (String) interfaceC1367Nd1.getValue();
        AbstractC5463l0 abstractC5463l03 = c6986r522.h().c;
        AbstractC5463l0<float[]> abstractC5463l04 = c6986r52.h().c;
        I72 g2 = I72.g.g(context);
        if (g2 == null) {
            return new C7148rk0("Speaker model nahi mila.");
        }
        if (abstractC5463l03.isEmpty()) {
            return new C7148rk0("Koi acchi recording nahi mili.");
        }
        C2172Uw2 c2172Uw24 = C2172Uw2.a;
        String G = C2172Uw2.G(obj3);
        I72 e = G != null ? H72.e(context, G) : null;
        String str5 = g2.d;
        if (e != null) {
            String str6 = e.d;
            if (!TX2.b(str6, str5) && (true ^ abstractC5463l04.isEmpty())) {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it = abstractC5463l04.iterator();
                while (it.hasNext()) {
                    float[] e2 = e.e((float[]) it.next());
                    if (e2 != null) {
                        arrayList.add(e2);
                    }
                }
                c1727Qp1 = new C1727Qp1(arrayList, str6);
                C1727Qp1 b = C2172Uw2.a.b(obj3, str4, (String) c1727Qp1.O, (List) c1727Qp1.N);
                EnumC1652Pw2 enumC1652Pw2 = (EnumC1652Pw2) b.N;
                String str7 = (String) b.O;
                ordinal = enumC1652Pw2.ordinal();
                if (ordinal != 2) {
                    c7148rk0 = new C7148rk0(AbstractC1815Rl1.g("These takes don't sound like the voice saved as '", str7, "'. Nothing was changed — if it's you, record your voice again from the start instead."));
                } else {
                    if (ordinal == 3) {
                        return new C7148rk0("Koi acchi recording nahi mili.");
                    }
                    for (float[] fArr2 : abstractC5463l04) {
                        C2172Uw2 c2172Uw25 = C2172Uw2.a;
                        C2172Uw2.R(str7, fArr2);
                    }
                    C2172Uw2 c2172Uw26 = C2172Uw2.a;
                    C2172Uw2.E();
                    c7148rk0 = new C7398sk0(str7, str4);
                }
                return c7148rk0;
            }
        }
        c1727Qp1 = new C1727Qp1(abstractC5463l03, str5);
        C1727Qp1 b2 = C2172Uw2.a.b(obj3, str4, (String) c1727Qp1.O, (List) c1727Qp1.N);
        EnumC1652Pw2 enumC1652Pw22 = (EnumC1652Pw2) b2.N;
        String str72 = (String) b2.O;
        ordinal = enumC1652Pw22.ordinal();
        if (ordinal != 2) {
        }
        return c7148rk0;
    }
}
