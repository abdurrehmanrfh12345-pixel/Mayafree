package defpackage;

import java.util.HashMap;

/* renamed from: ub2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7864ub2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4363gb2 R;
    public final /* synthetic */ C9114zb2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7864ub2(C4363gb2 c4363gb2, C9114zb2 c9114zb2, CS cs) {
        super(2, cs);
        this.R = c4363gb2;
        this.S = c9114zb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7864ub2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7864ub2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4363gb2 c4363gb2 = this.R;
        boolean c = c4363gb2.c();
        C9114zb2 c9114zb2 = this.S;
        if (!c) {
            HashMap hashMap = C9114zb2.d;
            if (AbstractC2396Xa2.p(c9114zb2.h(c4363gb2))) {
                return new C6115nb2(C9114zb2.c(c9114zb2, c4363gb2), "API key khaali hai.", false);
            }
        }
        C5365kb2 e = C9114zb2.e(this.S, this.R, "Reply with the single word: OK", "ping", null, null, true, 24);
        String str = e.a;
        if (str != null && (!AbstractC2396Xa2.p(str))) {
            return new C6115nb2(C9114zb2.c(c9114zb2, c4363gb2), AbstractC8195vw.h(str, 80), true);
        }
        String c2 = C9114zb2.c(c9114zb2, c4363gb2);
        String str2 = e.b;
        if (str2 == null) {
            str2 = "Koi jawab nahi aaya.";
        }
        return new C6115nb2(c2, str2, false);
    }
}
