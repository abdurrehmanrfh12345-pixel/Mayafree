package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: nu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6189nu0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ IW1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6189nu0(int i, int i2, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1) {
        super(0);
        this.O = i2;
        this.P = i;
        this.Q = interfaceC1367Nd1;
        this.R = iw1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                int i = this.P;
                if (i > 0) {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    ArrayList arrayList = new ArrayList((List) interfaceC1367Nd1.getValue());
                    arrayList.add(i - 1, arrayList.remove(i));
                    AbstractC4590hV2.e(this.R, interfaceC1367Nd1, arrayList);
                }
                return C0589Fq2.a;
            case 1:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                int l = TK.l((List) interfaceC1367Nd12.getValue());
                int i2 = this.P;
                if (i2 < l) {
                    ArrayList arrayList2 = new ArrayList((List) interfaceC1367Nd12.getValue());
                    arrayList2.add(i2 + 1, arrayList2.remove(i2));
                    AbstractC4590hV2.e(this.R, interfaceC1367Nd12, arrayList2);
                }
                return C0589Fq2.a;
            case 2:
                int i3 = this.P;
                if (i3 > 0) {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
                    ArrayList arrayList3 = new ArrayList((List) interfaceC1367Nd13.getValue());
                    arrayList3.add(i3 - 1, arrayList3.remove(i3));
                    AbstractC4508hB0.f(this.R, interfaceC1367Nd13, arrayList3);
                }
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.Q;
                int l2 = TK.l((List) interfaceC1367Nd14.getValue());
                int i4 = this.P;
                if (i4 < l2) {
                    ArrayList arrayList4 = new ArrayList((List) interfaceC1367Nd14.getValue());
                    arrayList4.add(i4 + 1, arrayList4.remove(i4));
                    AbstractC4508hB0.f(this.R, interfaceC1367Nd14, arrayList4);
                }
                return C0589Fq2.a;
        }
    }
}
