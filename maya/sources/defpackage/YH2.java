package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* loaded from: classes.dex */
public final class YH2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<YH2> CREATOR = new F2(20);
    public final int N;
    public final Account O;
    public final int P;
    public final GoogleSignInAccount Q;

    public YH2(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.N = i;
        this.O = account;
        this.P = i2;
        this.Q = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.e(parcel, 2, this.O, i);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P);
        XX2.e(parcel, 4, this.Q, i);
        XX2.k(parcel, j);
    }
}
