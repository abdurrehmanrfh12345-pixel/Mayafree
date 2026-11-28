package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: nf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6131nf2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC1063Kf0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6131nf2(C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, int i) {
        super(2);
        this.O = i;
        this.P = c5802mM;
        this.Q = interfaceC0959Jf0;
        this.R = interfaceC1063Kf0;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, SG1] */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                InterfaceC1153Lb2 interfaceC1153Lb2 = (InterfaceC1153Lb2) obj;
                long j = ((JQ) obj2).a;
                int i = JQ.i(j);
                List c0 = interfaceC1153Lb2.c0(EnumC6631pf2.N, this.P);
                int size = c0.size();
                ?? obj3 = new Object();
                if (size > 0) {
                    obj3.N = i / size;
                }
                Integer num = 0;
                int size2 = c0.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    num = Integer.valueOf(Math.max(((F61) c0.get(i2)).e(obj3.N), num.intValue()));
                }
                int intValue = num.intValue();
                ArrayList arrayList = new ArrayList(c0.size());
                int size3 = c0.size();
                int i3 = 0;
                while (i3 < size3) {
                    F61 f61 = (F61) c0.get(i3);
                    int i4 = obj3.N;
                    arrayList.add(f61.b(JQ.a(i4, i4, intValue, intValue)));
                    i3++;
                    i = i;
                }
                int i5 = i;
                ArrayList arrayList2 = new ArrayList(size);
                for (int i6 = 0; i6 < size; i6++) {
                    LZ lz = new LZ(interfaceC1153Lb2.y0(Math.min(((F61) c0.get(i6)).d0(intValue), obj3.N)) - (AbstractC3376cf2.c * 2));
                    LZ lz2 = new LZ(24);
                    if (lz.compareTo(lz2) < 0) {
                        lz = lz2;
                    }
                    arrayList2.add(new C3627df2(interfaceC1153Lb2.y0(obj3.N) * i6, interfaceC1153Lb2.y0(obj3.N), lz.N));
                }
                return interfaceC1153Lb2.o(i5, intValue, I30.N, new C5881mf2(arrayList, interfaceC1153Lb2, this.Q, obj3, j, intValue, this.R, arrayList2, i5));
            default:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
                    boolean g = to.g(interfaceC0959Jf0);
                    InterfaceC0959Jf0 interfaceC0959Jf02 = this.Q;
                    boolean g2 = g | to.g(interfaceC0959Jf02);
                    InterfaceC1063Kf0 interfaceC1063Kf0 = this.R;
                    boolean g3 = g2 | to.g(interfaceC1063Kf0);
                    Object Q = to.Q();
                    if (g3 || Q == OO.a) {
                        Q = new C6131nf2((C5802mM) interfaceC0959Jf0, interfaceC0959Jf02, interfaceC1063Kf0, 0);
                        to.l0(Q);
                    }
                    BP2.c(d, (InterfaceC0959Jf0) Q, to, 6, 0);
                }
                return C0589Fq2.a;
        }
    }
}
