package defpackage;

import java.io.File;
import java.util.Locale;

/* renamed from: m61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5740m61 implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ E61 O;

    public /* synthetic */ C5740m61(E61 e61, int i) {
        this.N = i;
        this.O = e61;
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        E61 e61 = this.O;
        switch (this.N) {
            case 0:
                EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) obj;
                EnumC2336Wl2 enumC2336Wl22 = e61.D;
                if (enumC2336Wl22 != null && enumC2336Wl2 != enumC2336Wl22) {
                    File file = W5.a;
                    String name = enumC2336Wl22.name();
                    Locale locale = Locale.ROOT;
                    W5.c("WALLPAPER tier " + name.toLowerCase(locale) + " -> " + enumC2336Wl2.name().toLowerCase(locale) + ", asking again");
                    e61.f(true);
                }
                return c0589Fq2;
            case 1:
                C7420sp2 c7420sp2 = (C7420sp2) obj;
                C7420sp2 c7420sp22 = e61.E;
                if (c7420sp22 != null && !TX2.b(c7420sp2, c7420sp22)) {
                    W5.c("WALLPAPER selection changed, asking again");
                    e61.f(true);
                }
                return c0589Fq2;
            case 2:
                e61.u = (EnumC5732m41) obj;
                e61.e();
                return c0589Fq2;
            case 3:
                e61.v = (EnumC1463Ob1) obj;
                e61.e();
                return c0589Fq2;
            default:
                e61.w = ((Number) obj).floatValue();
                return c0589Fq2;
        }
    }
}
