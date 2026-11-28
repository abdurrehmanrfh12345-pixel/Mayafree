package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class ZU0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ EnumC2202Ve0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZU0(Context context, EnumC2202Ve0 enumC2202Ve0, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = enumC2202Ve0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.P;
        EnumC2202Ve0 enumC2202Ve0 = this.Q;
        switch (this.O) {
            case 0:
                AS as = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "BLOCK buy kind=" + enumC2202Ve0);
                AbstractC2102Uf0.a(context);
                AbstractC3599dY2.h(context, C4536hI0.y);
                return c0589Fq2;
            default:
                AS as2 = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "BLOCK enter_key kind=" + enumC2202Ve0);
                M92 m92 = MayaForegroundService.M6;
                C8962z0 c8962z0 = (C8962z0) m92.getValue();
                char c = C0.a;
                switch (c8962z0.a.ordinal()) {
                    case 1:
                    case 2:
                        m92.h(c8962z0, C8962z0.d);
                        M92 m922 = MayaForegroundService.P6;
                        Boolean bool = Boolean.TRUE;
                        m922.getClass();
                        m922.j(null, bool);
                        File file = W5.a;
                        W5.c("ACCESS block stepped aside for key entry kind=" + c8962z0.a);
                    case 0:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return c0589Fq2;
                    default:
                        throw new RuntimeException();
                }
        }
    }
}
