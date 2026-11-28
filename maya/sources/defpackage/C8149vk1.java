package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: vk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8149vk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0460Ek1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8149vk1(C0460Ek1 c0460Ek1, long j, long j2, ArrayList arrayList, CS cs) {
        super(2, cs);
        this.T = c0460Ek1;
        this.U = j;
        this.V = j2;
        this.W = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8149vk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8149vk1 c8149vk1 = new C8149vk1(this.T, this.U, this.V, (ArrayList) this.W, cs);
        c8149vk1.S = obj;
        return c8149vk1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object b;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                List list = this.W;
                this.R = 1;
                b = LU2.b((ArrayList) list, this);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                b = obj;
            }
            rk1 = (List) b;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        List list2 = (List) rk1;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (list2 == null) {
            return c0589Fq2;
        }
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!(((AbstractC4247g82) it.next()) instanceof C3495d82)) {
                    return c0589Fq2;
                }
            }
        }
        long longValue = ((Number) this.T.i.a()).longValue() - this.U;
        double d = this.T.r;
        C0460Ek1 c0460Ek1 = this.T;
        long j = this.V;
        if (j > 0 && longValue > 0) {
            d = BU2.j((BU2.j(longValue / j, 0.6d, 4.0d) * 0.3d) + (d * 0.7d), 0.6d, 4.0d);
        }
        c0460Ek1.r = d;
        C0460Ek1 c0460Ek12 = this.T;
        InterfaceC0543Ff0 interfaceC0543Ff0 = c0460Ek12.j;
        long j2 = this.V;
        String format = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{new Double(c0460Ek12.r)}, 1));
        StringBuilder f = AbstractC8232w42.f(j2, "TTS hunter-ondevice pace predicted_ms=", " took_ms=");
        f.append(longValue);
        f.append(" factor=");
        f.append(format);
        interfaceC0543Ff0.l(f.toString());
        return c0589Fq2;
    }
}
