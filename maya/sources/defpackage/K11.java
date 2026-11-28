package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class K11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JK V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K11(MayaForegroundService mayaForegroundService, String str, JK jk, String str2, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = str;
        this.V = jk;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((K11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        K11 k11 = new K11(this.T, this.U, this.V, this.W, cs);
        k11.S = obj;
        return k11;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0125  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object h;
        FI fi;
        FI fi2;
        Object n;
        JSONObject w;
        int i = 0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i2 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            LV lv = AbstractC7349sY.b;
            J11 j11 = new J11(this.V, this.U, null);
            this.S = interfaceC7329sT;
            this.R = 1;
            h = KX2.h(lv, j11, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fi2 = (FI) this.S;
                try {
                    LX2.c(obj);
                    n = obj;
                    ((Boolean) n).getClass();
                } catch (Throwable unused) {
                }
                fi = fi2;
                w = this.T.R4.w(fi, this.W, false);
                if (w.optBoolean("success")) {
                    C3841eW2 c3841eW2 = OH.d;
                    Context applicationContext = this.T.getApplicationContext();
                    String str = this.U;
                    String optString = w.optString("message");
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = "Build shuru nahi ho paayi.";
                    }
                    c3841eW2.B(applicationContext, str, optString);
                    this.T.Y2();
                } else {
                    this.T.b0 = this.U;
                    File file = W5.a;
                    W5.c("  CODE chat started a build on '" + this.U + "' (live session: " + (this.T.O != null) + ")");
                }
                return c0589Fq2;
            }
            LX2.c(obj);
            h = obj;
        }
        fi = (FI) h;
        if (fi == null) {
            OH.d.B(this.T.getApplicationContext(), this.U, "Ye project mila hi nahi. Lists tab me dekh lo - folder delete ho gaya ho sakta hai.");
            return c0589Fq2;
        }
        if (this.T.I1 == null) {
            MayaForegroundService mayaForegroundService = this.T;
            Context applicationContext2 = mayaForegroundService.getApplicationContext();
            AS as = this.T.N;
            MayaForegroundService mayaForegroundService2 = this.T;
            C9114zb2 c9114zb2 = new C9114zb2(new LW0(mayaForegroundService2, 18), new LW0(mayaForegroundService2, 19), new LW0(mayaForegroundService2, 20));
            JK jk = this.V;
            YQ1 yq1 = mayaForegroundService2.J1;
            G11 g11 = new G11(this.T, null);
            H11 h11 = new H11(this.T, null);
            I11 i11 = new I11(this.T, i);
            Context applicationContext3 = applicationContext2.getApplicationContext();
            mayaForegroundService.I1 = new DH(as, c9114zb2, jk, yq1, g11, h11, new E0(applicationContext3, 12), C6536pI.b.w(applicationContext3), i11);
        }
        C6909qm2 c6909qm2 = C6909qm2.a;
        if (!C6909qm2.a()) {
            try {
                C4536hI0 r = C4536hI0.w.r(this.T.getApplicationContext());
                this.S = fi;
                this.R = 2;
                n = r.n(this);
            } catch (Throwable unused2) {
                fi2 = fi;
            }
            if (n == enumC7579tT) {
                return enumC7579tT;
            }
            fi2 = fi;
            ((Boolean) n).getClass();
            fi = fi2;
        }
        w = this.T.R4.w(fi, this.W, false);
        if (w.optBoolean("success")) {
        }
        return c0589Fq2;
    }
}
