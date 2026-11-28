package defpackage;

import java.util.HashMap;

/* renamed from: ob2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6365ob2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4363gb2 R;
    public String S;
    public String T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C9114zb2 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6365ob2(C9114zb2 c9114zb2, String str, String str2, CS cs) {
        super(2, cs);
        this.W = c9114zb2;
        this.X = str;
        this.Y = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6365ob2) r((CS) obj2, (C4363gb2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6365ob2 c6365ob2 = new C6365ob2(this.W, this.X, this.Y, cs);
        c6365ob2.V = obj;
        return c6365ob2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4363gb2 c4363gb2;
        C9114zb2 c9114zb2;
        String str;
        Object obj2;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            c4363gb2 = (C4363gb2) this.V;
            c9114zb2 = this.W;
            str = this.X;
            String str3 = this.Y;
            this.V = c9114zb2;
            this.R = c4363gb2;
            this.S = str;
            this.T = str3;
            this.U = 1;
            C4697hw1 c4697hw1 = (C4697hw1) this.O.P(C4697hw1.P);
            obj2 = c4697hw1 != null ? c4697hw1.O : null;
            if (obj2 == enumC7579tT) {
                return enumC7579tT;
            }
            str2 = str3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = this.T;
            str = this.S;
            c4363gb2 = this.R;
            c9114zb2 = (C9114zb2) this.V;
            LX2.c(obj);
            obj2 = obj;
        }
        String str4 = (String) obj2;
        HashMap hashMap = C9114zb2.d;
        String h = c9114zb2.h(c4363gb2);
        if (c4363gb2.c()) {
            C3193bw1 c3193bw1 = new C3193bw1(5, str4, 16384, 56);
            return new C5365kb2(c3193bw1.a(str, str2), c3193bw1.g);
        }
        if (c4363gb2.b()) {
            C7886uh0 c7886uh0 = new C7886uh0(h, C9114zb2.j(c9114zb2, c4363gb2), 32768, true, false, 48);
            return new C5365kb2(c7886uh0.c(str, str2), c7886uh0.h, c7886uh0.i, c7886uh0.j, c7886uh0.k, c7886uh0.l);
        }
        if (c4363gb2.a()) {
            C1158Ld c1158Ld = new C1158Ld(16384, h, c4363gb2.e, true);
            return new C5365kb2(c1158Ld.a(str, str2), c1158Ld.e);
        }
        C1798Rh0 c1798Rh0 = new C1798Rh0(h, c4363gb2.c, c4363gb2.e, c4363gb2.b, (Integer) 16384, true);
        return new C5365kb2(c1798Rh0.a(str, str2), c1798Rh0.a);
    }
}
