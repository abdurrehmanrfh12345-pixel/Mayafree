package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: d03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3462d03 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C3462d03> CREATOR = new A03(0);
    public int N;
    public String O;
    public String P;
    public int Q;
    public Point[] R;
    public C5345kW2 S;
    public YX2 T;
    public C8352wY2 U;
    public BZ2 V;
    public WY2 W;
    public PW2 X;
    public C6833qT2 Y;
    public C7336sU2 Z;
    public C7840uV2 a0;
    public byte[] b0;
    public boolean c0;
    public double d0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 3, this.O);
        XX2.f(parcel, 4, this.P);
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.Q);
        XX2.h(parcel, 6, this.R, i);
        XX2.e(parcel, 7, this.S, i);
        XX2.e(parcel, 8, this.T, i);
        XX2.e(parcel, 9, this.U, i);
        XX2.e(parcel, 10, this.V, i);
        XX2.e(parcel, 11, this.W, i);
        XX2.e(parcel, 12, this.X, i);
        XX2.e(parcel, 13, this.Y, i);
        XX2.e(parcel, 14, this.Z, i);
        XX2.e(parcel, 15, this.a0, i);
        XX2.d(parcel, 16, this.b0);
        XX2.l(parcel, 17, 4);
        parcel.writeInt(this.c0 ? 1 : 0);
        XX2.l(parcel, 18, 8);
        parcel.writeDouble(this.d0);
        XX2.k(parcel, j);
    }
}
