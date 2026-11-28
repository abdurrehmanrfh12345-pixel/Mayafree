package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: mu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5939mu0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ IW1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5939mu0(int i, int i2, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1) {
        super(1);
        this.O = i2;
        this.P = interfaceC1367Nd1;
        this.Q = i;
        this.R = iw1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                List list = (List) interfaceC1367Nd1.getValue();
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    C5188ju0 c5188ju0 = (C5188ju0) obj2;
                    if (i == this.Q) {
                        c5188ju0 = new C5188ju0(c5188ju0.a, c5188ju0.b, c5188ju0.c, c5188ju0.d, c5188ju0.e, c5188ju0.f, booleanValue);
                    }
                    arrayList.add(c5188ju0);
                    i = i2;
                }
                AbstractC4590hV2.e(this.R, interfaceC1367Nd1, arrayList);
                return C0589Fq2.a;
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                List list2 = (List) interfaceC1367Nd12.getValue();
                ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
                int i3 = 0;
                for (Object obj3 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        TK.s();
                        throw null;
                    }
                    C4363gb2 c4363gb2 = (C4363gb2) obj3;
                    if (i3 == this.Q) {
                        c4363gb2 = new C4363gb2(c4363gb2.a, c4363gb2.b, c4363gb2.c, c4363gb2.d, c4363gb2.e, c4363gb2.f, booleanValue2);
                    }
                    arrayList2.add(c4363gb2);
                    i3 = i4;
                }
                AbstractC4508hB0.f(this.R, interfaceC1367Nd12, arrayList2);
                return C0589Fq2.a;
        }
    }
}
