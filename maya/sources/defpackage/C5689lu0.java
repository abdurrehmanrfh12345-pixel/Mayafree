package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: lu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5689lu0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5689lu0(InterfaceC1367Nd1 interfaceC1367Nd1, int i, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd12, int i2) {
        super(1);
        this.O = i2;
        this.P = interfaceC1367Nd1;
        this.Q = i;
        this.R = iw1;
        this.S = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C5188ju0 c5188ju0 = (C5188ju0) obj;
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
                    C5188ju0 c5188ju02 = (C5188ju0) obj2;
                    if (i == this.Q) {
                        c5188ju02 = c5188ju0;
                    }
                    arrayList.add(c5188ju02);
                    i = i2;
                }
                AbstractC4590hV2.e(this.R, interfaceC1367Nd1, arrayList);
                this.S.setValue(null);
                return C0589Fq2.a;
            default:
                C4363gb2 c4363gb2 = (C4363gb2) obj;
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
                    C4363gb2 c4363gb22 = (C4363gb2) obj3;
                    if (i3 == this.Q) {
                        c4363gb22 = c4363gb2;
                    }
                    arrayList2.add(c4363gb22);
                    i3 = i4;
                }
                AbstractC4508hB0.f(this.R, interfaceC1367Nd12, arrayList2);
                this.S.setValue(null);
                return C0589Fq2.a;
        }
    }
}
