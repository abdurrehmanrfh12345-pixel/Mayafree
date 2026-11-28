package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: aq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2918aq1 extends T92 implements Parcelable, InterfaceC3984f52, InterfaceC1367Nd1, J92 {
    public static final Parcelable.Creator<C2918aq1> CREATOR = new F2(8);
    public C3733e52 O;

    public C2918aq1(long j) {
        C3733e52 c3733e52 = new C3733e52(j);
        if (AbstractC2731a52.a.g() != null) {
            C3733e52 c3733e522 = new C3733e52(j);
            c3733e522.a = 1;
            c3733e52.b = c3733e522;
        }
        this.O = c3733e52;
    }

    @Override // defpackage.InterfaceC3984f52
    public final InterfaceC4486h52 b() {
        return C7562tO2.d0;
    }

    @Override // defpackage.S92
    public final V92 d() {
        return this.O;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.S92
    public final V92 e(V92 v92, V92 v922, V92 v923) {
        if (((C3733e52) v922).c == ((C3733e52) v923).c) {
            return v922;
        }
        return null;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        this.O = (C3733e52) v92;
    }

    @Override // defpackage.J92
    public Object getValue() {
        return Long.valueOf(h());
    }

    public final long h() {
        return ((C3733e52) AbstractC2731a52.t(this.O, this)).c;
    }

    public final void i(long j) {
        V42 k;
        C3733e52 c3733e52 = (C3733e52) AbstractC2731a52.i(this.O);
        if (c3733e52.c != j) {
            C3733e52 c3733e522 = this.O;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                ((C3733e52) AbstractC2731a52.o(c3733e522, this, k, c3733e52)).c = j;
            }
            AbstractC2731a52.n(k, this);
        }
    }

    @Override // defpackage.InterfaceC1367Nd1
    public void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((C3733e52) AbstractC2731a52.i(this.O)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(h());
    }
}
