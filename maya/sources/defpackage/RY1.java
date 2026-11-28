package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.a;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class RY1 extends a implements InterfaceC1469Od {
    public static final /* synthetic */ int D = 0;
    public final C6402ol A;
    public final Bundle B;
    public final Integer C;
    public final boolean z;

    public RY1(Context context, Looper looper, C6402ol c6402ol, Bundle bundle, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        super(context, looper, 44, c6402ol, interfaceC0351Dj0, interfaceC0455Ej0);
        this.z = true;
        this.A = c6402ol;
        this.B = bundle;
        this.C = (Integer) c6402ol.Q;
    }

    @Override // defpackage.InterfaceC1469Od
    public final int e() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, defpackage.InterfaceC1469Od
    public final boolean l() {
        return this.z;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof KH2 ? (KH2) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle p() {
        C6402ol c6402ol = this.A;
        boolean equals = this.c.getPackageName().equals((String) c6402ol.S);
        Bundle bundle = this.B;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) c6402ol.S);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String s() {
        return "com.google.android.gms.signin.service.START";
    }

    public final void w() {
        i(new CP(this, 12));
    }

    public final void x(HH2 hh2) {
        GoogleSignInAccount googleSignInAccount;
        AbstractC8082vT2.l(hh2, "Expecting a valid ISignInCallbacks");
        try {
            try {
                Account account = (Account) this.A.N;
                if (account == null) {
                    account = new Account("<<default account>>", "com.google");
                }
                if ("<<default account>>".equals(account.name)) {
                    C6111na2 a = C6111na2.a(this.c);
                    String b = a.b("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(b)) {
                        String b2 = a.b("googleSignInAccount:" + b);
                        if (b2 != null) {
                            try {
                                googleSignInAccount = GoogleSignInAccount.a(b2);
                            } catch (JSONException unused) {
                            }
                            Integer num = this.C;
                            AbstractC8082vT2.k(num);
                            YH2 yh2 = new YH2(2, account, num.intValue(), googleSignInAccount);
                            KH2 kh2 = (KH2) q();
                            RH2 rh2 = new RH2(1, yh2);
                            Parcel obtain = Parcel.obtain();
                            obtain.writeInterfaceToken(kh2.c);
                            AbstractC8534xH2.c(obtain, rh2);
                            AbstractC8534xH2.d(obtain, hh2);
                            kh2.a(obtain, 12);
                        }
                    }
                }
                googleSignInAccount = null;
                Integer num2 = this.C;
                AbstractC8082vT2.k(num2);
                YH2 yh22 = new YH2(2, account, num2.intValue(), googleSignInAccount);
                KH2 kh22 = (KH2) q();
                RH2 rh22 = new RH2(1, yh22);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(kh22.c);
                AbstractC8534xH2.c(obtain2, rh22);
                AbstractC8534xH2.d(obtain2, hh2);
                kh22.a(obtain2, 12);
            } catch (RemoteException unused2) {
                DH2 dh2 = (DH2) hh2;
                dh2.c.post(new RunnableC2622Zf0((Object) dh2, (Object) new SH2(1, new C8313wP(8, null), null), false, 19));
            }
        } catch (RemoteException unused3) {
        }
    }
}
