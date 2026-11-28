package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Locale;

/* renamed from: aD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2763aD2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5269kD2 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2763aD2(C5269kD2 c5269kD2, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c5269kD2;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2763aD2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2763aD2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3208c00 c3208c00 = C5269kD2.n;
        C5269kD2 c5269kD2 = this.R;
        c5269kD2.getClass();
        String str = this.S;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        boolean z = lowerCase.length() == 0 || lowerCase.equals("latest") || lowerCase.equals("recent") || AbstractC1564Pa2.x(lowerCase, "screenshot", false) || AbstractC1564Pa2.x(lowerCase, "screen shot", false) || AbstractC1564Pa2.x(lowerCase, "abhi", false) || AbstractC1564Pa2.x(lowerCase, "just", false);
        Uri b = CP1.b();
        EnumC3991f71 enumC3991f71 = EnumC3991f71.N;
        C4493h71 c4493h71 = c5269kD2.f;
        if (b != null && z) {
            C4242g71 f = c4493h71.f(b);
            return f != null ? f : c4493h71.c(str, enumC3991f71);
        }
        String str2 = this.T;
        if (!AbstractC2396Xa2.p(str2) || !AbstractC1564Pa2.x(lowerCase, "screenshot", false)) {
            List list = C4493h71.b;
            enumC3991f71 = AbstractC1417Nq.i(str2);
        }
        return c4493h71.c(str, enumC3991f71);
    }
}
