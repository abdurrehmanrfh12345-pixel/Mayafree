package defpackage;

import java.util.List;

/* renamed from: bl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3148bl0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3148bl0(List list, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        super(1);
        this.O = i;
        this.P = list;
        this.Q = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                List list = this.P;
                ((C9024zF0) obj).p(list.size(), null, new C1457Oa(17, list), new C5802mM(new C2897al0(list, this.Q, 0), true, -1091073711));
                return C0589Fq2.a;
            case 1:
                List list2 = this.P;
                ((C9024zF0) obj).p(list2.size(), new C1457Oa(27, list2), new C1457Oa(28, list2), new C5802mM(new C2897al0(list2, this.Q, 2), true, -632812321));
                return C0589Fq2.a;
            case 2:
                List list3 = this.P;
                ((C9024zF0) obj).p(list3.size(), new C1457Oa(29, list3), new MR0(0, list3), new C5802mM(new C2897al0(list3, this.Q, 3), true, -632812321));
                return C0589Fq2.a;
            case 3:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                C9024zF0.o(c9024zF0, "title", AbstractC3806eO.a, 2);
                List list4 = this.P;
                int size = list4.size();
                C3076bT0 c3076bT0 = (C3076bT0) list4;
                c9024zF0.p(size, new MR0(28, c3076bT0), new MR0(29, c3076bT0), new C5802mM(new C2897al0(c3076bT0, this.Q, 5), true, -632812321));
                return C0589Fq2.a;
            default:
                List list5 = this.P;
                ((C9024zF0) obj).p(list5.size(), null, new C6441ou2(1, list5), new C5802mM(new C2897al0(list5, this.Q, 6), true, -632812321));
                return C0589Fq2.a;
        }
    }
}
