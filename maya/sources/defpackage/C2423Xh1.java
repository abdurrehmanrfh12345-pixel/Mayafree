package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.connectors.OAuthRedirectActivity;
import java.io.File;
import java.util.Map;

/* renamed from: Xh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2423Xh1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ OAuthRedirectActivity S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ Map W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2423Xh1(OAuthRedirectActivity oAuthRedirectActivity, String str, String str2, String str3, C7314sP0 c7314sP0, CS cs) {
        super(2, cs);
        this.S = oAuthRedirectActivity;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = c7314sP0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2423Xh1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2423Xh1(this.S, this.T, this.U, this.V, (C7314sP0) this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object e;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        OAuthRedirectActivity oAuthRedirectActivity = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                WP k = WP.c.k(oAuthRedirectActivity.getApplicationContext());
                String str = this.T;
                String str2 = this.U;
                String str3 = this.V;
                Map map = this.W;
                this.R = 1;
                e = k.e(str, str2, str3, (C7314sP0) map, this);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                e = ((SK1) obj).N;
            }
            if (!(e instanceof RK1)) {
                String h = AbstractC8320wQ2.h(oAuthRedirectActivity, R.string.system_oauth_connected, (String) e);
                int i2 = OAuthRedirectActivity.N;
                oAuthRedirectActivity.c(h);
            }
            Throwable a = SK1.a(e);
            if (a != null) {
                String message = a.getMessage();
                if (message == null) {
                    message = AbstractC8320wQ2.h(oAuthRedirectActivity, R.string.system_oauth_failed, new Object[0]);
                }
                int i3 = OAuthRedirectActivity.N;
                oAuthRedirectActivity.c(message);
            }
        } catch (Exception e2) {
            File file = W5.a;
            YK1.d("CONNECTOR oauth completion threw: ", e2.getMessage());
            String h2 = AbstractC8320wQ2.h(oAuthRedirectActivity, R.string.system_oauth_failed, new Object[0]);
            int i4 = OAuthRedirectActivity.N;
            oAuthRedirectActivity.c(h2);
        }
        return C0589Fq2.a;
    }
}
