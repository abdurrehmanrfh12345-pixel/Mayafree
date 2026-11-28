package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public class TL extends RuntimeException {
    public /* synthetic */ TL() {
    }

    public TL(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }

    public TL(String str) {
        super(str.toString());
    }
}
