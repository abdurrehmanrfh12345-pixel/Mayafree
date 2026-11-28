package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* renamed from: lH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC5535lH2 extends AbstractBinderC6785qH2 implements IH2 {
    public void d(Status status, C0944Jb1 c0944Jb1) {
        throw new UnsupportedOperationException();
    }

    public void e(Status status, C1152Lb1 c1152Lb1) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.AbstractBinderC6785qH2
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Status status = (Status) AbstractC8534xH2.a(parcel, Status.CREATOR);
            C0944Jb1 c0944Jb1 = (C0944Jb1) AbstractC8534xH2.a(parcel, C0944Jb1.CREATOR);
            AbstractC8534xH2.b(parcel);
            d(status, c0944Jb1);
        } else {
            if (i != 2) {
                if (i == 3) {
                    AbstractC8534xH2.b(parcel);
                    throw new UnsupportedOperationException();
                }
                if (i != 4) {
                    return false;
                }
                AbstractC8534xH2.b(parcel);
                throw new UnsupportedOperationException();
            }
            Status status2 = (Status) AbstractC8534xH2.a(parcel, Status.CREATOR);
            C1152Lb1 c1152Lb1 = (C1152Lb1) AbstractC8534xH2.a(parcel, C1152Lb1.CREATOR);
            AbstractC8534xH2.b(parcel);
            e(status2, c1152Lb1);
        }
        return true;
    }
}
