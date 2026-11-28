package defpackage;

import java.util.Set;

/* renamed from: uw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7948uw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C3233c6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7948uw2(String str, String str2, String str3, C3233c6 c3233c6, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.U = c3233c6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7948uw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7948uw2(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        LX2.c(obj);
        Set set = N60.a;
        String str = this.U.m;
        int[] D = AbstractC8195vw.D(2);
        int length = D.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = D[i2];
            if (YK1.a(i).equals(str)) {
                break;
            }
            i2++;
        }
        if (i == 0) {
            i = 1;
        }
        String str2 = this.T;
        boolean z = AbstractC2396Xa2.m(str2, ":free", false) || str2.equals("openrouter/free");
        String str3 = this.R;
        String str4 = this.S;
        String str5 = this.T;
        return N60.b(str5, AbstractC7316sP2.c(O7.j(new O7(str3, str4, str5, false, i, z, null, null, 0L, null, 960), N60.a(), null, null, 200, false, null, C4718i10.n0, 48)));
    }
}
