package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: wA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8253wA extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3299cM1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ KY1 T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8253wA(C3299cM1 c3299cM1, String str, KY1 ky1, boolean z, CS cs) {
        super(2, cs);
        this.R = c3299cM1;
        this.S = str;
        this.T = ky1;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8253wA) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8253wA(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int b;
        LX2.c(obj);
        C3299cM1 c3299cM1 = this.R;
        String str = this.S;
        boolean z = this.U;
        if (z) {
            b = ZY2.b(c3299cM1, str);
            if (b == 0) {
                b = c3299cM1.d() ? 8 : 0;
            }
        } else {
            b = ZY2.b(c3299cM1, str);
        }
        if (b != 0) {
            return new UA(b);
        }
        String j = c3299cM1.j(str);
        C0740Hc1 c0740Hc1 = null;
        String obj2 = j != null ? AbstractC1564Pa2.s0(j).toString() : null;
        Integer num = TX2.b(obj2, "0") ? 0 : TX2.b(obj2, "1") ? 1 : null;
        if (num == null) {
            return new UA(2);
        }
        int intValue = num.intValue();
        WA e = ZY2.e(c3299cM1.a, c3299cM1.g);
        if (!e.b) {
            return new UA(7);
        }
        C6758qB c6758qB = e.a;
        int i = 3;
        if (c6758qB.b()) {
            return new UA(3);
        }
        if (c6758qB.f != intValue) {
            return new UA(4);
        }
        List list = C3504dB.a;
        KY1 ky1 = this.T;
        AbstractC3253cB a = C3504dB.a(c6758qB, intValue, ky1, true);
        if (a instanceof C2752aB) {
            C2752aB c2752aB = (C2752aB) a;
            int i2 = c3299cM1.f + 1;
            String jSONObject = new JSONObject().put("x", ky1.a).put("angle", ky1.b).put("power", ky1.c).toString();
            C6758qB c6758qB2 = c2752aB.a;
            String c = c6758qB2.c();
            int i3 = c6758qB2.g;
            if (i3 >= 0) {
                c0740Hc1 = new C0740Hc1(i3 == 1 ? "1" : "0", "pocketed");
            }
            return new TA(c3299cM1.a, i2, jSONObject, c, c0740Hc1, c6758qB2.f == 1 ? "1" : "0", c2752aB, z);
        }
        if (!(a instanceof C3003bB)) {
            throw new RuntimeException();
        }
        int C = AbstractC8195vw.C(((C3003bB) a).a);
        if (C != 0) {
            if (C == 1) {
                i = 4;
            } else if (C == 2) {
                i = 6;
            } else {
                if (C != 3) {
                    throw new RuntimeException();
                }
                i = 5;
            }
        }
        return new UA(i);
    }
}
