package defpackage;

import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class F2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 580
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        /*
            Method dump skipped, instructions count: 1632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.F2.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new G2[i];
            case 1:
                return new NV[i];
            case 2:
                return new C1035Jy0[i];
            case 3:
                return new C2203Ve1[i];
            case 4:
                return new C2311Wf1[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new C2559Yp1[i];
            case 7:
                return new C2663Zp1[i];
            case 8:
                return new C2918aq1[i];
            case 9:
                return new C0944Jb1[i];
            case 10:
                return new C0133Bg2[i];
            case 11:
                return new C1048Kb1[i];
            case 12:
                return new C6285oH2[i];
            case TYPE_UINT32_VALUE:
                return new GoogleSignInAccount[i];
            case TYPE_ENUM_VALUE:
                return new C6124ne[i];
            case 15:
                return new C1152Lb1[i];
            case 16:
                return new NH2[i];
            case TYPE_SINT32_VALUE:
                return new RH2[i];
            case TYPE_SINT64_VALUE:
                return new SH2[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new K91[i];
            case 20:
                return new YH2[i];
            case 21:
                return new C2783aI2[i];
            case 22:
                return new Scope[i];
            case 23:
                return new C5345kW2[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new PW2[i];
            case 25:
                return new C7598tX2[i];
            case 26:
                return new YX2[i];
            case 27:
                return new C8352wY2[i];
            case 28:
                return new WY2[i];
            default:
                return new BZ2[i];
        }
    }
}
