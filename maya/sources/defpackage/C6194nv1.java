package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.File;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import org.json.JSONObject;

/* renamed from: nv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6194nv1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public String S;
    public EnumC2163Uu1 T;
    public Context U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ String X;
    public final /* synthetic */ EnumC2163Uu1 Y;
    public final /* synthetic */ Context Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6194nv1(String str, EnumC2163Uu1 enumC2163Uu1, Context context, CS cs) {
        super(2, cs);
        this.X = str;
        this.Y = enumC2163Uu1;
        this.Z = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6194nv1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6194nv1 c6194nv1 = new C6194nv1(this.X, this.Y, this.Z, cs);
        c6194nv1.W = obj;
        return c6194nv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        String str;
        EnumC2163Uu1 enumC2163Uu1;
        Context context;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.V;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.W;
            c4625he1 = C6444ov1.a;
            this.W = interfaceC7329sT;
            this.R = c4625he1;
            str = this.X;
            this.S = str;
            enumC2163Uu1 = this.Y;
            this.T = enumC2163Uu1;
            Context context2 = this.Z;
            this.U = context2;
            this.V = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            context = context2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.U;
            enumC2163Uu1 = this.T;
            str = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            try {
                C4625he1 c4625he12 = C6444ov1.a;
                N2 a = C6444ov1.a();
                char[] charArray = str.toCharArray();
                try {
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    byte[] a2 = AbstractC4327gS2.a(charArray, bArr, 20000);
                    Arrays.fill(a2, 0, a2.length, (byte) 0);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    int m = elapsedRealtime2 <= 0 ? 1000000 : (int) BU2.m((20000 * 250) / elapsedRealtime2, 100000L, 1000000L);
                    SharedPreferences.Editor putString = C6444ov1.d(context).edit().putString("pin_record", new JSONObject().put("v", 1).put("salt", Base64.getEncoder().encodeToString(bArr)).put("it", m).put("ver", Base64.getEncoder().encodeToString(AbstractC4327gS2.b(charArray, bArr, m, a))).put("kind", enumC2163Uu1.N).put("len", enumC2163Uu1 == EnumC2163Uu1.P ? charArray.length : 0).toString());
                    List list = AbstractC7943uv1.a;
                    boolean commit = putString.putString("pin_waits", new JSONObject().put("f", 0).put("w", 0L).put("sw", 0L).put("se", 0L).put("b", 0L).toString()).commit();
                    AbstractC6140ni.p(charArray);
                    rk1 = Boolean.valueOf(commit);
                } catch (Throwable th) {
                    AbstractC6140ni.p(charArray);
                    throw th;
                }
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            Throwable a3 = SK1.a(rk1);
            if (a3 != null) {
                File file = W5.a;
                W5.c("APPLOCK pin set failed ".concat(a3.getClass().getSimpleName()));
            }
            Boolean bool = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = bool;
            }
            Boolean bool2 = (Boolean) rk1;
            c4625he1.f(null);
            return bool2;
        } catch (Throwable th3) {
            c4625he1.f(null);
            throw th3;
        }
    }
}
