package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class EI2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ EI2(int i) {
        this.a = i;
    }

    public static void a(C2526Yh0 c2526Yh0, Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        int i2 = c2526Yh0.N;
        XX2.l(parcel, 1, 4);
        parcel.writeInt(i2);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(c2526Yh0.O);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(c2526Yh0.P);
        XX2.f(parcel, 4, c2526Yh0.Q);
        IBinder iBinder = c2526Yh0.R;
        if (iBinder != null) {
            int j2 = XX2.j(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            XX2.k(parcel, j2);
        }
        XX2.h(parcel, 6, c2526Yh0.S, i);
        Bundle bundle = c2526Yh0.T;
        if (bundle != null) {
            int j3 = XX2.j(parcel, 7);
            parcel.writeBundle(bundle);
            XX2.k(parcel, j3);
        }
        XX2.e(parcel, 8, c2526Yh0.U, i);
        XX2.h(parcel, 10, c2526Yh0.V, i);
        XX2.h(parcel, 11, c2526Yh0.W, i);
        XX2.l(parcel, 12, 4);
        parcel.writeInt(c2526Yh0.X ? 1 : 0);
        XX2.l(parcel, 13, 4);
        parcel.writeInt(c2526Yh0.Y);
        boolean z = c2526Yh0.Z;
        XX2.l(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        XX2.f(parcel, 15, c2526Yh0.a0);
        XX2.k(parcel, j);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 751
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r24) {
        /*
            Method dump skipped, instructions count: 2558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EI2.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new AI2[i];
            case 1:
                return new C5053jM1[i];
            case 2:
                return new PI2[i];
            case 3:
                return new RI2[i];
            case 4:
                return new C8042vJ2[i];
            case 5:
                return new Status[i];
            case 6:
                return new C8313wP[i];
            case 7:
                return new FJ2[i];
            case 8:
                return new JJ2[i];
            case 9:
                return new LJ2[i];
            case 10:
                return new SI2[i];
            case 11:
                return new VI2[i];
            case 12:
                return new ZI2[i];
            case TYPE_UINT32_VALUE:
                return new C3288cJ2[i];
            case TYPE_ENUM_VALUE:
                return new C4291gJ2[i];
            case 15:
                return new C4542hJ2[i];
            case 16:
                return new C5547lK2[i];
            case TYPE_SINT32_VALUE:
                return new C6547pK2[i];
            case TYPE_SINT64_VALUE:
                return new C7046rK2[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C5293kJ2[i];
            case 20:
                return new C5793mJ2[i];
            case 21:
                return new C6043nJ2[i];
            case 22:
                return new C3605da0[i];
            case 23:
                return new C7042rJ2[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C7292sJ2[i];
            case 25:
                return new IK2[i];
            case 26:
                return new UQ2[i];
            case 27:
                return new C6583pT2[i];
            case 28:
                return new BP[i];
            default:
                return new C2526Yh0[i];
        }
    }
}
