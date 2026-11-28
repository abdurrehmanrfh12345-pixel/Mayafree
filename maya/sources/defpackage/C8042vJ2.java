package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: vJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8042vJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C8042vJ2> CREATOR = new EI2(4);
    public final int N;
    public final String O;
    public final String P;
    public final byte[] Q;
    public final Point[] R;
    public final int S;
    public final C4291gJ2 T;
    public final C5793mJ2 U;
    public final C6043nJ2 V;
    public final C7292sJ2 W;
    public final C7042rJ2 X;
    public final C4542hJ2 Y;
    public final VI2 Z;
    public final ZI2 a0;
    public final C3288cJ2 b0;

    public C8042vJ2(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, C4291gJ2 c4291gJ2, C5793mJ2 c5793mJ2, C6043nJ2 c6043nJ2, C7292sJ2 c7292sJ2, C7042rJ2 c7042rJ2, C4542hJ2 c4542hJ2, VI2 vi2, ZI2 zi2, C3288cJ2 c3288cJ2) {
        this.N = i;
        this.O = str;
        this.P = str2;
        this.Q = bArr;
        this.R = pointArr;
        this.S = i2;
        this.T = c4291gJ2;
        this.U = c5793mJ2;
        this.V = c6043nJ2;
        this.W = c7292sJ2;
        this.X = c7042rJ2;
        this.Y = c4542hJ2;
        this.Z = vi2;
        this.a0 = zi2;
        this.b0 = c3288cJ2;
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
