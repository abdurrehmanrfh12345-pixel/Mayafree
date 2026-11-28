package defpackage;

import java.util.ArrayList;

/* renamed from: Na0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1354Na0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ ArrayList P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1354Na0(ArrayList arrayList, int i) {
        super(1);
        this.O = i;
        this.P = arrayList;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.add((String) obj);
                return C0589Fq2.a;
            case 1:
                String str = (String) obj;
                ArrayList arrayList = this.P;
                synchronized (arrayList) {
                    arrayList.add(str);
                }
                return C0589Fq2.a;
            case 2:
                String str2 = (String) obj;
                if (str2.length() != 0) {
                    int K = AbstractC1564Pa2.K(str2, '\t', 0, false, 6);
                    int i = K + 1;
                    int K2 = AbstractC1564Pa2.K(str2, '\t', i, false, 4);
                    if (K >= 0 && K2 >= 0) {
                        this.P.add(new C1727Qp1(str2.substring(K2 + 1), Double.valueOf(Double.parseDouble(str2.substring(i, K2)))));
                    }
                }
                return C0589Fq2.a;
            default:
                TE1 te1 = (TE1) obj;
                ArrayList arrayList2 = this.P;
                synchronized (arrayList2) {
                    arrayList2.add(te1);
                }
                return C0589Fq2.a;
        }
    }
}
