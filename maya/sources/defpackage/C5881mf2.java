package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: mf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5881mf2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ InterfaceC1153Lb2 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ SG1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC1063Kf0 U;
    public final /* synthetic */ List V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5881mf2(ArrayList arrayList, InterfaceC1153Lb2 interfaceC1153Lb2, InterfaceC0959Jf0 interfaceC0959Jf0, SG1 sg1, long j, int i, InterfaceC1063Kf0 interfaceC1063Kf0, ArrayList arrayList2, int i2) {
        super(1);
        this.O = arrayList;
        this.P = interfaceC1153Lb2;
        this.Q = interfaceC0959Jf0;
        this.R = sg1;
        this.S = j;
        this.T = i;
        this.U = interfaceC1063Kf0;
        this.V = arrayList2;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        List list = this.O;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC8443wv1.f(abstractC8443wv1, (AbstractC8693xv1) list.get(i2), this.R.N * i2, 0);
        }
        EnumC6631pf2 enumC6631pf2 = EnumC6631pf2.O;
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.Q;
        InterfaceC1153Lb2 interfaceC1153Lb2 = this.P;
        List c0 = interfaceC1153Lb2.c0(enumC6631pf2, interfaceC0959Jf0);
        int size2 = c0.size();
        int i3 = 0;
        while (true) {
            i = this.T;
            if (i3 >= size2) {
                break;
            }
            AbstractC8693xv1 b = ((F61) c0.get(i3)).b(JQ.b(this.S, 0, 0, 0, 0, 11));
            AbstractC8443wv1.f(abstractC8443wv1, b, 0, i - b.O);
            i3++;
        }
        List c02 = interfaceC1153Lb2.c0(EnumC6631pf2.P, new C5802mM(new C4880if2(this.U, (ArrayList) this.V, 1), true, 1621992604));
        int size3 = c02.size();
        for (int i4 = 0; i4 < size3; i4++) {
            F61 f61 = (F61) c02.get(i4);
            int i5 = this.W;
            if (i5 < 0 || i < 0) {
                DX2.b("width(" + i5 + ") and height(" + i + ") must be >= 0");
                throw null;
            }
            AbstractC8443wv1.f(abstractC8443wv1, f61.b(I03.j(i5, i5, i, i)), 0, 0);
        }
        return C0589Fq2.a;
    }
}
