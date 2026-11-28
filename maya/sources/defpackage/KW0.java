package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class KW0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KW0(MayaForegroundService mayaForegroundService, int i) {
        super(2);
        this.O = i;
        this.P = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8741y7 c8741y7;
        String str = null;
        switch (this.O) {
            case 0:
                MayaForegroundService mayaForegroundService = this.P;
                KX2.d(mayaForegroundService.N, null, 0, new C2959b01(mayaForegroundService, (short[]) obj2, null), 3);
                return C0589Fq2.a;
            case 1:
                String str2 = (String) obj2;
                List list = AbstractC0600Ft1.a;
                boolean b = AbstractC0600Ft1.b(this.P.J2);
                String str3 = this.P.Q2;
                if (str3 == null) {
                    str3 = "Aoede";
                }
                String str4 = this.P.R2;
                if (str4 == null) {
                    Map map = P10.a;
                    if (str2.length() == 0) {
                        str2 = null;
                    }
                    String a = P10.a(str3, str2, b);
                    if (a != null) {
                        str3 = a;
                    }
                } else {
                    str3 = str4;
                }
                Map map2 = P10.a;
                U41 u41 = this.P.O;
                if (u41 != null && (c8741y7 = u41.Y) != null) {
                    str = c8741y7.B0;
                }
                String str5 = b ? "f" : "m";
                if (str == null || str.equals("live") || str.equals("gemini_tts")) {
                    return AbstractC3830eU.k("gemini:", str3, ":", str5);
                }
                if (AbstractC2396Xa2.u(str, "hunter", false)) {
                    return AbstractC3830eU.k("hunter:", AbstractC3953ey2.a.a, ":", str5);
                }
                if (str.equals("openrouter")) {
                    return AbstractC3830eU.k("openrouter:", b ? "nova" : "onyx", ":", str5);
                }
                return AbstractC3830eU.j(str, "::", str5);
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                MayaForegroundService mayaForegroundService2 = this.P;
                AS as = mayaForegroundService2.N;
                KX2.d(as, null, 0, new C3601dZ0(null, mayaForegroundService2, (String) obj2, booleanValue), 3);
                KX2.d(as, null, 0, new C3851eZ0((T5) MayaForegroundService.p6.getValue(), null), 3);
                return C0589Fq2.a;
        }
    }
}
