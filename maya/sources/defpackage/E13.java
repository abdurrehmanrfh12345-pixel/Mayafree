package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class E13 extends AbstractC7962v0 {
    public static final Parcelable.Creator<E13> CREATOR = new A03(5);
    public final int N;
    public final String O;
    public final String P;
    public final byte[] Q;
    public final Point[] R;
    public final int S;
    public final w13 T;
    public final z13 U;
    public final A13 V;
    public final D13 W;
    public final B13 X;
    public final x13 Y;
    public final t13 Z;
    public final u13 a0;
    public final v13 b0;

    public E13(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, w13 w13Var, z13 z13Var, A13 a13, D13 d13, B13 b13, x13 x13Var, t13 t13Var, u13 u13Var, v13 v13Var) {
        this.N = i;
        this.O = str;
        this.P = str2;
        this.Q = bArr;
        this.R = pointArr;
        this.S = i2;
        this.T = w13Var;
        this.U = z13Var;
        this.V = a13;
        this.W = d13;
        this.X = b13;
        this.Y = x13Var;
        this.Z = t13Var;
        this.a0 = u13Var;
        this.b0 = v13Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 2, this.O);
        XX2.f(parcel, 3, this.P);
        XX2.d(parcel, 4, this.Q);
        XX2.h(parcel, 5, this.R, i);
        XX2.l(parcel, 6, 4);
        parcel.writeInt(this.S);
        XX2.e(parcel, 7, this.T, i);
        XX2.e(parcel, 8, this.U, i);
        XX2.e(parcel, 9, this.V, i);
        XX2.e(parcel, 10, this.W, i);
        XX2.e(parcel, 11, this.X, i);
        XX2.e(parcel, 12, this.Y, i);
        XX2.e(parcel, 13, this.Z, i);
        XX2.e(parcel, 14, this.a0, i);
        XX2.e(parcel, 15, this.b0, i);
        XX2.k(parcel, j);
    }
}
