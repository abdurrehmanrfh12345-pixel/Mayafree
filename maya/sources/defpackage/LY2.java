package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public enum LY2 implements InterfaceC7808uN2 {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(128),
    FORMAT_QR_CODE(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE),
    FORMAT_UPC_A(512),
    FORMAT_UPC_E(1024),
    FORMAT_PDF417(2048),
    FORMAT_AZTEC(4096);

    public final int N;

    LY2(int i) {
        this.N = i;
    }

    @Override // defpackage.InterfaceC7808uN2
    public final int a() {
        return this.N;
    }
}
