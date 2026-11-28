package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: jf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5130jf2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC1153Lb2 Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ C8569xQ1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ InterfaceC1063Kf0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5130jf2(int i, ArrayList arrayList, InterfaceC1153Lb2 interfaceC1153Lb2, InterfaceC0959Jf0 interfaceC0959Jf0, C8569xQ1 c8569xQ1, int i2, ArrayList arrayList2, long j, int i3, int i4, InterfaceC1063Kf0 interfaceC1063Kf0) {
        super(1);
        this.O = i;
        this.P = arrayList;
        this.Q = interfaceC1153Lb2;
        this.R = interfaceC0959Jf0;
        this.S = c8569xQ1;
        this.T = i2;
        this.U = arrayList2;
        this.V = j;
        this.W = i3;
        this.X = i4;
        this.Y = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC1153Lb2 interfaceC1153Lb2;
        int i;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        ArrayList arrayList = new ArrayList();
        List list = this.P;
        int size = list.size();
        int i2 = this.O;
        int i3 = 0;
        int i4 = i2;
        while (true) {
            interfaceC1153Lb2 = this.Q;
            if (i3 >= size) {
                break;
            }
            AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list.get(i3);
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, i4, 0);
            arrayList.add(new C3627df2(interfaceC1153Lb2.y0(i4), interfaceC1153Lb2.y0(abstractC8693xv1.N), ((LZ) this.U.get(i3)).N));
            i4 += abstractC8693xv1.N;
            i3++;
        }
        List c0 = interfaceC1153Lb2.c0(EnumC6631pf2.O, this.R);
        int size2 = c0.size();
        int i5 = 0;
        while (true) {
            i = this.X;
            if (i5 >= size2) {
                break;
            }
            F61 f61 = (F61) c0.get(i5);
            int i6 = this.W;
            AbstractC8693xv1 b = f61.b(JQ.b(this.V, i6, i6, 0, 0, 8));
            AbstractC8443wv1.f(abstractC8443wv1, b, 0, i - b.O);
            i5++;
        }
        List c02 = interfaceC1153Lb2.c0(EnumC6631pf2.P, new C5802mM(new C4880if2(this.Y, arrayList, 0), true, 1734082948));
        int size3 = c02.size();
        for (int i7 = 0; i7 < size3; i7++) {
            F61 f612 = (F61) c02.get(i7);
            int i8 = this.W;
            if (i8 < 0 || i < 0) {
                DX2.b("width(" + i8 + ") and height(" + i + ") must be >= 0");
                throw null;
            }
            AbstractC8443wv1.f(abstractC8443wv1, f612.b(I03.j(i8, i8, i, i)), 0, 0);
        }
        C8569xQ1 c8569xQ1 = this.S;
        Integer num = c8569xQ1.c;
        int i9 = this.T;
        if (num == null || num.intValue() != i9) {
            c8569xQ1.c = Integer.valueOf(i9);
            C3627df2 c3627df2 = (C3627df2) SK.N(i9, arrayList);
            if (c3627df2 != null) {
                C3627df2 c3627df22 = (C3627df2) SK.S(arrayList);
                int T = interfaceC1153Lb2.T(c3627df22.a + c3627df22.b) + i2;
                C3816eQ1 c3816eQ1 = c8569xQ1.a;
                int h = T - c3816eQ1.d.h();
                int T2 = interfaceC1153Lb2.T(c3627df2.a) - ((h / 2) - (interfaceC1153Lb2.T(c3627df2.b) / 2));
                int i10 = T - h;
                if (i10 < 0) {
                    i10 = 0;
                }
                int l = BU2.l(T2, 0, i10);
                if (c3816eQ1.a.h() != l) {
                    KX2.d(c8569xQ1.b, null, 0, new C8319wQ1(c8569xQ1, l, null), 3);
                }
            }
        }
        return C0589Fq2.a;
    }
}
