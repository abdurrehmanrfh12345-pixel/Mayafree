package defpackage;

import android.content.Context;

/* renamed from: Tz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2080Tz2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public C8356wZ2 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2080Tz2(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2080Tz2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2080Tz2(cs, this.V, this.W, this.U);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C8356wZ2 c8356wZ2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC1560Oz2 enumC1560Oz2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (!((Boolean) this.V.getValue()).booleanValue()) {
                C8356wZ2 c8356wZ22 = C8356wZ2.e0;
                C1248Lz2 c1248Lz2 = C1248Lz2.a;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
                this.R = interfaceC1367Nd12;
                this.S = c8356wZ22;
                this.T = 1;
                Object e = c1248Lz2.e(this.U, this);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
                c8356wZ2 = c8356wZ22;
                obj = e;
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8356wZ2 = this.S;
        interfaceC1367Nd1 = this.R;
        LX2.c(obj);
        C1664Pz2 c1664Pz2 = (C1664Pz2) obj;
        c8356wZ2.getClass();
        EnumC1560Oz2 enumC1560Oz22 = EnumC1560Oz2.N;
        EnumC1560Oz2 enumC1560Oz23 = c1664Pz2.a;
        char c = 1;
        if (enumC1560Oz23 != enumC1560Oz22 && (enumC1560Oz2 = c1664Pz2.b) != enumC1560Oz22) {
            if (c1664Pz2.c <= 0) {
                c = 3;
            } else {
                EnumC1560Oz2 enumC1560Oz24 = EnumC1560Oz2.Q;
                if (enumC1560Oz23 != enumC1560Oz24 && enumC1560Oz2 != enumC1560Oz24) {
                    c = 2;
                }
            }
        }
        interfaceC1367Nd1.setValue(Boolean.valueOf(c != 3));
        return C0589Fq2.a;
    }
}
