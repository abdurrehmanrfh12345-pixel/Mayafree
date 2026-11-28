package defpackage;

import java.util.Locale;

/* renamed from: aA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2751aA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C4506hA2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2751aA2(String str, C4506hA2 c4506hA2, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c4506hA2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2751aA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2751aA2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int size;
        String obj2;
        LX2.c(obj);
        if (AbstractC2396Xa2.p(this.R) || TX2.b(this.R, "*") || AbstractC2396Xa2.o(this.R, "all") || AbstractC2396Xa2.o(this.R, "sab")) {
            C5006jA2 c5006jA2 = this.S.d;
            synchronized (c5006jA2.b) {
                c5006jA2.b();
                size = c5006jA2.c.size();
                c5006jA2.c.clear();
                c5006jA2.c();
            }
        } else {
            C5006jA2 c5006jA22 = this.S.d;
            String str = this.R;
            synchronized (c5006jA22.b) {
                c5006jA22.b();
                size = 0;
                if (AbstractC2396Xa2.p(str)) {
                    obj2 = "";
                } else {
                    StringBuilder sb = new StringBuilder(str.length());
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    int length = lowerCase.length();
                    boolean z = true;
                    for (int i = 0; i < length; i++) {
                        char charAt = lowerCase.charAt(i);
                        if (Character.isLetterOrDigit(charAt)) {
                            sb.append(charAt);
                            z = false;
                        } else if (!z) {
                            sb.append(' ');
                            z = true;
                        }
                    }
                    obj2 = AbstractC1564Pa2.s0(sb.toString()).toString();
                }
                if (obj2.length() != 0) {
                    int size2 = c5006jA22.c.size();
                    YK.y(c5006jA22.c, new K22(obj2, 15));
                    size = size2 - c5006jA22.c.size();
                    if (size > 0) {
                        c5006jA22.c();
                    }
                }
            }
        }
        return new Integer(size);
    }
}
