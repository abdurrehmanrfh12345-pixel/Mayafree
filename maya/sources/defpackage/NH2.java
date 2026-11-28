package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class NH2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<NH2> CREATOR = new F2(16);
    public final List N;
    public final String O;

    public NH2(String str, ArrayList arrayList) {
        this.N = arrayList;
        this.O = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        List<String> list = this.N;
        if (list != null) {
            int j2 = XX2.j(parcel, 1);
            parcel.writeStringList(list);
            XX2.k(parcel, j2);
        }
        XX2.f(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
