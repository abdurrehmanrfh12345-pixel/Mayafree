package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.AbstractC4939iu2;
import defpackage.C5190ju2;
import defpackage.InterfaceC5441ku2;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC4939iu2 abstractC4939iu2) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC5441ku2 interfaceC5441ku2 = remoteActionCompat.a;
        if (abstractC4939iu2.e(1)) {
            interfaceC5441ku2 = abstractC4939iu2.g();
        }
        remoteActionCompat.a = (IconCompat) interfaceC5441ku2;
        CharSequence charSequence = remoteActionCompat.b;
        if (abstractC4939iu2.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C5190ju2) abstractC4939iu2).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (abstractC4939iu2.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C5190ju2) abstractC4939iu2).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) abstractC4939iu2.f(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (abstractC4939iu2.e(5)) {
            z = ((C5190ju2) abstractC4939iu2).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (abstractC4939iu2.e(6)) {
            z2 = ((C5190ju2) abstractC4939iu2).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC4939iu2 abstractC4939iu2) {
        abstractC4939iu2.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        abstractC4939iu2.h(1);
        abstractC4939iu2.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        abstractC4939iu2.h(2);
        Parcel parcel = ((C5190ju2) abstractC4939iu2).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        abstractC4939iu2.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        abstractC4939iu2.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        abstractC4939iu2.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        abstractC4939iu2.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
