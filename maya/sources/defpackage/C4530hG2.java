package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: hG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4530hG2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C6986r52 O;
    public final /* synthetic */ C6986r52 P;
    public final /* synthetic */ C6986r52 Q;
    public final /* synthetic */ C6986r52 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ SimpleDateFormat U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ InterfaceC0439Ef0 g0;
    public final /* synthetic */ InterfaceC1367Nd1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4530hG2(C6986r52 c6986r52, C6986r52 c6986r522, C6986r52 c6986r523, C6986r52 c6986r524, InterfaceC1367Nd1 interfaceC1367Nd1, long j, SimpleDateFormat simpleDateFormat, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd111) {
        super(1);
        this.O = c6986r52;
        this.P = c6986r522;
        this.Q = c6986r523;
        this.R = c6986r524;
        this.S = interfaceC1367Nd1;
        this.T = j;
        this.U = simpleDateFormat;
        this.V = interfaceC1367Nd12;
        this.W = as;
        this.X = context;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
        this.c0 = interfaceC1367Nd17;
        this.d0 = interfaceC1367Nd18;
        this.e0 = interfaceC1367Nd19;
        this.f0 = interfaceC1367Nd110;
        this.g0 = interfaceC0439Ef0;
        this.h0 = interfaceC1367Nd111;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x023c  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        C6986r52 c6986r52;
        C9024zF0 c9024zF0 = (C9024zF0) obj;
        C9024zF0.o(c9024zF0, null, AbstractC8059vO.a, 3);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        boolean isEmpty = ((UC1) interfaceC1367Nd1.getValue()).a.isEmpty();
        InterfaceC7329sT interfaceC7329sT2 = this.W;
        if (isEmpty) {
            C9024zF0.o(c9024zF0, null, AbstractC8059vO.b, 3);
            interfaceC7329sT = interfaceC7329sT2;
        } else {
            List list = ZC1.a;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VC1 vc1 = (VC1) ((UC1) interfaceC1367Nd1.getValue()).a.get((String) ((C1727Qp1) it.next()).N);
                if (vc1 != null) {
                    arrayList.add(vc1);
                }
            }
            interfaceC7329sT = interfaceC7329sT2;
            c9024zF0.p(arrayList.size(), new C6441ou2(8, arrayList), new C6441ou2(9, arrayList), new C5802mM(new C4028fG2(arrayList, this.T, this.U, this.V, (AS) interfaceC7329sT2, this.X, this.S), true, -632812321));
        }
        C6986r52 c6986r522 = this.O;
        if (!c6986r522.isEmpty()) {
            C9024zF0.o(c9024zF0, null, AbstractC8059vO.c, 3);
            c9024zF0.p(c6986r522.size(), new C6441ou2(10, c6986r522), new C6441ou2(11, c6986r522), new C5802mM(new C4279gG2(c6986r522, this.T, this.U, this.Y), true, -632812321));
        }
        String str = null;
        int i = 3;
        C9024zF0.o(c9024zF0, null, AbstractC8059vO.d, 3);
        C6986r52 c6986r523 = this.P;
        boolean z = !c6986r523.isEmpty();
        C6986r52 c6986r524 = this.Q;
        if (z) {
            C9024zF0.o(c9024zF0, null, AbstractC8059vO.e, 3);
            c9024zF0.p(c6986r523.size(), new C6441ou2(2, c6986r523), new C6441ou2(3, c6986r523), new C5802mM(new LU0(c6986r523, this.T, this.X, (AS) interfaceC7329sT, c6986r523), true, -632812321));
            if (!c6986r524.isEmpty()) {
                str = null;
                i = 3;
                C9024zF0.o(c9024zF0, null, AbstractC8059vO.f, 3);
            } else {
                str = null;
                i = 3;
            }
        }
        if (!c6986r524.isEmpty()) {
            C9024zF0.o(c9024zF0, str, AbstractC8059vO.g, i);
            c9024zF0.p(c6986r524.size(), new C6441ou2(4, c6986r524), new C6441ou2(5, c6986r524), new C5802mM(new LU0(c6986r524, this.T, this.U, this.Z, this.a0), true, -632812321));
            if (FU2.m(this.b0) > c6986r524.size()) {
                int i2 = 4;
                C9024zF0.o(c9024zF0, null, new C5802mM(new I81(i2, this.T, this.Q, this.b0, this.c0), true, -1538897371), 3);
            }
        }
        C6986r52 c6986r525 = this.R;
        boolean z2 = !c6986r525.isEmpty();
        long j = this.T;
        if (z2) {
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.d0;
            C9024zF0.o(c9024zF0, null, new C5802mM(new LG0(c6986r525, j, interfaceC1367Nd12, 2), true, 1329664459), 3);
            if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                c6986r52 = c6986r524;
                c9024zF0.p(c6986r525.size(), new C6441ou2(6, c6986r525), new C6441ou2(7, c6986r525), new C5802mM(new C4028fG2(c6986r525, this.T, this.U, (AS) interfaceC7329sT, c6986r525, this.X, this.e0), true, -632812321));
                C9024zF0.o(c9024zF0, null, new C5802mM(new I81(this.T, this.f0, (AS) interfaceC7329sT, this.X), true, -743751314), 3);
                C9024zF0.o(c9024zF0, null, AbstractC8059vO.h, 3);
                C9024zF0.o(c9024zF0, null, new C5802mM(new S31(j, this.g0, 2), true, 1781744368), 3);
                if (!c6986r52.isEmpty()) {
                    C9024zF0.o(c9024zF0, null, new C5802mM(new C1689Qg(this.h0, 26), true, 444928652), 3);
                }
                return C0589Fq2.a;
            }
        }
        c6986r52 = c6986r524;
        C9024zF0.o(c9024zF0, null, new C5802mM(new I81(this.T, this.f0, (AS) interfaceC7329sT, this.X), true, -743751314), 3);
        C9024zF0.o(c9024zF0, null, AbstractC8059vO.h, 3);
        C9024zF0.o(c9024zF0, null, new C5802mM(new S31(j, this.g0, 2), true, 1781744368), 3);
        if (!c6986r52.isEmpty()) {
        }
        return C0589Fq2.a;
    }
}
