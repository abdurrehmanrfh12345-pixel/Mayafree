package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.getmaya.android.R;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.io.ByteArrayOutputStream;
import java.io.File;

/* loaded from: classes.dex */
public final class E52 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C8683xt R;
    public Y52 S;
    public int T;
    public final /* synthetic */ SocialAlarmReceiver U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ C3737e62 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E52(SocialAlarmReceiver socialAlarmReceiver, Context context, C3737e62 c3737e62, int i, CS cs) {
        super(2, cs);
        this.U = socialAlarmReceiver;
        this.V = context;
        this.W = c3737e62;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((E52) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new E52(this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:17|(3:21|(1:23)|(14:25|26|27|28|29|30|31|32|33|34|(1:36)(1:49)|(2:38|(2:40|(2:42|43)(2:44|(1:46)(1:8))))|48|(0)(0)))|64|(1:66)|67|26|27|28|29|30|31|32|33|34|(0)(0)|(0)|48|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010e, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013c, code lost:
    
        r3 = defpackage.W5.a;
        defpackage.YK1.d("SOCIAL poster failed: ", r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0114 A[Catch: Exception -> 0x011b, TryCatch #1 {Exception -> 0x011b, blocks: (B:28:0x00cf, B:34:0x010f, B:36:0x0114, B:38:0x0120, B:40:0x0137), top: B:27:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0120 A[Catch: Exception -> 0x011b, TryCatch #1 {Exception -> 0x011b, blocks: (B:28:0x00cf, B:34:0x010f, B:36:0x0114, B:38:0x0120, B:40:0x0137), top: B:27:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007a  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object e;
        C8683xt c8683xt;
        Object e2;
        Y52 b;
        C8683xt c8683xt2;
        Object e3;
        Y52 y52;
        String str;
        String str2;
        Uri uri;
        String W;
        String str3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        SocialAlarmReceiver socialAlarmReceiver = this.U;
        Context context = this.V;
        if (i == 0) {
            LX2.c(obj);
            B52 b52 = new B52(context, null);
            this.T = 1;
            e = AbstractC6067nP2.e(90000L, b52, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i == 1) {
            LX2.c(obj);
            e = obj;
        } else {
            if (i == 2) {
                c8683xt = this.R;
                LX2.c(obj);
                e2 = obj;
                b = (Y52) e2;
                if (b == null) {
                    b = C2735a62.d;
                }
                Y52 y522 = b;
                c8683xt2 = c8683xt;
                C52 c52 = new C52(socialAlarmReceiver, context, y522, null);
                this.R = c8683xt2;
                this.S = y522;
                this.T = 3;
                e3 = AbstractC6067nP2.e(90000L, c52, this);
                if (e3 == enumC7579tT) {
                    return enumC7579tT;
                }
                y52 = y522;
                str = (String) e3;
                if (str != null) {
                }
                File file = W5.a;
                AbstractC8195vw.v("SOCIAL daily: no quote (", y52.a, ")");
                return c0589Fq2;
            }
            if (i != 3) {
                if (i == 4) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y52 y523 = this.S;
            C8683xt c8683xt3 = this.R;
            LX2.c(obj);
            y52 = y523;
            c8683xt2 = c8683xt3;
            e3 = obj;
            str = (String) e3;
            if (str != null || AbstractC2396Xa2.p(str)) {
                File file2 = W5.a;
                AbstractC8195vw.v("SOCIAL daily: no quote (", y52.a, ")");
                return c0589Fq2;
            }
            Context context2 = this.V;
            try {
                if (c8683xt2 != null && (str3 = c8683xt2.k) != null) {
                    if (!(!AbstractC2396Xa2.p(str3))) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        str2 = str3;
                        AS as = SocialAlarmReceiver.a;
                        socialAlarmReceiver.getClass();
                        C6216o02 c6216o02 = C1642Pu0.b;
                        Bitmap a = C7771uE1.a(C7771uE1.a, context2, null, str, null, str2, EnumC7521tE1.R, c6216o02, 0.0f, 136);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((a.getWidth() * a.getHeight()) / 4);
                        a.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                        byte[] bArr = byteArrayOutputStream.toByteArray();
                        PZ2.s(byteArrayOutputStream, null);
                        a.recycle();
                        W = bArr == null ? UG.W(context2, "daily_quote", bArr, null) : null;
                        if (W != null) {
                            C1850Ru0.a.b(W, "aaj ka quote: ".concat(AbstractC1564Pa2.p0(50, str)), c6216o02);
                            if (AbstractC2396Xa2.u(W, "content://", false)) {
                                uri = Uri.parse(W);
                                if (uri == null) {
                                    W5.c("SOCIAL daily: poster render failed");
                                    return c0589Fq2;
                                }
                                File file3 = W5.a;
                                AbstractC8195vw.v("SOCIAL daily ready (", y52.a, ")");
                                Context context3 = this.V;
                                String h = AbstractC8320wQ2.h(context3, R.string.system_social_quote_ready, new Object[0]);
                                String p0 = AbstractC1564Pa2.p0(90, AbstractC2396Xa2.s(str, "\n", " ", false));
                                this.R = null;
                                this.S = null;
                                this.T = 4;
                                return SocialAlarmReceiver.a(this.U, context3, this.W, uri, 1, "", h, p0, 90201, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
                            }
                        }
                        uri = null;
                        if (uri == null) {
                        }
                    }
                }
                a.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                byte[] bArr2 = byteArrayOutputStream.toByteArray();
                PZ2.s(byteArrayOutputStream, null);
                a.recycle();
                if (bArr2 == null) {
                }
                if (W != null) {
                }
                uri = null;
                if (uri == null) {
                }
            } finally {
            }
            String string = this.W.a.getString("handle", "");
            str2 = string != null ? string : "";
            AS as2 = SocialAlarmReceiver.a;
            socialAlarmReceiver.getClass();
            C6216o02 c6216o022 = C1642Pu0.b;
            Bitmap a2 = C7771uE1.a(C7771uE1.a, context2, null, str, null, str2, EnumC7521tE1.R, c6216o022, 0.0f, 136);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream((a2.getWidth() * a2.getHeight()) / 4);
        }
        c8683xt = (C8683xt) e;
        int i2 = this.X;
        if (c8683xt != null) {
            b = QX2.b(c8683xt, i2);
            Y52 y5222 = b;
            c8683xt2 = c8683xt;
            C52 c522 = new C52(socialAlarmReceiver, context, y5222, null);
            this.R = c8683xt2;
            this.S = y5222;
            this.T = 3;
            e3 = AbstractC6067nP2.e(90000L, c522, this);
            if (e3 == enumC7579tT) {
            }
        } else {
            D52 d52 = new D52(socialAlarmReceiver, context, i2, null);
            this.R = c8683xt;
            this.T = 2;
            e2 = AbstractC6067nP2.e(90000L, d52, this);
            if (e2 == enumC7579tT) {
                return enumC7579tT;
            }
            b = (Y52) e2;
            if (b == null) {
            }
            Y52 y52222 = b;
            c8683xt2 = c8683xt;
            C52 c5222 = new C52(socialAlarmReceiver, context, y52222, null);
            this.R = c8683xt2;
            this.S = y52222;
            this.T = 3;
            e3 = AbstractC6067nP2.e(90000L, c5222, this);
            if (e3 == enumC7579tT) {
            }
        }
    }
}
