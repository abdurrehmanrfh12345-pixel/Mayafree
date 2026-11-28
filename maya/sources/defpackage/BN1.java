package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class BN1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ List P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ C9159zn S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ OD2 V;
    public final /* synthetic */ InterfaceC1153Lb2 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Integer Z;
    public final /* synthetic */ List a0;
    public final /* synthetic */ Integer b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BN1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, C9159zn c9159zn, int i, int i2, OD2 od2, InterfaceC1153Lb2 interfaceC1153Lb2, int i3, int i4, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.O = arrayList;
        this.P = arrayList2;
        this.Q = arrayList3;
        this.R = arrayList4;
        this.S = c9159zn;
        this.T = i;
        this.U = i2;
        this.V = od2;
        this.W = interfaceC1153Lb2;
        this.X = i3;
        this.Y = i4;
        this.Z = num;
        this.a0 = arrayList5;
        this.b0 = num2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        List list = this.O;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC8443wv1.d(abstractC8443wv1, (AbstractC8693xv1) list.get(i2), 0, 0);
        }
        List list2 = this.P;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            AbstractC8443wv1.d(abstractC8443wv1, (AbstractC8693xv1) list2.get(i3), 0, 0);
        }
        List list3 = this.Q;
        int size3 = list3.size();
        int i4 = 0;
        while (true) {
            i = this.X;
            if (i4 >= size3) {
                break;
            }
            AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list3.get(i4);
            int i5 = (this.T - this.U) / 2;
            InterfaceC1153Lb2 interfaceC1153Lb2 = this.W;
            AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv1, this.V.d(interfaceC1153Lb2, interfaceC1153Lb2.getLayoutDirection()) + i5, i - this.Y);
            i4++;
        }
        List list4 = this.R;
        int size4 = list4.size();
        for (int i6 = 0; i6 < size4; i6++) {
            AbstractC8693xv1 abstractC8693xv12 = (AbstractC8693xv1) list4.get(i6);
            Integer num = this.Z;
            AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv12, 0, i - (num != null ? num.intValue() : 0));
        }
        C9159zn c9159zn = this.S;
        if (c9159zn != null) {
            List list5 = this.a0;
            int size5 = list5.size();
            for (int i7 = 0; i7 < size5; i7++) {
                AbstractC8443wv1.d(abstractC8443wv1, (AbstractC8693xv1) list5.get(i7), c9159zn.a, i - this.b0.intValue());
            }
        }
        return C0589Fq2.a;
    }
}
