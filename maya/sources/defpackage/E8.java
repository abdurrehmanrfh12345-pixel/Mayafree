package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class E8 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ K61 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E8(ArrayList arrayList, K61 k61, float f, int i, ArrayList arrayList2) {
        super(1);
        this.O = arrayList;
        this.P = k61;
        this.Q = f;
        this.R = i;
        this.S = arrayList2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        K61 k61;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        List list = this.O;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List list2 = (List) list.get(i);
            int size2 = list2.size();
            int[] iArr = new int[size2];
            int i2 = 0;
            while (true) {
                k61 = this.P;
                if (i2 >= size2) {
                    break;
                }
                iArr[i2] = ((AbstractC8693xv1) list2.get(i2)).N + (i2 < TK.l(list2) ? k61.T(this.Q) : 0);
                i2++;
            }
            C1779Rc1 c1779Rc1 = AbstractC3385ci.b;
            int[] iArr2 = new int[size2];
            for (int i3 = 0; i3 < size2; i3++) {
                iArr2[i3] = 0;
            }
            c1779Rc1.i(k61, this.R, iArr, k61.getLayoutDirection(), iArr2);
            int size3 = list2.size();
            for (int i4 = 0; i4 < size3; i4++) {
                AbstractC8443wv1.d(abstractC8443wv1, (AbstractC8693xv1) list2.get(i4), iArr2[i4], ((Number) this.S.get(i)).intValue());
            }
        }
        return C0589Fq2.a;
    }
}
