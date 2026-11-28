package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* renamed from: Yh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2526Yh0 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C2526Yh0> CREATOR = new EI2(29);
    public static final Scope[] b0 = new Scope[0];
    public static final C3605da0[] c0 = new C3605da0[0];
    public final int N;
    public final int O;
    public final int P;
    public String Q;
    public IBinder R;
    public Scope[] S;
    public Bundle T;
    public Account U;
    public C3605da0[] V;
    public C3605da0[] W;
    public final boolean X;
    public final int Y;
    public boolean Z;
    public final String a0;

    public C2526Yh0(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C3605da0[] c3605da0Arr, C3605da0[] c3605da0Arr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? b0 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C3605da0[] c3605da0Arr3 = c0;
        C3605da0[] c3605da0Arr4 = c3605da0Arr == null ? c3605da0Arr3 : c3605da0Arr;
        c3605da0Arr3 = c3605da0Arr2 != null ? c3605da0Arr2 : c3605da0Arr3;
        this.N = i;
        this.O = i2;
        this.P = i3;
        if ("com.google.android.gms".equals(str)) {
            this.Q = "com.google.android.gms";
        } else {
            this.Q = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = P1.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface abstractC5785mH2 = queryLocalInterface instanceof InterfaceC8430ws0 ? (InterfaceC8430ws0) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                if (abstractC5785mH2 != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        C3467d13 c3467d13 = (C3467d13) abstractC5785mH2;
                        Parcel b = c3467d13.b(c3467d13.c(), 2);
                        Account account3 = (Account) BK2.a(b, Account.CREATOR);
                        b.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.R = iBinder;
            account2 = account;
        }
        this.U = account2;
        this.S = scopeArr2;
        this.T = bundle2;
        this.V = c3605da0Arr4;
        this.W = c3605da0Arr3;
        this.X = z;
        this.Y = i4;
        this.Z = z2;
        this.a0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        EI2.a(this, parcel, i);
    }
}
