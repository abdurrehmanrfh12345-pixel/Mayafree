package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: Gt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0704Gt1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C4561hO1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ J92 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0704Gt1(boolean z, C4561hO1 c4561hO1, long j, C2945ax0 c2945ax0) {
        super(1);
        this.O = z;
        this.P = c4561hO1;
        this.Q = j;
        this.R = c2945ax0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float floatValue = ((Number) this.R.getValue()).floatValue() * (this.O ? 1.0f : 0.62f);
        C4561hO1 c4561hO1 = this.P;
        c4561hO1.getClass();
        float d = C5716m02.d(interfaceC2712a10.d());
        float b = C5716m02.b(interfaceC2712a10.d());
        float min = Math.min(d, b);
        Iterator it = c4561hO1.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            long j = this.Q;
            int i = 0;
            if (!hasNext) {
                for (C4310gO1 c4310gO1 : c4561hO1.a) {
                    long a = HO2.a(C7891ui1.e(c4310gO1.a) * d, C7891ui1.f(c4310gO1.a) * b);
                    float f = c4310gO1.b * min;
                    interfaceC2712a10.D(ZK.b(0.095f * floatValue, j), f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(min * 0.0025f, 0.0f, 0, 0, null, 30), null, 3);
                    interfaceC2712a10.D(ZK.b(0.06f * floatValue, j), f * 0.82f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(min * 0.0018f, 0.0f, 0, 0, null, 30), null, 3);
                    int i2 = 0;
                    while (true) {
                        int i3 = c4310gO1.c;
                        if (i2 < i3) {
                            float f2 = ((i2 / i3) * 6.2831855f) + c4310gO1.d;
                            float f3 = 0.88f * f;
                            float f4 = 0.99f * f;
                            double d2 = f2;
                            interfaceC2712a10.w(ZK.b(0.115f * floatValue, j), HO2.a((((float) Math.cos(d2)) * f3) + C7891ui1.e(a), (((float) Math.sin(d2)) * f3) + C7891ui1.f(a)), HO2.a((((float) Math.cos(d2)) * f4) + C7891ui1.e(a), (((float) Math.sin(d2)) * f4) + C7891ui1.f(a)), min * 0.0022f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                            i2++;
                            j = j;
                            floatValue = floatValue;
                            d = d;
                            c4310gO1 = c4310gO1;
                        }
                    }
                }
                return C0589Fq2.a;
            }
            List list = (List) it.next();
            C0526Fb a2 = TS2.a();
            for (Object obj2 : list) {
                int i4 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                long j2 = ((C7891ui1) obj2).a;
                float e = C7891ui1.e(j2) * d;
                float f5 = C7891ui1.f(j2) * b;
                if (i == 0) {
                    a2.i(e, f5);
                } else {
                    a2.h(e, f5);
                }
                i = i4;
            }
            InterfaceC2712a10.O(interfaceC2712a10, a2, ZK.b(0.085f * floatValue, j), new C2500Ya2(min * 0.012f, 0.0f, 0, 0, null, 30), 52);
            InterfaceC2712a10.O(interfaceC2712a10, a2, ZK.b(0.17f * floatValue, j), new C2500Ya2(min * 0.0035f, 0.0f, 0, 0, null, 30), 52);
        }
    }
}
