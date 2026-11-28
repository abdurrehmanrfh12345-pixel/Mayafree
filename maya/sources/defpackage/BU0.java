package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class BU0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C5129jf1 S;
    public final /* synthetic */ C5218k10 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BU0(Context context, InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, int i) {
        super(1);
        this.O = i;
        this.P = context;
        this.Q = interfaceC7329sT;
        this.R = str;
        this.S = c5129jf1;
        this.T = c5218k10;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C5129jf1 c5129jf1 = this.S;
        String str = this.R;
        InterfaceC7329sT interfaceC7329sT = this.Q;
        C5218k10 c5218k10 = this.T;
        Context context = this.P;
        switch (this.O) {
            case 0:
                AU1 au1 = (AU1) obj;
                EnumC2204Ve2 enumC2204Ve2 = au1.n;
                if (enumC2204Ve2 == null) {
                    int i = au1.o;
                    if (i == 0) {
                        String str2 = au1.g;
                        if (str2 != null) {
                            CU1.a.a(str2, au1.b == 2 ? au1.a : null);
                            if (AbstractC4839iV0.a.contains(str2)) {
                                L7.k(interfaceC7329sT, str, c5129jf1, c5218k10, str2);
                            } else {
                                L7.e(interfaceC7329sT, str, c5129jf1, c5218k10, str2);
                            }
                        }
                    } else if (TU1.a[AbstractC8195vw.C(i)] == 1) {
                        MV0 mv0 = MV0.a;
                        MV0.k(context, null);
                    }
                } else if (!AbstractC5857mZ2.d(context, enumC2204Ve2)) {
                    Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.settings_core_search_open_failed, new Object[0]), 0).show();
                }
                return c0589Fq2;
            case 1:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C0021Ae2 c0021Ae2 = GU1.a;
                C3160bo0.C(context, AbstractC1815Rl1.g("Maya app ki settings me \"", AbstractC8195vw.h((String) obj, 80), "\" kahan milega, aur kaise karu? Seedha batao kis page pe hai."));
                L7.k(interfaceC7329sT, str, c5129jf1, c5218k10, "home");
                return c0589Fq2;
            default:
                M92 m92 = AbstractC1331Mu1.a;
                AbstractC1331Mu1.a(context, (String) obj);
                L7.e(interfaceC7329sT, str, c5129jf1, c5218k10, "photos_of");
                return c0589Fq2;
        }
    }
}
