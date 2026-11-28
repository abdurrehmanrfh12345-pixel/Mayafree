package defpackage;

import java.util.Locale;

/* renamed from: tW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7593tW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7593tW1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7593tW1 c7593tW1 = (C7593tW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7593tW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7593tW1 c7593tW1 = new C7593tW1(this.S, cs);
        c7593tW1.R = obj;
        return c7593tW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.A0, AbstractC1564Pa2.s0(this.S).toString().toLowerCase(Locale.ROOT));
        return C0589Fq2.a;
    }
}
