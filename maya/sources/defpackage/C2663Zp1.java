package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Zp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2663Zp1 extends T92 implements Parcelable, InterfaceC3984f52, InterfaceC1367Nd1, J92 {
    public static final Parcelable.Creator<C2663Zp1> CREATOR = new F2(7);
    public C3483d52 O;

    public C2663Zp1(int i) {
        C3483d52 c3483d52 = new C3483d52(i);
        if (AbstractC2731a52.a.g() != null) {
            C3483d52 c3483d522 = new C3483d52(i);
            c3483d522.a = 1;
            c3483d52.b = c3483d522;
        }
        this.O = c3483d52;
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
        if (((C3483d52) v922).c == ((C3483d52) v923).c) {
            return v922;
        }
        return null;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        this.O = (C3483d52) v92;
    }

    @Override // defpackage.J92
    public Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((C3483d52) AbstractC2731a52.t(this.O, this)).c;
    }

    public final void i(int i) {
        V42 k;
        C3483d52 c3483d52 = (C3483d52) AbstractC2731a52.i(this.O);
        if (c3483d52.c != i) {
            C3483d52 c3483d522 = this.O;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                ((C3483d52) AbstractC2731a52.o(c3483d522, this, k, c3483d52)).c = i;
            }
            AbstractC2731a52.n(k, this);
        }
    }

    @Override // defpackage.InterfaceC1367Nd1
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C3483d52) AbstractC2731a52.i(this.O)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(h());
    }
}
