package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: da0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3605da0 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C3605da0> CREATOR = new EI2(22);
    public final String N;
    public final int O;
    public final long P;

    public C3605da0(long j, int i, String str) {
        this.N = str;
        this.O = i;
        this.P = j;
    }

    public final long a() {
        long j = this.P;
        return j == -1 ? this.O : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3605da0) {
            C3605da0 c3605da0 = (C3605da0) obj;
            String str = this.N;
            if (((str != null && str.equals(c3605da0.N)) || (str == null && c3605da0.N == null)) && a() == c3605da0.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.N, Long.valueOf(a())});
    }

    public final String toString() {
        C4275gF2 c4275gF2 = new C4275gF2(this);
        c4275gF2.g(this.N, "name");
        c4275gF2.g(Long.valueOf(a()), "version");
        return c4275gF2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 1, this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O);
        long a = a();
        XX2.l(parcel, 3, 8);
        parcel.writeLong(a);
        XX2.k(parcel, j);
    }

    public C3605da0(long j, String str) {
        this.N = str;
        this.P = j;
        this.O = -1;
    }
}
